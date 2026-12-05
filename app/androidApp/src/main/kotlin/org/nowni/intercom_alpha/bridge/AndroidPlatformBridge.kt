package org.nowni.intercom_alpha.bridge

import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.ClosedReceiveChannelException
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import org.nowni.intercom_alpha.audio.EmergencyBlackboxRecorder
import org.nowni.intercom_alpha.channel.ChannelManager
import org.nowni.intercom_alpha.headset.HelmetAccessoryManager
import org.nowni.intercom_alpha.headset.HelmetAccessoryState
import org.nowni.intercom_alpha.map.FileTransferAck
import org.nowni.intercom_alpha.map.FileTransferChunk
import org.nowni.intercom_alpha.map.FileTransferProgress
import org.nowni.intercom_alpha.map.MeshFileTransferEngine
import org.nowni.intercom_alpha.map.MeshFileTransferManager
import org.nowni.intercom_alpha.map.TrailMapManager
import org.nowni.intercom_alpha.map.TrailMapSnapshot
import org.nowni.intercom_alpha.map.TrailPolyline
import org.nowni.intercom_alpha.mesh.ControlType
import org.nowni.intercom_alpha.mesh.MeshPacket
import org.nowni.intercom_alpha.mesh.MeshRepeaterService
import org.nowni.intercom_alpha.mesh.Peer
import org.nowni.intercom_alpha.mesh.RepeaterBeaconPayload
import org.nowni.intercom_alpha.mesh.RepeaterPongPayload
import org.nowni.intercom_alpha.mesh.RepeaterTelemetry
import org.nowni.intercom_alpha.service.IntercomForegroundService
import org.nowni.intercom_alpha.telemetry.ConvoyTelemetryFrame
import org.nowni.intercom_alpha.telemetry.GpsCoordinate
import org.nowni.intercom_alpha.text.MeshTextWireFrame
import org.nowni.intercom_alpha.mesh.routing.DirectedMeshRouter
import org.nowni.intercom_alpha.mesh.routing.RoutingSerializer
import org.nowni.intercom_alpha.mesh.routing.RoutingSnapshot

/**
 * Concrete Android implementation of [IntercomHardwareBridge].
 *
 * Coordinates live Bluetooth LE mesh hardware, AudioEngine mic/speaker I/O,
 * physical headset button triggers, and stationary basecamp repeater relay mode.
 *
 * See: obsidian://open?vault=Intercom-Alpha&file=10-Areas%2FandroidApp%2FAndroidPlatformBridge.kt%20Patterns.md
 * See: obsidian://open?vault=Intercom-Alpha&file=20-Resources%2Fcode-snippets%2Fandroid%2FBLE%20Advertise-Scan%20Coroutines.md
 */
class AndroidPlatformBridge private constructor() : IntercomHardwareBridge {

    private val TAG = "AndroidPlatformBridge"
    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    private val _isTransmitting = MutableStateFlow(false)
    override val isTransmitting: StateFlow<Boolean> = _isTransmitting.asStateFlow()

    private val _connectedPeers = MutableStateFlow<List<Peer>>(emptyList())
    override val connectedPeers: StateFlow<List<Peer>> = _connectedPeers.asStateFlow()

    private val _inputLevel = MutableStateFlow(0f)
    override val inputLevel: StateFlow<Float> = _inputLevel.asStateFlow()

    private val _outputLevel = MutableStateFlow(0f)
    override val outputLevel: StateFlow<Float> = _outputLevel.asStateFlow()

    private val _incomingTextFrames = MutableSharedFlow<MeshTextWireFrame>(extraBufferCapacity = 64)
    override val incomingTextFrames: SharedFlow<MeshTextWireFrame> = _incomingTextFrames.asSharedFlow()

    private val _incomingGpsFrames = MutableSharedFlow<ConvoyTelemetryFrame>(extraBufferCapacity = 64)
    override val incomingGpsFrames: SharedFlow<ConvoyTelemetryFrame> = _incomingGpsFrames.asSharedFlow()

    private val _incomingEmergencyAlerts = MutableSharedFlow<Unit>(extraBufferCapacity = 16)
    override val incomingEmergencyAlerts: SharedFlow<Unit> = _incomingEmergencyAlerts.asSharedFlow()

    private val _localGpsCoordinate = MutableStateFlow<GpsCoordinate?>(null)
    override val localGpsCoordinate: StateFlow<GpsCoordinate?> = _localGpsCoordinate.asStateFlow()

    private val _helmetAccessoryState = MutableStateFlow(HelmetAccessoryState())
    override val helmetAccessoryState: StateFlow<HelmetAccessoryState> = _helmetAccessoryState.asStateFlow()

    private val _isCloudBridgeConnected = MutableStateFlow(false)
    override val isCloudBridgeConnected: StateFlow<Boolean> = _isCloudBridgeConnected.asStateFlow()

    private val _isRepeaterModeActive = MutableStateFlow(false)
    override val isRepeaterModeActive: StateFlow<Boolean> = _isRepeaterModeActive.asStateFlow()

    private val _repeaterTelemetry = MutableStateFlow<RepeaterTelemetry?>(null)
    override val repeaterTelemetry: StateFlow<RepeaterTelemetry?> = _repeaterTelemetry.asStateFlow()

    private val _incomingRepeaterPongs = MutableSharedFlow<RepeaterPongPayload>(extraBufferCapacity = 16)
    override val incomingRepeaterPongs: SharedFlow<RepeaterPongPayload> = _incomingRepeaterPongs.asSharedFlow()

    private val _incomingRepeaterBeacons = MutableSharedFlow<RepeaterBeaconPayload>(extraBufferCapacity = 16)
    override val incomingRepeaterBeacons: SharedFlow<RepeaterBeaconPayload> = _incomingRepeaterBeacons.asSharedFlow()

