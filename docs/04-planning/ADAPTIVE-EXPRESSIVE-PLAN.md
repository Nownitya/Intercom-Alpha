# Adaptive layout and Material 3 Expressive

| Order | Work | Completion check |
| --- | --- | --- |
| 1 | Verify the dependency and startup changes already in the worktree. Android uses Material 3 1.5.0 and Navigation 3 1.2.2. The four requested Adaptive artifacts use 1.4.0-alpha03. | Android debug build, Gradle tests, shared UI JVM tests, and web Wasm compilation pass. Verify iOS simulator compilation on a runner that can load Kotlin/Native. |
| 2 | Adapt cockpit navigation to the available width and height. Keep the selected tab and the motorbike Trail destination as the layout changes. | Check compact width, compact height, medium width, resize, fold posture, and Minimal profile. Confirm Trail still returns to Radar and the selected tab survives layout changes. |
| 3 | Review the actual audio mode and mute controls. Apply Expressive toggle or connected-group APIs where they match the interaction. | Confirm selected and disabled states are conveyed to accessibility services. Verify press, release, and cancellation on the push-to-talk control. |
| 4 | Update existing peer and channel rows with Expressive list treatments where supported. Add list-detail only where a screen already has a meaningful selected detail. | Verify selection, back behavior, accessibility, and restoration in single-pane and wide layouts. |
| 5 | Review discovery, transfer feedback, and secondary actions on the screens that expose them. | Unknown progress, measured progress, completion, and failure remain distinguishable. Secondary actions remain reachable at compact sizes. |

The component and layout documentation reviews are complete. Paging 3 is deferred.

## Implementation status

- The dependency and startup changes passed the Gradle tests, Android debug assembly, shared UI JVM tests, web Wasm compilation, and Kotlin/Native iOS simulator compilation.
- The cockpit switches at 600 dp of available width and 480 dp of available height. The same saved tab drives both navigation presentations. The phone emulator kept Radar selected from the compact bar to a 720 dp rail and back. The motorbike and Minimal profile rules remain in the cockpit.
- VOX exposes checked state. Push-to-talk invokes stop from gesture cleanup. Channel selection exposes its selected state and a 48 dp minimum target. The Convoy roster uses Material list rows.
- The cockpit header opens the existing repeater diagnostics route. The current UI has no dedicated discovery or transfer-progress screen. Adding one calls for a screen and interaction design covering concurrent transfers, completion, failure, and cancellation.
- Fold and tabletop posture, physical headset behavior, and a populated peer roster still need device coverage.
