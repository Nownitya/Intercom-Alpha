---
title: "Sprint 38 → ICA-3801 — Basecamp Console"
type: "plan"
status: "in-progress"
owner: "Nemotron"
last_updated: "2026-12-05"
sprint: "Sprint 38"
branch: "feature/ICA-3801-basecamp-console"
commits: ["806dee6", "5516dc3"]
github_issue: "#8"
github_pr: "#7"
tags: ["sprint-38", "ica-3801", "basecamp", "plan"]
---

# Sprint 38 → ICA-3801 — Basecamp Console

GSD roadmap reference is Phase 33. The owner approved the console direction on 2026-11-25 and the revised ICA-3801 acceptance gate on 2026-12-05. Closeout requires physical Android repeater diagnostics from the internal Windows BLE probe, passing focused JVM tests for shared relay and connection behavior, and the required PR checks and review. Physical mobile operator verification and live forwarding to a distinct BLE mesh peer are tracked in [follow-up #9](https://github.com/Nownitya/Intercom-Alpha/issues/9).

## Product constraints

Riders join with their phones. They can use the phone mic and speaker or a Bluetooth audio device supported by the phone for calls. The audio accessory connects to the rider's phone. Intercom-Alpha uses BLE between phones and mesh forwarding to reach riders beyond a direct link. Optional VOX detects speech and controls transmission within the audio session.

Basecamp is optional for group rides. For Sprint 38, use an Android phone running the app's existing stationary repeater mode as the first verification target. Riders do not need dedicated repeater hardware or a USB accessory.

## Platform Scope (Updated 2025-06-15)

| Platform | Role | Status |
|----------|------|--------|
| **Android App** | Full intercom + repeater mode | ✅ Production |
| **iOS App** | Full intercom + repeater mode | ✅ Production |
| **Desktop App** | Internal testing only | 🧪 Testing |
| **Website** | Landing page only (marketing/portfolio) | 🌐 Landing Page |

**Key Decision (2025-06-15):** Basecamp console runs on **mobile devices only** (Android/iOS) via the phone's stationary repeater mode. Desktop app is retained for internal testing. Website is a static landing page — no console, no Bluetooth, no interactivity.

## 1. Prepare the sprint and verify the phone interface

- Sprint 37 is integrated in main. Start ICA-3801 on a short-lived story branch from current origin/main, target main in the PR, and take one Ralph story at a time.
- Verify the Android phone in stationary repeater mode against the existing MeshTransport GATT contract and MeshRepeaterService beacon and ping/pong formats. Record the app build, Android version, permissions, and evidence of connection, telemetry, and a diagnostic round trip.

### Android prerequisite

Source review on 28 November found that Android's foreground service pauses local audio in repeater mode and consumes inbound repeater beacon and pong messages. Its receive loop has no repeater ping handler. The shared UI creates its own MeshRepeaterService instance, and the Android foreground service has no transport-connected instance to emit diagnostic replies. A console ping cannot establish the planned round trip through that receive path today.

For the first Ralph slice, connect the existing shared MeshRepeaterService to the Android foreground service and route inbound repeater pings to it while stationary repeater mode is active. Reuse the shared beacon and pong payloads and correlate the returned pong with the initiating request. Check mode-off and service-stop behavior. Exercise the service-to-transport path with controlled packet evidence before declaring the phone ready for a console. The console's forwarding and reconnect gates still require an operator host and physical phone.

### GATT boundary to verify

Android currently advertises manufacturer data and its GATT send path targets the mesh peer list. A console acting as a central may connect without entering that list. Before relying on an external console, verify discovery, characteristic subscription, notification delivery to that central, and the full serialized payload size. Keep transport replies and forwarding metrics distinct. Start with one proven operator host, then evaluate the second host against the same regression matrix.

## 2. Build and test the shared connection state

- Use the existing repeater telemetry model and diagnostics where compatible. Read MeshRepeaterService, RepeaterViewModel, and the IntercomHardwareBridge contract before introducing a new module. RepeaterViewModel defaults to a no-op hardware bridge and starts a local repeater. A remote connection needs its own observable state and device-backed events.
- Test a successful connection, forwarding telemetry, a matching diagnostic reply, timeout, unplug or lost connection, and a clean reconnect. Clear incompatible pending requests and label previously received data as stale when connectivity drops. Cover unsupported hosts and permission denial.
- Implement the first supported transport adapter against the verified protocol. Only surface transports that the host supports. Keep OS and browser capabilities in platform-specific code and share the connection state and packet handling.

## 3. Connect the console and verify the exit condition

- Console runs on **mobile devices** (Android/iOS) connecting to a phone in stationary repeater mode. Present connected, connecting, disconnected, and unsupported states. Expose device connection, forwarding metrics, and a link check with success, timeout, and retry feedback.
- Run the required Gradle tests, Android and iOS simulator compile gates, and desktop/web build checks. For ICA-3801, record the physical Android repeater build and OS, real BLE beacons, a correlated ping/pong before and after reconnect, and diagnostic silence with repeater mode off. Use focused JVM tests for timeout, stale telemetry, and shared forwarding telemetry behavior. Exercise the full operator flow on physical mobile hosts and measure live forwarding under [follow-up #9](https://github.com/Nownitya/Intercom-Alpha/issues/9).
- Run Graphify and the OpenCodeReview preview and rule gates before committing. Record findings and address the required severities. Advance to fleet monitoring when ICA-3801 passes its exit condition.

## 4. Website Cleanup (Completed 2025-06-15)

- Removed all Basecamp console / Bluetooth code from web app
- Website is now a static landing page: app showcase, features, platform badges, footer
- No console, no Bluetooth, no interactivity
- Build targets: JS + Wasm only (no JVM)

## 5. Desktop App Status

- Retained for internal testing only (`app:desktopApp`)
- Marked "testing only" in `app/desktopApp/build.gradle.kts`
- Not a production target

---

## Implementation Status

| Sub-task | Status | Commit | Verification |
|----------|--------|--------|--------------|
| ICA-3801-WEB | ✅ Done | 0667a80 | Web JS/Wasm ✅ |
| ICA-3801-DOC | ✅ Done | 5516dc3 | Plan updated |
| ICA-3801-CLEAN | ✅ Done | 0667a80 | Bluetooth removed |
| ICA-3801-MOBILE | ✅ Done | 806dee6 | Android ✅, Tests ✅ |
| ICA-3801-PHYSICAL | Passed revised gate | 35411f0 | OnePlus 6T (Android 11) and Windows BLE probe. Remaining physical checks tracked in #9. |
| ICA-3801-EVIDENCE | Recorded | 35411f0 | Issue #8 records hardware evidence and 11 passing focused JVM tests. |
| ICA-3801-MERGE | ⏳ Pending | — | Awaiting Codex |

---

## Verification Gates

- Android debug build: ✅
- Web JS build: ✅
- Web Wasm build: ✅
- Unit tests: ✅ (5 passed)
- Graphify knowledge graph: ✅ (5306 nodes)

---

## Next Steps

1. **Codex**: Finish the required PR review, enable auto-merge, and verify PR #7 merges into `main`.
2. **Codex**: Close issue #8 after verifying the merge.
3. **Follow-up #9**: Verify the physical mobile operator flow and live mesh forwarding.