    private val _trailMapSnapshot = MutableStateFlow(TrailMapSnapshot())
    override val trailMapSnapshot: StateFlow<TrailMapSnapshot> = _trailMapSnapshot.asStateFlow()

    private val _fileTransfers = MutableStateFlow<List<FileTransferProgress>>(emptyList())
    override val fileTransfers: StateFlow<List<FileTransferProgress>> = _fileTransfers.asStateFlow()

    private val _storedTrails = MutableStateFlow<List<TrailPolyline>>(emptyList())
    override val storedTrails: StateFlow<List<TrailPolyline>> = _storedTrails.asStateFlow()

    private val _geofenceSnapshot = MutableStateFlow(org.nowni.intercom_alpha.telemetry.ConvoyGeofenceSnapshot())
    override val geofenceSnapshot: StateFlow<org.nowni.intercom_alpha.telemetry.ConvoyGeofenceSnapshot> = _geofenceSnapshot.asStateFlow()

    private val _powerGovernorState = MutableStateFlow(org.nowni.intercom_alpha.power.PowerGovernorState())
    override val powerGovernorState: StateFlow<org.nowni.intercom_alpha.power.PowerGovernorState> = _powerGovernorState.asStateFlow()

    private val _crashSnapshot = MutableStateFlow(org.nowni.intercom_alpha.safety.CrashCountdownSnapshot())
    override val crashSnapshot: StateFlow<org.nowni.intercom_alpha.safety.CrashCountdownSnapshot> = _crashSnapshot.asStateFlow()

    private val _latestVoiceCommand = MutableStateFlow<org.nowni.intercom_alpha.audio.CommandDetection?>(null)
    override val latestVoiceCommand: StateFlow<org.nowni.intercom_alpha.audio.CommandDetection?> = _latestVoiceCommand.asStateFlow()

    private val _routingSnapshot = MutableStateFlow(
        RoutingSnapshot(
            localNodeId = "android-local",
            activeRoutes = emptyList(),
            totalDirectedPackets = 0L,
            totalFloodedPackets = 0L,
            airtimeSavingsPercentage = 0.0,
            timestampMs = 0L
        )
    )
    override val routingSnapshot: StateFlow<RoutingSnapshot> = _routingSnapshot.asStateFlow()

    private val _federationSnapshot = MutableStateFlow(
        org.nowni.intercom_alpha.mesh.federation.FederationSnapshot(
            localGroupId = "squad-android",
            localRole = org.nowni.intercom_alpha.mesh.federation.GatewayRole.PRIMARY,
            bridgeState = org.nowni.intercom_alpha.mesh.federation.FederationBridgeState.DISCONNECTED,
            federatedGroups = emptyList(),
            activePolicy = org.nowni.intercom_alpha.mesh.federation.CrossGroupPolicy.CAPTAIN_ONLY,
            totalRelayedPacketsIn = 0L,
            totalRelayedPacketsOut = 0L,
            totalDroppedPolicyViolations = 0L,
            lastRelayedTimestampMs = 0L
        )
    )
    override val federationSnapshot: StateFlow<org.nowni.intercom_alpha.mesh.federation.FederationSnapshot> = _federationSnapshot.asStateFlow()

    private val _qosSnapshot = MutableStateFlow(org.nowni.intercom_alpha.mesh.qos.QoSSnapshot())
    override val qosSnapshot: StateFlow<org.nowni.intercom_alpha.mesh.qos.QoSSnapshot> = _qosSnapshot.asStateFlow()

    private val _failoverSnapshot = MutableStateFlow(org.nowni.intercom_alpha.mesh.failover.FailoverMetrics())
    override val failoverSnapshot: StateFlow<org.nowni.intercom_alpha.mesh.failover.FailoverMetrics> = _failoverSnapshot.asStateFlow()

    private val _snapshotProgress = MutableStateFlow<org.nowni.intercom_alpha.mesh.visual.SnapshotTransferProgress?>(null)
    override val snapshotProgress: StateFlow<org.nowni.intercom_alpha.mesh.visual.SnapshotTransferProgress?> = _snapshotProgress.asStateFlow()

    private val _multiRadioState = MutableStateFlow(org.nowni.intercom_alpha.mesh.radio.MultiRadioState())
    override val multiRadioState: StateFlow<org.nowni.intercom_alpha.mesh.radio.MultiRadioState> = _multiRadioState.asStateFlow()

    private val _rekeyEpochSnapshot = MutableStateFlow(org.nowni.intercom_alpha.mesh.security.RekeyEpochSnapshot())
    override val rekeyEpochSnapshot: StateFlow<org.nowni.intercom_alpha.mesh.security.RekeyEpochSnapshot> = _rekeyEpochSnapshot.asStateFlow()

    private val _satelliteBridgeStatus = MutableStateFlow(org.nowni.intercom_alpha.mesh.satellite.SatelliteBridgeStatus())
    override val satelliteBridgeStatus: StateFlow<org.nowni.intercom_alpha.mesh.satellite.SatelliteBridgeStatus> = _satelliteBridgeStatus.asStateFlow()

    private val _phyNegotiationSnapshot = MutableStateFlow(org.nowni.intercom_alpha.mesh.phy.PhyNegotiationSnapshot())
    override val phyNegotiationSnapshot: StateFlow<org.nowni.intercom_alpha.mesh.phy.PhyNegotiationSnapshot> = _phyNegotiationSnapshot.asStateFlow()

    private val _wearableCompanionSnapshot = MutableStateFlow(org.nowni.intercom_alpha.mesh.wearable.WearableCompanionSnapshot())
    override val wearableCompanionSnapshot: StateFlow<org.nowni.intercom_alpha.mesh.wearable.WearableCompanionSnapshot> = _wearableCompanionSnapshot.asStateFlow()

