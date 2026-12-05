# Sprint 38 progress report

**Sprint** · Basecamp dispatch and fleet telemetry  
**GSD reference** · Phase 33  
**Target** · `v3.0.0-rc1`  
**Status on 2026-11-25** · Open, Basecamp design approved

| Phase | Status | Evidence needed for closeout |
|---|---|---|
| ICA-3801 | Design approved | Connect to an Android phone running stationary BLE repeater mode. Inspect forwarding, run a link check and recover from a disconnect. |
| ICA-3802 | Planned | Monitor multiple squads and show unavailable telemetry. |
| ICA-3803 | Planned | Complete emergency all-call and incident export with clear outcomes. |
| ICA-3804 | Planned | Verify three remote squads and one Basecamp node and pass release-candidate gates. |

Basecamp is optional for riders. The first relay target is a phone running Intercom-Alpha. Existing Android mesh and repeater messages give the console a protocol to build on. The desktop/web connection and release checks remain open.

Sprint 37 closeout commit 0201dd0 is in main. ICA-3801 started from main on 28 November 2026 under the direct-PR workflow. First device evidence is pending: record a supported operator host connecting to a physical Android phone in stationary repeater mode, receiving telemetry and completing a diagnostic round trip.

The first source check found that Android receives repeater pongs and beacons but does not route incoming pings to a transport-connected repeater service. Phone-side wiring is the next implementation slice. A physical Android phone and a BLE-capable operator host are needed for on-air verification.

## ICA-3801 regression checklist

On 5 December 2026, the Android 11 OnePlus 6T foreground service logged stationary repeater activation. A Windows BLE central discovered the Intercom manufacturer advertisement (−51 dBm), connected, and discovered the writable and notifiable GATT characteristic. Notification subscription returned `Unreachable`. No beacon or diagnostic round trip was verified. The Android GATT server declares the subscription descriptor but has no descriptor-write callback, and outgoing notifications currently target known mesh peers. Verify subscription handling and external-central delivery before advancing to the console.

The follow-up build acknowledged subscription writes, used GATT connection callbacks to track notification recipients, and sent a compact diagnostic frame to external subscribers. On the same phone and Windows host, a probe subscribed, wrote a 338-byte ping, received a matching 185-byte pong and a complete 190-byte beacon, then disconnected and repeated successfully. The second beacon was 191 bytes. The probe reconnect checks the BLE transport. The operator UI, stale-state behavior, and forwarding-count increase with real mesh traffic remain open.

| Area | Required evidence |
| --- | --- |
| Android and audio | Repeater has one authoritative lifecycle tied to the live service. Starting without a service reports failure. Opening or closing the UI does not create a second relay. Repeating bypasses local audio and leaving repeater mode restores audio. |
| Transport and protocol | Pings map to one matching pong. Forwarding preserves the original sender and hop limit. Duplicate and expired envelopes are not forwarded. Verify complete beacon, ping and pong payloads over the phone's actual write and notification path. |
| Operator console | Check adapter support and permission denial, successful telemetry, timeout, late or unmatched pong, disconnect with stale data, then reconnect and a fresh link check. |
| Field QA | Record Android model, Android version, app build, host, browser or desktop version, permissions and the selected transport. Verify incrementing forwarding telemetry with real traffic, and repeat after switching Bluetooth off and back on. |
| Release verification | Record Gradle tests, Android assemble, iOS compilation, desktop/web builds, Graphify and OpenCodeReview where applicable. Keep device evidence separate from automated tests. |

The console and phone-side implementation are reviewed as separate slices. ICA-3801 stays open until the live operator flow passes. The desktop and web entry points currently open the shared app. A remote BLE controller has not been verified.

[Current sprint](../../SPRINT.md) · [Implementation plan](../ICA-3801-PLAN.md) · [Task record](../TASKS.md#sprint-38)
