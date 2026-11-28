---
project: Intercom-Alpha
date: 2026-11-28
type: session-handoff
obsidian_sync: pending
---

# Intercom-Alpha session handoff

## Product direction

Intercom-Alpha started with NearVox as inspiration and the founder's difficulty finding an equivalent in India or Asia. The primary experience is an ongoing offline group intercom for Android and iOS. Riders join once, speak naturally, mute their mic while continuing to listen, and leave when finished. Push-to-talk is secondary. VOX is optional speech-triggered transmission. Bluetooth headset audio runs between the accessory and its own phone. BLE carries inter-phone traffic. The mesh can forward that traffic through intermediate phones. Basecamp is optional and can use an Android phone running stationary repeater mode.

The initial discussion contains the NearVox URL shared by the founder and the Sena WAVE reference. [Intercom App Discussion](https://chatgpt.com/c/6aaf6f6e-226c-83e8-8112-b9db6fcd27ea) · [Find Internet Intercom App](https://chatgpt.com/c/6aae5bfc-3958-83ee-a1b1-2b8e0e0bcde7)

## Research and comparison

Public documentation and store listings were reviewed. The current session did not install or field-test products. NearVox's public listing does not establish installability for a particular Indian account or device. An India App Store result surfaced in research. Treat historical unavailability as the founder's experience and present-day installability as unverified.

| Product | Voice experience | Connection and product lesson |
|---|---|---|
| Intercom-Alpha | Ongoing group call is the target. Both native send paths currently gate on transmit/PTT state. | BLE phone mesh with forwarding, deduplication, routing, audio resilience and optional relay work in the repo. Mixed-device overlapping talk, relay performance and recovery need hardware evidence. |
| [NearVox](https://nearvox.de/en/hilfe/) | Live group conversation, QR onboarding and automatic rejoin. Vendor documents up to eight participants. | Host Wi-Fi/hotspot and peer voice on the local network. Vendor documents host takeover with licensing conditions. Learn from its setup and recovery flow. |
| [Sena WAVE](https://www.sena.com/wave-intercom/) | Friends and geographic group modes. | Cellular voice with a mesh fallback tied to compatible equipment. Learn from continuity feedback. |
| [Cardo Connect](https://play.google.com/store/apps/details?id=com.cardo.smartset) | Companion controls for a paired communicator. | Device-based DMC and Bluetooth. Learn from glanceable status and quick controls. |
| [MeshIt](https://play.google.com/store/apps/details?id=com.pinelabs.meshit) | Offline channels, marketed as a walkie-talkie and bike intercom. | Listing describes phone-to-phone relay and automatic reconnect. Compare hop and reconnect behavior before claiming an advantage. |
| [Intercom for Android](https://play.google.com/store/apps/details?id=com.androidintercom) | Local group calls with optional PTT controls documented in the listing. | Listing describes Bluetooth/Wi-Fi and an iOS counterpart. Compare setup and supported device combinations. |
| [Offline Intercom](https://play.google.com/store/apps/details?id=com.motointercom) | Android group voice with VOX/PTT. | Wi-Fi Direct. Compare reconnect, mic settings and screen-off behavior. |
| [BlinkTalk](https://play.google.com/store/apps/details?id=com.blinkvisa.blinkchat), [Vocari](https://play.google.com/store/apps/details?id=com.vocari.vocari2), [Zello](https://apps.apple.com/in/app/zello-walkie-talkie/id508231856) | Additional leads from the original discovery chat. | Carry forward as reference links. Their current product scope was not independently checked in this handoff. |

## Where the product drifted

- BRD, MRD, PRD, and DESIGN exist. The capability lists and cockpit contract put too much weight on radio controls, advanced telemetry, and operator features relative to the first ride. The MRD comparison omits NearVox. Keep market claims, measured evidence and release targets distinct.
- Android foreground audio and the iOS bridge have separate receive and transmit paths, but the send path is gated. Both cockpits use the first peer as a speaker proxy and hide it while the local user transmits. A VOX lock on Android latches transmitting. Independent local mic, remote speech, and peer reachability need real state.
- Existing work spans QR grouping, Android/iOS BLE transport, encrypted group packets, duplicate suppression, directed routing, congestion control, adaptive PHY policy, jitter buffering, loss concealment, FEC, MTU packing, offline elevation, and optional cloud/phone relay. The existence of a module or a simulator result does not establish an end-to-end rider feature.

## UX and council decisions

Start before departure with Create group, Scan invite, and a mic/audio-route check. During the ride show group reachability, who is speaking when attributable, the local mic state, Mute/Unmute and Leave. Reconnect without another scan when feasible, keep reachable peers audible, and mark stale location as stale. Keep guarded SOS separate. Keep optional VOX/PTT, radio diagnostics and technical details in Settings.

Motorbike bottom navigation uses Intercom, Radar, and Convoy. Trail is directly available in Mountain Trails and reachable through Radar in Motorbike. Android follows Compose Material 3 navigation and iOS follows SwiftUI TabView and SF Symbols. The browser showcase is a design artifact.

Priya reviewed Compose and the foreground audio path. Elena reviewed SwiftUI and the bridge. Sam reviewed rider workflow and accessibility. These three reviewers gave green flags for offline intercom-first, original platform-native UX, and requiring field proof. Noor previously reviewed shared architecture and transport seams. Alex synthesized decisions and verified the mockup logic. Production readiness remains amber. Preserve useful competitor principles and create original layout, assets, wording, and code.

## Sprint and documentation state

- The dedicated report index covers Sprints 01–38. Sprint 37's local closeout is recorded and Sprint 38 has an open progress report.
- ICA-3801 is in progress under the current origin/main → story branch → reviewed PR to main workflow. The working tree has phone-side repeater changes. Device-backed connection, forwarding telemetry, ping/pong and reconnect remain open for the console. Later Sprint 38 phases remain planned.
- Verify the consumer release with mixed Android/iOS pairs and a three-phone forwarding path without direct endpoint reach. Include simultaneous speech, mute preserving receive, join/leave, lock screen, headset disconnect, interruptions, and reconnection with internet off. Record device/OS/app build and field conditions. Keep rollout and Sprint 38 closeout separate from exploratory product review.

Repository references: docs/BRD.md, docs/MRD.md, docs/PRD.md, docs/DESIGN.md, docs/ICA-3801-PLAN.md, docs/native-design-showcase.html, docs/reports/README.md, docs/reports/Sprint-38-Progress-Report.md, and docs/reports/2026-11-25-Sprints-01-38-CEO-Review.md.

## Obsidian placement

Place this handoff under the Intercom-Alpha project's daily notes and link it from the project hub. Cross-link the product decisions from the knowledge base and the active story from the Roadmap and Kanban. Use the repository sprint-report index to audit vault coverage one sprint at a time. The project folder recorded in NOTES.md was unavailable during this update. The live vault and its coverage remain unverified.