    private val _spectralNoiseSnapshot = MutableStateFlow(org.nowni.intercom_alpha.audio.SpectralNoiseSnapshot())
    override val spectralNoiseSnapshot: StateFlow<org.nowni.intercom_alpha.audio.SpectralNoiseSnapshot> = _spectralNoiseSnapshot.asStateFlow()

    private val _voxStateSnapshot = MutableStateFlow(org.nowni.intercom_alpha.audio.VoxStateSnapshot())
    override val voxStateSnapshot: StateFlow<org.nowni.intercom_alpha.audio.VoxStateSnapshot> = _voxStateSnapshot.asStateFlow()

    private val _airtimeCongestionSnapshot = MutableStateFlow(org.nowni.intercom_alpha.mesh.qos.AirtimeCongestionSnapshot())
    override val airtimeCongestionSnapshot: StateFlow<org.nowni.intercom_alpha.mesh.qos.AirtimeCongestionSnapshot> = _airtimeCongestionSnapshot.asStateFlow()

    private val _linkQualitySnapshot = MutableStateFlow(
        org.nowni.intercom_alpha.mesh.ClusterLinkHealth(
            peerCount = 0,
            averageScore = 100,
            worstScore = 100,
            bestScore = 100,
            overallGrade = org.nowni.intercom_alpha.mesh.LinkQualityGrade.EXCELLENT,
            peerScores = emptyList()
        )
    )
    override val linkQualitySnapshot: StateFlow<org.nowni.intercom_alpha.mesh.ClusterLinkHealth> = _linkQualitySnapshot.asStateFlow()

    private val _adaptiveBitrateSnapshot = MutableStateFlow(
        org.nowni.intercom_alpha.audio.BitrateEngineTelemetry(
            activeProfile = org.nowni.intercom_alpha.common.AudioProfile.MEDIUM,
            effectiveBitrateKbps = 32,
            effectiveFrameDurationMs = 20,
            candidateProfile = org.nowni.intercom_alpha.common.AudioProfile.MEDIUM,
            consecutivePristineCycles = 0,
            hysteresisThresholdCycles = 3,
            isPinned = false,
            clusterPolicy = org.nowni.intercom_alpha.audio.ClusterPolicy.WORST_LINK,
            governingScore = 100,
            governingGrade = org.nowni.intercom_alpha.mesh.LinkQualityGrade.EXCELLENT,
            lastTransitionReason = "Initial baseline",
            timestampMs = 0L
        )
    )
    override val adaptiveBitrateSnapshot: StateFlow<org.nowni.intercom_alpha.audio.BitrateEngineTelemetry> = _adaptiveBitrateSnapshot.asStateFlow()

    private val _fecTelemetrySnapshot = MutableStateFlow(
        org.nowni.intercom_alpha.audio.FecTelemetry(
            activeRatio = org.nowni.intercom_alpha.audio.FecRatio.RATIO_4_1,
            totalPacketsEncoded = 0L,
            totalParityGenerated = 0L,
            totalPacketsReceived = 0L,
            totalPacketsRecovered = 0L,
            totalBlocksCompleted = 0L,
            totalBlocksRecovered = 0L,
            totalBlocksUnrecoverable = 0L
        )
    )
    override val fecTelemetrySnapshot: StateFlow<org.nowni.intercom_alpha.audio.FecTelemetry> = _fecTelemetrySnapshot.asStateFlow()

    private val _plcTelemetrySnapshot = MutableStateFlow(org.nowni.intercom_alpha.audio.PlcTelemetry())
    override val plcTelemetrySnapshot: StateFlow<org.nowni.intercom_alpha.audio.PlcTelemetry> = _plcTelemetrySnapshot.asStateFlow()

    private val _bleMtuSnapshot = MutableStateFlow(
        org.nowni.intercom_alpha.mesh.BleMtuTelemetry(
            negotiatedMtu = 247,
            effectivePayloadCapacity = 240,
            totalFramesIngested = 0L,
            totalPacketsEmitted = 0L,
            averageFramesPerPacket = 0.0,
            packingEfficiencyPct = 0.0,
            rfPacketReductionPct = 0.0
        )
    )
    override val bleMtuSnapshot: StateFlow<org.nowni.intercom_alpha.mesh.BleMtuTelemetry> = _bleMtuSnapshot.asStateFlow()

    override fun updateBleMtuTelemetry(telemetry: org.nowni.intercom_alpha.mesh.BleMtuTelemetry) {
        _bleMtuSnapshot.value = telemetry
    }

    override fun setNegotiatedMtu(mtu: Int) {
        _bleMtuSnapshot.value = _bleMtuSnapshot.value.copy(negotiatedMtu = mtu)
    }

    private val _elevationProfileSnapshot = MutableStateFlow(org.nowni.intercom_alpha.geo.ConvoyElevationProfile())
    override val elevationProfileSnapshot: StateFlow<org.nowni.intercom_alpha.geo.ConvoyElevationProfile> = _elevationProfileSnapshot.asStateFlow()

    override fun updateElevationProfile(profile: org.nowni.intercom_alpha.geo.ConvoyElevationProfile) {
        _elevationProfileSnapshot.value = profile
    }

    private val _phySwitcherSnapshot = MutableStateFlow(org.nowni.intercom_alpha.mesh.PhySwitcherSnapshot())
    override val phySwitcherSnapshot: StateFlow<org.nowni.intercom_alpha.mesh.PhySwitcherSnapshot> = _phySwitcherSnapshot.asStateFlow()

    override fun updatePhySwitcherSnapshot(snapshot: org.nowni.intercom_alpha.mesh.PhySwitcherSnapshot) {
        _phySwitcherSnapshot.value = snapshot
    }

    private val _meshCongestionSnapshot = MutableStateFlow(org.nowni.intercom_alpha.mesh.MeshCongestionSnapshot())
    override val meshCongestionSnapshot: StateFlow<org.nowni.intercom_alpha.mesh.MeshCongestionSnapshot> = _meshCongestionSnapshot.asStateFlow()

    override fun updateMeshCongestionSnapshot(snapshot: org.nowni.intercom_alpha.mesh.MeshCongestionSnapshot) {
        _meshCongestionSnapshot.value = snapshot
    }

    var phySwitcher: org.nowni.intercom_alpha.mesh.AdaptivePhySwitcher? = null
        private set
    var meshCongestionGovernor: org.nowni.intercom_alpha.mesh.MeshCongestionGovernor? = null
        private set

    var channelManager: ChannelManager? = null
        private set
    var directedRouter: DirectedMeshRouter? = null
        private set
    var interGroupGateway: org.nowni.intercom_alpha.mesh.federation.InterGroupGateway? = null
        private set
    var qosScheduler: org.nowni.intercom_alpha.mesh.qos.MeshQoSScheduler? = null
        private set
    var failoverArbiter: org.nowni.intercom_alpha.mesh.failover.MultiPathFailoverArbiter? = null
        private set
    var snapshotManager: org.nowni.intercom_alpha.mesh.visual.SnapshotTransferManager? = null
        private set
    var multiRadioArbiter: org.nowni.intercom_alpha.mesh.radio.MultiRadioArbiter? = null
        private set
    var groupRekeyProtocol: org.nowni.intercom_alpha.mesh.security.GroupRekeyProtocol? = null
        private set
    var satelliteBridge: org.nowni.intercom_alpha.mesh.satellite.SatelliteGatewayBridge? = null
        private set
    var phyArbiter: org.nowni.intercom_alpha.mesh.phy.AdaptivePhyArbiter? = null
        private set
    var wearableProtocol: org.nowni.intercom_alpha.mesh.wearable.WearableCompanionProtocol? = null
        private set
    var spectralSuppressor: org.nowni.intercom_alpha.audio.SpectralNoiseSuppressor? = null
        private set
    var wakeWordEngine: org.nowni.intercom_alpha.audio.AcousticWakeWordEngine? = null
        private set
    var congestionGovernor: org.nowni.intercom_alpha.mesh.qos.AirtimeCongestionGovernor? = null
        private set
    var blackboxRecorder: EmergencyBlackboxRecorder? = null
        private set
    var helmetAccessoryManager: HelmetAccessoryManager? = null
        private set
    var repeaterService: MeshRepeaterService? = null
        private set
    var trailMapManager: TrailMapManager? = null
        private set
    var fileTransferManager: MeshFileTransferManager? = null
        private set
    var geofenceEngine: org.nowni.intercom_alpha.telemetry.ConvoyGeofenceEngine? = null
        private set
    var batteryGovernor: org.nowni.intercom_alpha.power.BatteryGovernor? = null
        private set
    var crashDetector: org.nowni.intercom_alpha.safety.CrashDetector? = null
        private set
    var voiceCommandRecognizer: org.nowni.intercom_alpha.audio.VoiceCommandRecognizer? = null
        private set

    private var boundService: IntercomForegroundService? = null
    private var syncJob: Job? = null

    companion object {
        val instance by lazy { AndroidPlatformBridge() }
    }

    override fun attachSubsystems(
        channelManager: ChannelManager,
        blackboxRecorder: EmergencyBlackboxRecorder,
        helmetAccessoryManager: HelmetAccessoryManager?,
        repeaterService: MeshRepeaterService?,
        trailMapManager: TrailMapManager?,
        fileTransferManager: MeshFileTransferManager?,
        geofenceEngine: org.nowni.intercom_alpha.telemetry.ConvoyGeofenceEngine?,
        batteryGovernor: org.nowni.intercom_alpha.power.BatteryGovernor?,
        crashDetector: org.nowni.intercom_alpha.safety.CrashDetector?,
        voiceCommandRecognizer: org.nowni.intercom_alpha.audio.VoiceCommandRecognizer?,
        directedRouter: DirectedMeshRouter?,
        interGroupGateway: org.nowni.intercom_alpha.mesh.federation.InterGroupGateway?,
        qosScheduler: org.nowni.intercom_alpha.mesh.qos.MeshQoSScheduler?,
        failoverArbiter: org.nowni.intercom_alpha.mesh.failover.MultiPathFailoverArbiter?,
        snapshotManager: org.nowni.intercom_alpha.mesh.visual.SnapshotTransferManager?,
        multiRadioArbiter: org.nowni.intercom_alpha.mesh.radio.MultiRadioArbiter?,
        groupRekeyProtocol: org.nowni.intercom_alpha.mesh.security.GroupRekeyProtocol?,
        satelliteBridge: org.nowni.intercom_alpha.mesh.satellite.SatelliteGatewayBridge?,
        phyArbiter: org.nowni.intercom_alpha.mesh.phy.AdaptivePhyArbiter?,
        wearableProtocol: org.nowni.intercom_alpha.mesh.wearable.WearableCompanionProtocol?,
        spectralSuppressor: org.nowni.intercom_alpha.audio.SpectralNoiseSuppressor?,
        wakeWordEngine: org.nowni.intercom_alpha.audio.AcousticWakeWordEngine?,
        congestionGovernor: org.nowni.intercom_alpha.mesh.qos.AirtimeCongestionGovernor?,
        phySwitcher: org.nowni.intercom_alpha.mesh.AdaptivePhySwitcher?,
        meshCongestionGovernor: org.nowni.intercom_alpha.mesh.MeshCongestionGovernor?
    ) {
        this.channelManager = channelManager
        this.blackboxRecorder = blackboxRecorder
        this.helmetAccessoryManager = helmetAccessoryManager
        this.repeaterService = repeaterService
        this.trailMapManager = trailMapManager
        this.fileTransferManager = fileTransferManager
        this.geofenceEngine = geofenceEngine
        this.batteryGovernor = batteryGovernor
        this.crashDetector = crashDetector
        this.voiceCommandRecognizer = voiceCommandRecognizer
        this.directedRouter = directedRouter
        this.interGroupGateway = interGroupGateway
        this.qosScheduler = qosScheduler
        this.failoverArbiter = failoverArbiter
        this.snapshotManager = snapshotManager
        this.multiRadioArbiter = multiRadioArbiter
        this.groupRekeyProtocol = groupRekeyProtocol
        this.satelliteBridge = satelliteBridge
        this.phyArbiter = phyArbiter
        this.wearableProtocol = wearableProtocol
        this.spectralSuppressor = spectralSuppressor
        this.wakeWordEngine = wakeWordEngine
        this.congestionGovernor = congestionGovernor
        this.phySwitcher = phySwitcher
        this.meshCongestionGovernor = meshCongestionGovernor

        failoverArbiter?.let { arbiter ->
            scope.launch {
                arbiter.metrics.collect { snapshot ->
                    _failoverSnapshot.value = snapshot
                }
            }
        }

        qosScheduler?.let { scheduler ->
            scope.launch {
                scheduler.qosSnapshot.collect { snapshot ->
                    _qosSnapshot.value = snapshot
                }
            }
        }

        interGroupGateway?.let { gateway ->
            scope.launch {
                while (isActive) {
                    val snapshot = gateway.getSnapshot(System.currentTimeMillis())
                    _federationSnapshot.value = snapshot
                    kotlinx.coroutines.delay(2000L)
                }
            }
        }

        directedRouter?.let { router ->
            scope.launch {
                while (isActive) {
                    val snapshot = router.getSnapshot(System.currentTimeMillis())
                    _routingSnapshot.value = snapshot
                    kotlinx.coroutines.delay(2000L)
                }
            }
        }

        crashDetector?.let { detector ->
            scope.launch {
                detector.countdownSnapshot.collect { snapshot ->
                    _crashSnapshot.value = snapshot
                }
            }
            scope.launch {
                detector.alertPackets.collect { alert ->
                    val payload = org.nowni.intercom_alpha.safety.CrashDetector.encodeAlertPayload(alert)
                    sendControlPacket(MeshPacket.Control(senderId = "android-local", type = ControlType.CRASH_ALERT, payload = payload))
                }
            }
        }

        voiceCommandRecognizer?.let { recognizer ->
            scope.launch {
                recognizer.latestDetection.collect { detection ->
                    _latestVoiceCommand.value = detection
                }
            }
        }

        geofenceEngine?.let { engine ->
            scope.launch {
                engine.geofenceState.collect { snapshot ->
                    _geofenceSnapshot.value = snapshot
                }
            }
        }

        batteryGovernor?.let { governor ->
            scope.launch {
                governor.governorState.collect { state ->
                    _powerGovernorState.value = state
                }
            }
        }

        helmetAccessoryManager?.let { accessoryMgr ->
            scope.launch {
                accessoryMgr.accessoryState.collect { state ->
                    _helmetAccessoryState.value = state
                }
            }
        }

        trailMapManager?.let { mapMgr ->
            scope.launch {
                mapMgr.snapshot.collect { snap ->
                    _trailMapSnapshot.value = snap
                }
            }
        }

        fileTransferManager?.let { ftm ->
            scope.launch {
                ftm.activeTransfers.collect { transfers ->
                    _fileTransfers.value = transfers
                }
            }
            scope.launch {
                ftm.storedTrails.collect { trails ->
                    _storedTrails.value = trails
                }
            }
            ftm.onSendChunk = { chunk, _ ->
                val bytes = MeshFileTransferEngine.serializeChunk(chunk)
                sendControlPacket(MeshPacket.Control(senderId = "android-local", type = ControlType.FILE_CHUNK, payload = bytes))
            }
            ftm.onSendAck = { ack, _ ->
                val bytes = MeshFileTransferEngine.serializeAck(ack)
                sendControlPacket(MeshPacket.Control(senderId = "android-local", type = ControlType.FILE_ACK, payload = bytes))
            }
        }

        snapshotManager?.let { mgr ->
            scope.launch {
                mgr.activeTransfers.collect { transfers ->
                    _snapshotProgress.value = transfers.firstOrNull()
                }
            }
        }

        multiRadioArbiter?.let { arbiter ->
            scope.launch {
                arbiter.state.collect { state ->
                    _multiRadioState.value = state
                }
            }
        }

        groupRekeyProtocol?.let { rekey ->
            scope.launch {
                _rekeyEpochSnapshot.value = rekey.getSnapshot()
                rekey.events.collect { _ ->
                    _rekeyEpochSnapshot.value = rekey.getSnapshot()
                }
            }
        }

        satelliteBridge?.let { sat ->
            scope.launch {
                sat.status.collect { status ->
                    _satelliteBridgeStatus.value = status
                }
            }
        }

        phyArbiter?.let { phy ->
            scope.launch {
                _phyNegotiationSnapshot.value = phy.getSnapshot()
                phy.negotiationEvents.collect { event ->
                    _phyNegotiationSnapshot.value = phy.getSnapshot().copy(lastEvent = event)
                }
            }
        }

        wearableProtocol?.let { wearable ->
            scope.launch {
                _wearableCompanionSnapshot.value = wearable.getSnapshot()
                launch {
                    wearable.pttState.collect {
                        _wearableCompanionSnapshot.value = wearable.getSnapshot()
                    }
                }
                launch {
                    wearable.riderDistressStatus.collect {
                        _wearableCompanionSnapshot.value = wearable.getSnapshot()
                    }
                }
                launch {
                    wearable.latestVitals.collect {
                        _wearableCompanionSnapshot.value = wearable.getSnapshot()
                    }
                }
            }
        }

        spectralSuppressor?.let { suppressor ->
            scope.launch {
                _spectralNoiseSnapshot.value = suppressor.getSnapshot()
                suppressor.latestDiagnostics.collect { _ ->
                    _spectralNoiseSnapshot.value = suppressor.getSnapshot()
                }
            }
        }

        wakeWordEngine?.let { engine ->
            scope.launch {
                _voxStateSnapshot.value = engine.getSnapshot()
                launch {
                    engine.voxState.collect {
                        _voxStateSnapshot.value = engine.getSnapshot()
                    }
                }
                launch {
                    engine.latestEvent.collect {
                        _voxStateSnapshot.value = engine.getSnapshot()
                    }
                }
            }
        }

        congestionGovernor?.let { governor ->
            scope.launch {
                governor.metrics.collect { metrics ->
                    _airtimeCongestionSnapshot.value = metrics
                }
            }
        }

        phySwitcher?.let { switcher ->
            scope.launch {
                _phySwitcherSnapshot.value = switcher.getSnapshot()
                switcher.switchEvents.collect { _ ->
                    _phySwitcherSnapshot.value = switcher.getSnapshot()
                }
            }
        }

        meshCongestionGovernor?.let { governor ->
            scope.launch {
                governor.metrics.collect { metrics ->
                    _meshCongestionSnapshot.value = metrics
                }
            }
        }
    }

    fun bindService(service: IntercomForegroundService) {
        Log.d(TAG, "Binding IntercomForegroundService to AndroidPlatformBridge")
        boundService = service
        syncJob?.cancel()

        syncJob = scope.launch {
            // 1. Sync PTT state (including headset hardware button events)
            launch {
                service.isTransmitting.collect { active ->
                    _isTransmitting.value = active
                }
            }

            // 2. Sync BLE Mesh connected peers
            launch {
                service.connectedPeers.collect { peers ->
                    _connectedPeers.value = peers
                }
            }

            // 3. Sync real-time microphone RMS level
            launch(Dispatchers.Default) {
                try {
                    for (level in service.audioEngine.inputLevel) {
                        _inputLevel.value = level
                    }
                } catch (_: ClosedReceiveChannelException) {
                } catch (e: Exception) {
                    if (isActive) Log.w(TAG, "Audio inputLevel channel closed", e)
                }
            }

            // 4. Sync real-time speaker RMS level
            launch(Dispatchers.Default) {
                try {
                    for (level in service.audioEngine.outputLevel) {
                        _outputLevel.value = level
                    }
                } catch (_: ClosedReceiveChannelException) {
                } catch (e: Exception) {
                    if (isActive) Log.w(TAG, "Audio outputLevel channel closed", e)
                }
            }
        }
    }

    fun unbindService() {
        Log.d(TAG, "Unbinding IntercomForegroundService from AndroidPlatformBridge")
        syncJob?.cancel()
        syncJob = null
        boundService = null
        _isTransmitting.value = false
        _inputLevel.value = 0f
        _outputLevel.value = 0f
    }

    override fun setPttActive(active: Boolean) {
        Log.d(TAG, "setPttActive($active) requested from UI")
        _isTransmitting.value = active
        boundService?.setTransmitting(active)
    }

    override fun setRepeaterModeActive(active: Boolean) {
        Log.d(TAG, "setRepeaterModeActive($active) requested from UI")
        _isRepeaterModeActive.value = active
        boundService?.setRepeaterMode(active)
    }

    override fun updateRepeaterTelemetry(telemetry: RepeaterTelemetry?) {
        _repeaterTelemetry.value = telemetry
    }

    override fun updateTrailMapSnapshot(snapshot: TrailMapSnapshot) {
        _trailMapSnapshot.value = snapshot
    }

    override fun updateFileTransfers(transfers: List<FileTransferProgress>) {
        _fileTransfers.value = transfers
    }

    override fun updateStoredTrails(trails: List<TrailPolyline>) {
        _storedTrails.value = trails
    }

    override fun updateGeofenceSnapshot(snapshot: org.nowni.intercom_alpha.telemetry.ConvoyGeofenceSnapshot) {
        _geofenceSnapshot.value = snapshot
    }

    override fun updatePowerGovernorState(state: org.nowni.intercom_alpha.power.PowerGovernorState) {
        _powerGovernorState.value = state
    }

    override fun updateCrashSnapshot(snapshot: org.nowni.intercom_alpha.safety.CrashCountdownSnapshot) {
        _crashSnapshot.value = snapshot
    }

    override fun updateLatestVoiceCommand(detection: org.nowni.intercom_alpha.audio.CommandDetection?) {
        _latestVoiceCommand.value = detection
    }

    override fun updateRoutingSnapshot(snapshot: RoutingSnapshot) {
        _routingSnapshot.value = snapshot
    }

    override fun initiateRouteDiscovery(destinationId: String) {
        scope.launch {
            directedRouter?.routingEngine?.initiateRouteDiscovery(destinationId, System.currentTimeMillis())?.let { rreq ->
                val payload = RoutingSerializer.encodeRreq(rreq)
                sendControlPacket(MeshPacket.Control("android-local", ControlType.ROUTE_REQUEST, payload))
            }
        }
    }

    override fun cancelCrashCountdown() {
        Log.i(TAG, "cancelCrashCountdown requested from UI")
        scope.launch {
            crashDetector?.cancelCountdown()
        }
    }

    override fun triggerManualCrashSos() {
        Log.i(TAG, "triggerManualCrashSos requested from UI")
        scope.launch {
            crashDetector?.triggerManualCrashAlert()
        }
    }

    override fun processImuReading(reading: org.nowni.intercom_alpha.safety.ImuReading) {
        scope.launch {
            crashDetector?.processImuReading(reading)
        }
    }

    override fun processVoiceAudio(samples: ShortArray, timestampMs: Long) {
        scope.launch {
            voiceCommandRecognizer?.processPcmSamples(samples, timestampMs)
        }
    }

    override fun updateFederationSnapshot(snapshot: org.nowni.intercom_alpha.mesh.federation.FederationSnapshot) {
        _federationSnapshot.value = snapshot
    }

    override fun updateQoSSnapshot(snapshot: org.nowni.intercom_alpha.mesh.qos.QoSSnapshot) {
        _qosSnapshot.value = snapshot
    }

    override fun updateFailoverSnapshot(metrics: org.nowni.intercom_alpha.mesh.failover.FailoverMetrics) {
        _failoverSnapshot.value = metrics
    }

    override fun updateSnapshotProgress(progress: org.nowni.intercom_alpha.mesh.visual.SnapshotTransferProgress?) {
        _snapshotProgress.value = progress
    }

    override fun updateMultiRadioState(state: org.nowni.intercom_alpha.mesh.radio.MultiRadioState) {
        _multiRadioState.value = state
    }

    override fun updateRekeyEpochSnapshot(snapshot: org.nowni.intercom_alpha.mesh.security.RekeyEpochSnapshot) {
        _rekeyEpochSnapshot.value = snapshot
    }

    override fun setPreferredRadioForBulk(radio: org.nowni.intercom_alpha.mesh.radio.RadioType) {
        _multiRadioState.value = _multiRadioState.value.copy(bulkTransferPreferredRadio = radio)
    }

    override fun initiateManualRekey(reason: org.nowni.intercom_alpha.mesh.security.RekeyTriggerReason): org.nowni.intercom_alpha.mesh.security.RekeyControlPacket? {
        val rekey = groupRekeyProtocol ?: return null
        var result: org.nowni.intercom_alpha.mesh.security.RekeyControlPacket? = null
        kotlinx.coroutines.runBlocking {
            result = rekey.initiateRekey(reason)
        }
        result?.let { packet ->
            try {
                val jsonStr = kotlinx.serialization.json.Json.encodeToString(
                    org.nowni.intercom_alpha.mesh.security.RekeyControlPacket.serializer(),
                    packet
                )
                sendControlPacket(MeshPacket.Control("android-local", ControlType.EPOCH_ROLLOVER, jsonStr.encodeToByteArray()))
            } catch (e: Exception) {
                Log.e(TAG, "Error encoding rekey packet", e)
            }
            _rekeyEpochSnapshot.value = rekey.getSnapshot(System.currentTimeMillis())
        }
        return result
    }

    override fun updateSatelliteBridgeStatus(status: org.nowni.intercom_alpha.mesh.satellite.SatelliteBridgeStatus) {
        _satelliteBridgeStatus.value = status
    }

    override fun updatePhyNegotiationSnapshot(snapshot: org.nowni.intercom_alpha.mesh.phy.PhyNegotiationSnapshot) {
        _phyNegotiationSnapshot.value = snapshot
    }

    override fun updateWearableCompanionSnapshot(snapshot: org.nowni.intercom_alpha.mesh.wearable.WearableCompanionSnapshot) {
        _wearableCompanionSnapshot.value = snapshot
    }

    override fun updateSpectralNoiseSnapshot(snapshot: org.nowni.intercom_alpha.audio.SpectralNoiseSnapshot) {
        _spectralNoiseSnapshot.value = snapshot
    }

    override fun updateVoxStateSnapshot(snapshot: org.nowni.intercom_alpha.audio.VoxStateSnapshot) {
        _voxStateSnapshot.value = snapshot
    }

    override fun updateAirtimeCongestionSnapshot(snapshot: org.nowni.intercom_alpha.mesh.qos.AirtimeCongestionSnapshot) {
        _airtimeCongestionSnapshot.value = snapshot
    }

    override fun updateLinkQualitySnapshot(health: org.nowni.intercom_alpha.mesh.ClusterLinkHealth) {
        _linkQualitySnapshot.value = health
    }

    override fun updateAdaptiveBitrateSnapshot(telemetry: org.nowni.intercom_alpha.audio.BitrateEngineTelemetry) {
        _adaptiveBitrateSnapshot.value = telemetry
    }

    override fun updateFecTelemetry(telemetry: org.nowni.intercom_alpha.audio.FecTelemetry) {
        _fecTelemetrySnapshot.value = telemetry
    }

    override fun updatePlcTelemetry(telemetry: org.nowni.intercom_alpha.audio.PlcTelemetry) {
        _plcTelemetrySnapshot.value = telemetry
    }

    override fun setFecRatio(ratio: org.nowni.intercom_alpha.audio.FecRatio) {
        _fecTelemetrySnapshot.value = _fecTelemetrySnapshot.value.copy(activeRatio = ratio)
    }

    override fun pinAudioBitrateProfile(profile: org.nowni.intercom_alpha.common.AudioProfile?) {
        val current = _adaptiveBitrateSnapshot.value
        if (profile != null) {
            _adaptiveBitrateSnapshot.value = current.copy(
                activeProfile = profile,
                effectiveBitrateKbps = profile.bitrateKbps,
                effectiveFrameDurationMs = profile.frameSizeMs,
                isPinned = true,
                lastTransitionReason = "Pinned to ${profile.name}"
            )
        } else {
            _adaptiveBitrateSnapshot.value = current.copy(
                isPinned = false,
                lastTransitionReason = "Pin released: resumed auto"
            )
        }
    }

    override fun setClusterPolicy(policy: org.nowni.intercom_alpha.audio.ClusterPolicy) {
        _adaptiveBitrateSnapshot.value = _adaptiveBitrateSnapshot.value.copy(clusterPolicy = policy)
    }

    override fun setNoiseSuppressionMode(mode: org.nowni.intercom_alpha.audio.NoiseSuppressionMode) {
        spectralSuppressor?.setMode(mode)
        _spectralNoiseSnapshot.value = spectralSuppressor?.getSnapshot() ?: _spectralNoiseSnapshot.value.copy(mode = mode)
    }

    override fun setVoxSensitivity(energyThresholdDb: Float) {
        wakeWordEngine?.setSensitivity(energyThresholdDb)
        _voxStateSnapshot.value = wakeWordEngine?.getSnapshot() ?: _voxStateSnapshot.value.copy(energyDb = energyThresholdDb)
    }

    override fun triggerSatelliteDistressBeacon(message: String): Boolean {
        val sat = satelliteBridge ?: return false
        val coord = _localGpsCoordinate.value
        val loc = org.nowni.intercom_alpha.mesh.satellite.SatelliteGpsLocation(
            latitude = coord?.latitude ?: 0.0,
            longitude = coord?.longitude ?: 0.0,
            altitudeMeters = coord?.altitudeMeters ?: 0.0
        )
        val payload = org.nowni.intercom_alpha.mesh.satellite.SatelliteDispatchPayload(
            dispatchId = "sat-sos-${System.currentTimeMillis()}",
            senderRiderId = "android-local",
            groupId = "fleet-alpha",
            timestamp = System.currentTimeMillis(),
            priority = org.nowni.intercom_alpha.mesh.satellite.SatelliteDispatchPriority.EMERGENCY_SOS_MANUAL,
            location = loc,
            messageText = message
        )
        scope.launch {
            sat.enqueueEmergencyDispatch(payload)
        }
        return true
    }

    override fun processWearablePttClick(pressed: Boolean) {
        scope.launch {
            val state = if (pressed) org.nowni.intercom_alpha.mesh.wearable.PttButtonState.PRESSED else org.nowni.intercom_alpha.mesh.wearable.PttButtonState.RELEASED
            wearableProtocol?.processPttEvent(state, System.currentTimeMillis())
            setPttActive(pressed)
        }
    }

    override fun setFailoverModeOverride(mode: org.nowni.intercom_alpha.mesh.failover.FailoverMode?) {
        scope.launch {
            failoverArbiter?.forceMode(mode, System.currentTimeMillis())
        }
    }

    override fun setFederationPolicy(groupId: String, policy: org.nowni.intercom_alpha.mesh.federation.CrossGroupPolicy) {
        interGroupGateway?.setCrossGroupPolicy(groupId, policy)
        val current = _federationSnapshot.value
        val updated = current.federatedGroups.map { if (it.groupId == groupId) it.copy(policy = policy) else it }
        _federationSnapshot.value = current.copy(federatedGroups = updated, activePolicy = policy)
    }

    override fun createFederationInvite(): String? {
        val gateway = interGroupGateway ?: return null
        val invite = gateway.createFederationInvite(currentTimeMs = System.currentTimeMillis())
        return org.nowni.intercom_alpha.mesh.federation.FederationSerializer.encodeInvite(invite)
    }

    override fun acceptFederationInvite(inviteCode: String): Boolean {
        val gateway = interGroupGateway ?: return false
        val invite = org.nowni.intercom_alpha.mesh.federation.FederationSerializer.decodeInvite(inviteCode) ?: return false
        val ok = gateway.acceptFederationInvite(invite, System.currentTimeMillis())
        if (ok) {
            _federationSnapshot.value = gateway.getSnapshot(System.currentTimeMillis())
        }
        return ok
    }

    override fun sendRepeaterPacket(packet: MeshPacket.Control) {
        sendControlPacket(packet)
    }

    override fun sendControlPacket(packet: MeshPacket.Control) {
        scope.launch(Dispatchers.IO) {
            val service = boundService
            if (service == null) {
                Log.w(TAG, "Cannot sendControlPacket: No service bound")
                return@launch
            }
            try {
                service.meshTransport.sendControl(packet.type, packet.payload)
            } catch (e: Exception) {
                Log.e(TAG, "Error broadcasting control packet (${packet.type})", e)
            }
        }
    }

    override fun sendControlPayload(tag: Byte, payload: ByteArray) {
        scope.launch(Dispatchers.IO) {
            val service = boundService
            if (service == null) {
                Log.w(TAG, "Cannot sendControlPayload: No service bound")
                return@launch
            }
            try {
                val tagged = ByteArray(payload.size + 1)
                tagged[0] = tag
                System.arraycopy(payload, 0, tagged, 1, payload.size)
                service.meshTransport.sendControl(ControlType.SYNC_REQUEST, tagged)
            } catch (e: Exception) {
                Log.e(TAG, "Error broadcasting control payload (tag=$tag)", e)
            }
        }
    }

    fun postIncomingText(wireFrame: MeshTextWireFrame) {
        _incomingTextFrames.tryEmit(wireFrame)
    }

    fun postIncomingGps(telemetryFrame: ConvoyTelemetryFrame) {
        _incomingGpsFrames.tryEmit(telemetryFrame)
    }

    fun postEmergencyAlert() {
        _incomingEmergencyAlerts.tryEmit(Unit)
    }

    fun postLocalGps(coord: GpsCoordinate) {
        _localGpsCoordinate.value = coord
    }

    fun postIncomingRepeaterPong(pong: RepeaterPongPayload) {
        _incomingRepeaterPongs.tryEmit(pong)
    }

    fun postIncomingRepeaterBeacon(beacon: RepeaterBeaconPayload) {
        _incomingRepeaterBeacons.tryEmit(beacon)
    }

    fun postIncomingFileChunk(chunk: FileTransferChunk, senderId: String) {
        scope.launch {
            fileTransferManager?.handleIncomingChunk(chunk, senderId)
        }
    }

    fun postIncomingFileAck(ack: FileTransferAck) {
        scope.launch {
            fileTransferManager?.handleIncomingAck(ack)
        }
    }
}
