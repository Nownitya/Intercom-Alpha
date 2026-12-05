# Obsidian Vault Structure for Intercom-Alpha

> **Project:** Intercom-Alpha (Off-Grid BLE Mesh Multiplatform Intercom)  
> **Target:** Kotlin Multiplatform (KMP) — Android Compose, iOS SwiftUI, Ktor Server, BLE Mesh, Audio DSP  
> **Methodology:** PARA + Zettelkasten hybrid, integrated with Graphify/MemPalace  

---

## 1. Folder Structure (PARA + KMP Adaptation)

```
📁 docs/obsidian-vault/                    # Vault root (inside repo for version control)
├── 📁 00-Projects                         # Active, deadline-driven work
│   ├── 📁 _templates/                     # Project-level templates
│   │   ├── feature-spec.md
│   │   ├── bug-report.md
│   │   ├── spike-poc.md
│   │   ├── sprint-planning.md
│   │   └── release-checklist.md
│   ├── 📄 [FEAT] BLE Mesh Flooding Control.md
│   ├── 📄 [FEAT] Audio Pipeline Opus Encoding.md
│   ├── 📄 [SPRINT] 2025-Q1-Sprint-3.md
│   └── 📄 [RELEASE] v0.3.0 Release Notes.md
│
├── 📁 10-Areas                            # Long-term module ownership & standards
│   ├── 📁 shared                          # sharedLogic (commonMain)
│   │   ├── 📄 Architecture Overview.md
│   │   ├── 📄 Packet Protocol & Serialization.md
│   │   ├── 📄 Crypto Primitives (ChaCha20-Poly1305).md
│   │   ├── 📄 Expect/Actual Contracts.md
│   │   ├── 📄 Audio DSP Contracts.md
│   │   ├── 📄 Testing Strategy (JUnit/MockK).md
│   │   └── 📄 Dependency Catalog (libs.versions.toml).md
│   │
│   ├── 📁 androidApp                      # Android Compose App
│   │   ├── 📄 Build Config & Flavors.md
│   │   ├── 📄 Compose Navigation 3 (Polymorphic Backstack).md
│   │   ├── 📄 Hilt/Koin Modules.md
│   │   ├── 📄 BLE Permissions & Foreground Service.md
│   │   ├── 📄 AudioRecord / AudioTrack Pipeline.md
│   │   └── 📄 Edge-to-Edge & Insets Handling.md
│   │
│   ├── 📁 iosApp                          # iOS SwiftUI App (100% Native)
│   │   ├── 📄 Xcode Project Config.md
│   │   ├── 📄 SwiftUI Navigation & State.md
│   │   ├── 📄 IntercomBridge.kt (iosMain) Patterns.md
│   │   ├── 📄 CancellationHandle & Memory Safety.md
│   │   ├── 📄 AVAudioEngine Pipeline.md
│   │   ├── 📄 CoreBluetooth / BLE Mesh.md
│   │   └── 📄 Kotlin/Swift Interop: Flow→AsyncSequence, suspend→async.md
│   │
│   ├── 📁 server                          # Ktor WebSocket Signaling / SFU
│   │   ├── 📄 Ktor Routing & WebSocket Protocol.md
│   │   ├── 📄 Cross-Mesh Bridging Logic.md
│   │   ├── 📄 Deployment (Docker/K8s).md
│   │   └── 📄 Observability (Metrics/Logs).md
│   │
│   ├── 📁 build-logic                     # Gradle Convention Plugins
│   │   └── 📄 Convention Plugin Rules.md
│   │
│   ├── 📁 design-system                   # Cross-platform UI Contract
│   │   ├── 📄 Color/Typography Tokens (Figma Sync).md
│   │   ├── 📄 Compose Material3 Theme.md
│   │   └── 📄 SwiftUI Theme Implementation.md
│   │
│   ├── 📁 ci-cd                           # GitHub Actions / Bitrise / Fastlane
│   │   └── 📄 Pipeline YAML Explanations.md
│   │
│   └── 📁 architecture                    # Cross-cutting concerns
│       ├── 📄 ADR Index.md
│       ├── 📄 System Context Diagram (Canvas).canvas
│       ├── 📄 Data Flow: Voice → Mesh → Voice.md
│       └── 📄 Threat Model.md
│
├── 📁 20-Resources                        # Reference, Learning, Lookup
│   ├── 📁 adr                             # Architecture Decision Records (MADR format)
│   │   ├── 📄 _template.md
│   │   ├── 📄 ADR-001: Shared Logic vs Native UI (KMP + Native SwiftUI).md
│   │   ├── 📄 ADR-002: BLE Mesh Flooding Algorithm.md
│   │   ├── 📄 ADR-003: Audio Codec Selection (Opus).md
│   │   ├── 📄 ADR-004: Crypto: Pure Kotlin ChaCha20-Poly1305.md
│   │   ├── 📄 ADR-005: Ktor WebSocket for Cloud Relay.md
│   │   └── 📄 ADR-006: Navigation 3 Polymorphic Backstack.md
│   │
│   ├── 📁 platform-refs
│   │   ├── 📁 android
│   │   │   ├── 📄 Compose Lifecycle & State.md
│   │   │   ├── 📄 Material3 Migration Guide.md
│   │   │   ├── 📄 BLE Advertising/Scanning Best Practices.md
│   │   │   └── 📄 Foreground Service Types (Android 14+).md
│   │   └── 📁 ios
│   │       ├── 📄 SwiftUI Lifecycle & State.md
│   │       ├── 📄 Swift Concurrency (Async/Await) Patterns.md
│   │       ├── 📄 CoreBluetooth Background Modes.md
│   │       └── 📄 AVAudioEngine Real-time Audio.md
│   │
│   ├── 📁 kmp-internals
│   │   ├── 📄 Gradle Module Metadata Understanding.md
│   │   ├── 📄 Memory Model (Frozen State) Notes.md
│   │   ├── 📄 Publishing Artifacts (Maven Central/GitHub Packages).md
│   │   ├── 📄 Expect/Actual Pattern Catalog.md
│   │   └── 📄 Kotlin/Native Interop ObjC/Swift.md
│   │
│   ├── 📁 code-snippets
│   │   ├── 📁 shared
│   │   │   ├── 📄 PacketCipher ChaCha20-Poly1305.md
│   │   │   ├── 📄 PacketDeduplicator Bloom Filter.md
│   │   │   └── 📄 AudioFrame Ring Buffer.md
│   │   ├── 📁 android
│   │   │   ├── 📄 Compose Modal Bottom Sheet.md
│   │   │   ├── 📄 AudioRecord Low-Latency Config.md
│   │   │   └── 📄 BLE Advertise/Scan Coroutines.md
│   │   └── 📁 ios
│   │       ├── 📄 SwiftUI ViewModifier for Keyboard.md
│   │       ├── 📄 AVAudioEngine Input Tap.md
│   │       └── 📄 Kotlin Flow → AsyncSequence Bridge.md
│   │
│   ├── 📁 domain-modeling
│   │   ├── 📄 GLOSSARY.md
│   │   ├── 📄 Domain Entities (MeshNode, Packet, Session).md
│   │   └── 📄 Ubiquitous Language.md
│   │
│   ├── 📁 meeting-notes
│   │   └── 📄 2025-01-15 Platform Sync.md
│   │
│   └── 📁 external-refs
│       ├── 📄 RFC 8439 ChaCha20-Poly1305.md
│       ├── 📄 Opus Codec Spec.md
│       └── 📄 Bluetooth Mesh Profile Spec.md
│
└── 📁 30-Archives                         # Cold storage (never delete)
    ├── 📁 2024-Q4
    │   ├── 📄 [COMPLETED] [FEAT] Initial BLE Scan.md
    │   └── 📄 [COMPLETED] [FEAT] Basic Audio Capture.md
    ├── 📁 deprecated
    │   └── 📄 Old JNI Bridge Approach.md
    └── 📁 old-release-notes
        └── 📄 v0.1.0 Release Notes.md
```

---

## 2. Plugin Ecosystem (Categorized by Function)

### Core Architecture & Data Management

| Plugin | Purpose | Key Config for Intercom-Alpha |
|--------|---------|-------------------------------|
| **Dataview** | Query engine for metadata (YAML frontmatter, inline fields) | Dashboards for: Open ADRs, Active Features by Module, Sprint Tasks, Bug Triage |
| **Git (obsidian-git)** | Native Git integration (commit, push, pull, branch, diff) | Auto-commit on save; conventional commits for notes (`feat(docs): add ADR-007`) |
| **Templater** | Dynamic templates with JS (`tp.date.now()`, `tp.system.prompt()`, user scripts) | All templates in `00-Projects/_templates/`; custom `tp.user` modules in `scripts/` |
| **QuickAdd** | Capture & automation orchestrator (macros, choices, scripts) | "New ADR" → prompt title → create from template → link in ADR Index → open |
| **Buttons** | Toolbar buttons for one-click template invocation | Buttons: "New Feature Spec", "New Bug", "New ADR", "Daily Standup" |

### Visual Thinking & System Design

| Plugin | Purpose | Key Config |
|--------|---------|------------|
| **Excalidraw** | Hand-drawn diagrams, architecture sketches, sequence diagrams | Mermaid ↔ Excalidraw conversion; AWS/GCP/K8s icon libraries; `.excalidraw.md` files |
| **Canvas** | Spatial knowledge base (nodes = notes, edges = links) | System Context Maps, Sprint Planning Boards, Incident War Rooms |
| **Mermaid Tools** | Render Mermaid diagrams in notes | Architecture diagrams, sequence diagrams, state machines in ADRs |
| **PlantUML** | Alternative diagram rendering (if preferred) | Class diagrams for domain model |

### Task & Project Management

| Plugin | Purpose | Key Config |
|--------|---------|------------|
| **Tasks** | Queryable task engine (`- [ ]` checkboxes with due dates, tags, priority) | Global queries: `#bug`, `#feature`, `status: in-progress`; recurrence for "Rotate API keys" |
| **Kanban** | Trello-style boards backed by markdown | Sprint Board: Backlog → Ready → In Progress → Code Review → Done; ADR Pipeline |
| **Periodic Notes** | First-class Sprint Notes, Quarterly Reviews | Custom period: "Sprint" (2 weeks); template in `00-Projects/_templates/sprint-planning.md` |

### Code Intelligence & Integration

| Plugin | Purpose | Key Config |
|--------|---------|------------|
| **LSP (Language Server Protocol)** | Code navigation, hover, go-to-definition for local codebase | Requires `kotlin-language-server`, `sourcekit-lsp` (Swift), `typescript-language-server`; configure `lsp.servers` in settings |
| **GitHub Copilot** | AI code completion in Obsidian (via LSP) | Works with LSP; requires Copilot subscription |
| **Code Runner** | Execute code snippets in notes | Kotlin Script (`*.kts`), Python for data analysis |
| **Obsidian URI / Advanced URI** | Deep linking from code comments to vault notes | `obsidian://open?vault=Intercom-Alpha&file=20-Resources/adr/ADR-003` in KDoc |

### Knowledge Graph & MemPalace

| Plugin | Purpose | Key Config |
|--------|---------|------------|
| **Graphify** | Spatial, persistent graph view (MemPalace paradigm) | Fixed node positions; Canvas integration; "Focus Mode" for deep dive |
| **Graph Analysis** | Graph metrics (centrality, communities, clusters) | Identify knowledge hubs; find orphaned notes |
| **DataviewJS** | Custom JS queries rendering dynamic views | Live dashboards: "ADR Status Board", "Module Health", "Sprint Burndown" |

---

## 3. Content Organization Patterns

### 3.1 Requirements & Specs
- **Location:** `00-Projects/[FEAT] <name>.md`
- **Template:** `feature-spec.md` (see Templates section)
- **Linking:** Links to ADRs, Domain Model, relevant Area docs, Sprint note

### 3.2 Architecture Decision Records (ADRs)
- **Location:** `20-Resources/adr/ADR-<NNN>-<title>.md`
- **Format:** MADR (Markdown ADR) with frontmatter: `status`, `date`, `deciders`, `tags`
- **Index:** `10-Areas/architecture/ADR Index.md` (Dataview table auto-generated)
- **Linking:** Referenced from code via Obsidian URI in KDoc/Swift DocC

### 3.3 Sprints
- **Location:** `00-Projects/[SPRINT] <YYYY-QN-Sprint-N>.md`
- **Template:** `sprint-planning.md`
- **Content:** Sprint Goal, Capacity, Selected Items (linked to Feature notes), Carryover, Risks
- **Automation:** Templater script queries `Tasks` for `status: "Ready for Sprint"`

### 3.4 Daily Notes / Standups
- **Location:** Created via **Periodic Notes** plugin (Daily)
- **Template:** Yesterday/Today/Blockers format with Dataview queries for active Project tasks
- **Linking:** `[[Standup YYYY-MM-DD]]` linked from Sprint note

### 3.5 Meeting Notes
- **Location:** `20-Resources/meeting-notes/YYYY-MM-DD <topic>.md`
- **Template:** `meeting-note.md` (attendees, decisions, action items tagged `#action`)
- **Linking:** Action items → Tasks plugin → appear in global task queries

### 3.6 Technical Specs & API Docs
- **Location:** `10-Areas/<module>/` (e.g., `shared/Packet Protocol.md`)
- **Format:** Living docs with Mermaid diagrams for protocols, state machines
- **Linking:** Cross-referenced from ADRs and Feature specs

### 3.7 Decision Logs
- **Primary:** ADRs in `20-Resources/adr/`
- **Secondary:** Inline decisions in Daily Notes tagged `#decision` → Dataview index

### 3.8 Retrospectives
- **Location:** `00-Projects/[RETRO] Sprint N.md` or `30-Archives/<period>/`
- **Formats:** Start/Stop/Continue, 4 Ls, Sailboat
- **Template:** `retrospective.md` with action items as Tasks

### 3.9 Knowledge Base (Zettelkasten-style)
- **Location:** `20-Resources/` (platform-refs, kmp-internals, domain-modeling)
- **Principle:** Atomic notes, dense linking, MOCs (Maps of Content)
- **MOCs:** `20-Resources/kmp-internals/MOC.md`, `20-Resources/domain-modeling/MOC.md`

### 3.10 Code Snippets
- **Location:** `20-Resources/code-snippets/<module>/`
- **Format:** Markdown with fenced code blocks, tagged `#snippet #kotlin #ble`
- **Metadata:** Frontmatter with `language`, `tags`, `source`, `tested`

### 3.11 Diagrams
- **Excalidraw:** `.excalidraw.md` files in relevant Area/Project folders
- **Canvas:** `.canvas` files for system maps, data flows
- **Mermaid:** Embedded in ADRs, Specs, Architecture docs
- **PlantUML:** For class diagrams in `domain-modeling/`

---

## 4. Graphify / MemPalace Integration

### 4.1 Graphify Configuration
```json
// .obsidian/plugins/graphify/data.json (managed by plugin)
{
  "layout": "manual",
  "nodePositions": {
    "ADR-001": { "x": 100, "y": 200 },
    "sharedLogic": { "x": 300, "y": 150 },
    "androidApp": { "x": 500, "y": 100 },
    "iosApp": { "x": 500, "y": 300 }
  },
  "groups": [
    { "id": "kmp-core", "label": "KMP Core", "nodes": ["sharedLogic", "build-logic", "crypto"] },
    { "id": "clients", "label": "Client Apps", "nodes": ["androidApp", "iosApp"] },
    { "id": "decisions", "label": "ADRs", "nodes": ["ADR-001", "ADR-002", "ADR-003"] }
  ]
}
```

### 4.2 MemPalace Spatial Metaphor
- **Rooms = Modules/Areas** (`shared`, `androidApp`, `iosApp`, `server`)
- **Corridors = Dependencies** (expect/actual, IntercomBridge, Ktor client)
- **Landmarks = ADRs** (major decision points)
- **Artifacts = Code Snippets, Specs** (stored in rooms)
- **Canvas = Room Interior** (detailed whiteboard for each module)

### 4.3 Workflow
1. **Daily:** Open Graphify, "walk" to today's Project room
2. **Weekly:** Review ADR landmarks; update positions as understanding evolves
3. **Monthly:** Run `graphify analyze` → identify orphaned notes, over-connected hubs
4. **Sync:** `graphify update .` after code changes (AST-only, no API cost)

### 4.4 Graphify + Canvas Bridge
- Right-click node cluster → "Open in Canvas" → detailed architecture whiteboard
- Canvas changes → "Sync to Graphify" → updates spatial positions
- Use for: **System Context Diagram**, **Data Flow: Voice → Mesh → Voice**, **Threat Model**

---

## 5. Codebase Linking Strategy

### 5.1 Obsidian URI in Code Comments
```kotlin
// sharedLogic/src/commonMain/kotlin/com/intercom/crypto/PacketCipher.kt
/**
 * ChaCha20-Poly1305 implementation per RFC 8439.
 * See: obsidian://open?vault=Intercom-Alpha&file=20-Resources%2Fadr%2FADR-004-Crypto.md
 * See: obsidian://open?vault=Intercom-Alpha&file=20-Resources%2Fcode-snippets%2Fshared%2FPacketCipher.md
 */
expect class PacketCipher
```

```swift
// iosApp/IntercomBridge.swift
/// Kotlin/Swift interop bridge using CancellationHandle for memory safety.
/// See: obsidian://open?vault=Intercom-Alpha&file=10-Areas%2FiosApp%2FIntercomBridge.kt%20Patterns.md
/// See: obsidian://open?vault=Intercom-Alpha&file=20-Resources%2Fcode-snippets%2Fios%2FKotlin%20Flow%20%E2%86%92%20AsyncSequence%20Bridge.md
final class IntercomBridge { ... }
```

### 5.2 LSP Configuration (`.obsidian/plugins/lsp/settings.json`)
```json
{
  "servers": {
    "kotlin-language-server": {
      "command": "kotlin-language-server",
      "args": [],
      "rootPatterns": ["settings.gradle.kts", "build.gradle.kts"],
      "filetypes": ["kotlin", "kt"]
    },
    "sourcekit-lsp": {
      "command": "sourcekit-lsp",
      "args": [],
      "rootPatterns": ["Package.swift", "*.xcodeproj", "*.xcworkspace"],
      "filetypes": ["swift"]
    },
    "typescript-language-server": {
      "command": "typescript-language-server",
      "args": ["--stdio"],
      "rootPatterns": ["package.json", "tsconfig.json"],
      "filetypes": ["typescript", "javascript"]
    }
  },
  "enableHover": true,
  "enableDefinition": true,
  "enableReferences": true
}
```

### 5.3 Graphify + Codebase Sync
- **graphify-out/wiki/index.md** → Broad navigation (generated from code)
- **graphify-out/GRAPH_REPORT.md** → Architecture review (read quarterly)
- **Graphify Query:** `graphify query "BLE mesh flooding" --budget 500` before code search

---

## 6. Templates

### 6.1 ADR Template (`00-Projects/_templates/adr.md`)
```markdown
---
title: "<% tp.file.title %>"
id: "ADR-<% tp.date.now('YYYYMMDDHHmm') %>"
status: "Proposed"
date: <% tp.date.now('YYYY-MM-DD') %>
deciders: []
tags: [adr, architecture]
---

# ADR <% tp.file.title %>: <% tp.file.title %>

## Context
What is the issue that we're seeing that is motivating this decision?

## Decision
What is the change that we're proposing and/or doing?

## Consequences
### Positive
- 

### Negative
- 

### Neutral
- 

## Alternatives Considered
1. 
2. 

## Platform Impacts
### shared (commonMain)
- 

### androidApp
- 

### iosApp
- 

### server
- 

## Links
- Related ADRs: 
- Related Issues: 
- Implementation PR: 
```

### 6.2 Feature Spec Template (`00-Projects/_templates/feature-spec.md`)
```markdown
---
title: "[FEAT] <% tp.file.title %>"
type: "feature"
status: "draft"
priority: "P1"
sprint: ""
modules: [shared, androidApp, iosApp, server]
tags: [feature, <% tp.file.title.toLowerCase().replace(/ /g, '-') %>]
---

# Feature Spec: <% tp.file.title %>

## Problem Statement
What user problem does this solve?

## Goals / Non-Goals
### Goals
- 

### Non-Goals
- 

## Proposed Solution

### Shared Logic (commonMain)
- Domain models:
- Expect/Actual contracts:
- Algorithms/Protocols:

### Android (Compose)
- UI Components:
- Navigation:
- Permissions/Services:

### iOS (SwiftUI)
- Views/ViewModels:
- Navigation:
- Background Modes:

### Server (Ktor)
- Endpoints:
- WebSocket Events:
- Data Models:

## Alternatives Considered
1. 
2. 

## Dependencies
- Blocked by:
- Blocks:

## Testing Strategy
### Unit Tests
- 

### Integration Tests
- 

### Manual Verification
- 

## Rollout Plan
1. 
2. 

## Open Questions
- 

## Links
- ADRs: 
- Sprint: 
- Design: 
```

### 6.3 Bug Report Template (`00-Projects/_templates/bug-report.md`)
```markdown
---
title: "[BUG] <% tp.file.title %>"
type: "bug"
status: "triage"
severity: "P2"
environment: ""
modules: []
tags: [bug, <% tp.file.title.toLowerCase().replace(/ /g, '-') %>]
---

# Bug Report: <% tp.file.title %>

## Description
Clear description of the bug.

## Steps to Reproduce
1. 
2. 
3. 

## Expected Behavior

## Actual Behavior

## Environment
- OS/Device: 
- App Version: 
- Build Type: 

## Logs / Screenshots
\`\`\`
paste logs here
\`\`\`

## Root Cause Hypothesis

## Fix Approach

## Testing Fix
- 

## Links
- Related Issues: 
- ADR: 
- Commit: 
```

### 6.4 Sprint Planning Template (`00-Projects/_templates/sprint-planning.md`)
```markdown
---
title: "[SPRINT] <% tp.date.now('YYYY-[W]WW') %>"
type: "sprint"
status: "planning"
startDate: <% tp.date.now('YYYY-MM-DD') %>
endDate: <% tp.date.now('YYYY-MM-DD', 14) %>
tags: [sprint]
---

# Sprint <% tp.date.now('YYYY-[W]WW') %>

## Sprint Goal
One-sentence goal.

## Capacity
- Team members: 
- Total story points: 
- Focus factor: 

## Selected Backlog Items
| Item | Type | Points | Owner | Status | Notes |
|------|------|--------|-------|--------|-------|
| [[FEAT X]] | Feature | 5 |  | Ready |  |
| [[BUG Y]] | Bug | 2 |  | Ready |  |

## Carryover from Previous Sprint
- 

## Risks / Dependencies
- 

## Definition of Done
- [ ] All tests pass (`./gradlew test`)
- [ ] Android compile (`:app:androidApp:assembleDebug`)
- [ ] iOS compile (`:app:sharedLogic:compileKotlinIosSimulatorArm64`)
- [ ] OpenCodeReview clean (`ocr delegate preview`)
- [ ] Graphify updated (`graphify update .`)
- [ ] Documentation updated

## Retrospective Action Items (from last sprint)
- [ ] 
```

### 6.5 Daily Standup Template (Periodic Notes Daily)
```markdown
---
tags: [standup]
---

# Standup <% tp.date.now('dddd, MMMM Do, YYYY') %>

## ✅ Yesterday
```dataview
TASK
FROM "00-Projects"
WHERE contains(tags, "done") AND completion = date(today)
```

## 🎯 Today
```dataview
TASK
FROM "00-Projects"
WHERE contains(tags, "in-progress") OR (due = date(today) AND !completed)
```

## 🚧 Blockers
- 

## 🔗 Links
- Sprint: [[SPRINT <% tp.date.now('YYYY-[W]WW') %>]]
- Meeting Notes: [[Meeting <% tp.date.now('YYYY-MM-DD') %>]]
```

### 6.6 Retrospective Template (`00-Projects/_templates/retrospective.md`)
```markdown
---
title: "[RETRO] Sprint <% tp.date.now('YYYY-[W]WW') %>"
type: "retrospective"
sprint: "<% tp.date.now('YYYY-[W]WW') %>"
participants: []
tags: [retrospective]
---

# Retrospective: Sprint <% tp.date.now('YYYY-[W]WW') %>

## Format: Start / Stop / Continue

### 🟢 Start
- [ ] 

### 🔴 Stop
- [ ] 

### 🟡 Continue
- [ ] 

## Action Items (tagged for Dataview)
- [ ] #action #owner:@name Implement X
- [ ] #action #owner:@name Fix Y

## Metrics
- Velocity: 
- Carryover: 
- Bugs escaped: 

## Raw Notes
- 
```

### 6.7 Code Review Template (`00-Projects/_templates/code-review.md`)
```markdown
---
title: "[CR] PR #<% tp.system.prompt('PR Number') %>"
type: "code-review"
pr: "<% tp.system.prompt('PR Number') %>"
author: ""
reviewer: ""
status: "in-progress"
tags: [code-review]
---

# Code Review: PR #<% tp.system.prompt('PR Number') %>

## Checklist
### Security
- [ ] No hardcoded secrets
- [ ] Proper input validation
- [ ] Crypto usage correct (ADR-004)

### Performance
- [ ] No main-thread blocking
- [ ] Memory allocations minimized (Poly1305 limbs)
- [ ] BLE packet deduplication checked

### Architecture
- [ ] Follows ADRs
- [ ] Expect/Actual contracts respected
- [ ] Navigation 3 polymorphic backstack correct

### Testing
- [ ] Unit tests added/updated
- [ ] Integration tests pass
- [ ] Manual verification steps documented

### Documentation
- [ ] ADR updated if decision changed
- [ ] Code comments with Obsidian URIs
- [ ] README/CHANGELOG updated

## Comments
### File: `sharedLogic/.../PacketCipher.kt`
> **Line 42:** Consider using `UShort` for limb operations

### File: `androidApp/.../BleScanner.kt`
> **Line 15:** Missing foreground service type for Android 14

## Approval
- [ ] Approve
- [ ] Request Changes
- [ ] Comment Only
```

### 6.8 Release Notes Template (`00-Projects/_templates/release-notes.md`)
```markdown
---
title: "[RELEASE] v<% tp.system.prompt('Version') %>"
type: "release"
version: "<% tp.system.prompt('Version') %>"
date: <% tp.date.now('YYYY-MM-DD') %>
tags: [release]
---

# Release Notes: v<% tp.system.prompt('Version') %>

## Highlights
- 

## New Features
- [[FEAT X]]: Description
- [[FEAT Y]]: Description

## Bug Fixes
- [[BUG A]]: Description
- [[BUG B]]: Description

## Breaking Changes
- 

## Migration Guide
- 

## Contributors
- 

## Artifacts
- Android: `app-androidApp-vX.Y.Z.apk`
- iOS: `IntercomAlpha-vX.Y.Z.ipa`
- Server: `ktor-server-vX.Y.Z.jar`

## Links
- Git Tag: `vX.Y.Z`
- Changelog: 
- Upgrade Guide: 
```

### 6.9 Meeting Note Template (`00-Projects/_templates/meeting-note.md`)
```markdown
---
title: "Meeting: <% tp.system.prompt('Topic') %>"
date: <% tp.date.now('YYYY-MM-DD') %>
time: <% tp.date.now('HH:mm') %>
attendees: []
tags: [meeting]
---

# Meeting: <% tp.system.prompt('Topic') %>

## Agenda
1. 
2. 

## Decisions (tagged for Dataview)
- #decision: 
- #decision: 

## Action Items (tagged for Tasks)
- [ ] #action #owner:@name Task description
- [ ] #action #owner:@name Task description

## Notes
- 

## Follow-up
- 
```

### 6.10 Spike/POC Template (`00-Projects/_templates/spike-poc.md`)
```markdown
---
title: "[SPIKE] <% tp.file.title %>"
type: "spike"
status: "in-progress"
timebox: "2d"
modules: []
tags: [spike, <% tp.file.title.toLowerCase().replace(/ /g, '-') %>]
---

# Spike: <% tp.file.title %>

## Question
What are we trying to learn?

## Hypothesis
What do we expect to find?

## Approach
- 

## Findings
### Option A
- Pros:
- Cons:
- Effort:

### Option B
- Pros:
- Cons:
- Effort:

## Recommendation
- 

## Decision
- Proceed with Option A/B
- Convert to Feature: [[FEAT ...]]
- Abandon

## Links
- ADR: 
- Code: 
```

---

## 7. Automation Scripts (Templater User Modules)

### 7.1 `scripts/adr-helpers.js`
```javascript
// Templater user module: tp.user.adr

module.exports = {
  nextId: () => `ADR-${new Date().toISOString().slice(0,10).replace(/-/g,'')}${Math.random().toString(36).slice(2,6).toUpperCase()}`,
  
  linkInIndex: async (tp, adrFile) => {
    const indexPath = "10-Areas/architecture/ADR Index.md";
    const content = await tp.file.include(`[[${adrFile}]]`);
    // Append to index table via Dataview or direct edit
  },
  
  generateGraphifyNode: (adrId) => ({
    id: adrId,
    label: adrId,
    group: "decisions",
    x: Math.random() * 800,
    y: Math.random() * 600
  })
};
```

### 7.2 `scripts/sprint-helpers.js`
```javascript
module.exports = {
  currentSprint: () => {
    const now = new Date();
    const start = new Date(now.getFullYear(), 0, 1);
    const days = Math.floor((now - start) / (1000 * 60 * 60 * 24));
    const week = Math.ceil((days + start.getDay()) / 7);
    return `${now.getFullYear()}-W${String(week).padStart(2,'0')}`;
  },
  
  sprintDateRange: (sprintId) => {
    // Parse YYYY-WWW → start/end dates
  }
};
```

### 7.3 `scripts/graphify-sync.js`
```javascript
module.exports = {
  updateFromCodebase: async (tp) => {
    // Run `graphify update .` via child_process
    // Parse graphify-out/wiki/index.md for new nodes
  },
  
  createNodeFromClass: (fqn, module) => {
    // Generate Graphify node for Kotlin/Swift class
  }
};
```

---

## 8. Dataview Dashboards

### 8.1 ADR Status Board (in `10-Areas/architecture/ADR Index.md`)
```dataview
TABLE WITHOUT ID
  link(file.link, title) as "ADR",
  status,
  date,
  deciders,
  join(tags, ", ") as "Tags"
FROM "20-Resources/adr"
WHERE file.name != "_template"
SORT status DESC, date DESC
```

### 8.2 Active Features by Module
```dataview
TABLE WITHOUT ID
  link(file.link, title) as "Feature",
  status,
  priority,
  modules,
  sprint
FROM "00-Projects"
WHERE type = "feature" AND status != "done"
SORT priority, sprint
```

### 8.3 Open Bugs by Severity
```dataview
TABLE WITHOUT ID
  link(file.link, title) as "Bug",
  severity,
  status,
  modules,
  environment
FROM "00-Projects"
WHERE type = "bug" AND status != "done"
SORT severity DESC
```

### 8.4 Sprint Task Board
```dataview
TASK
FROM "00-Projects"
WHERE contains(tags, "sprint") AND sprint = "2025-W03"
GROUP BY status
```

### 8.5 Code Snippet Index
```dataview
TABLE WITHOUT ID
  link(file.link, title) as "Snippet",
  language,
  join(tags, ", ") as "Tags"
FROM "20-Resources/code-snippets"
WHERE language
SORT language, file.name
```

---

## 9. Kanban Boards

### 9.1 Sprint Board (`00-Projects/Sprint Board.kanban`)
```markdown
# Sprint Board

## Backlog
- [[FEAT BLE Mesh Flooding Control]]
- [[FEAT Audio Pipeline Opus Encoding]]

## Ready
- [[FEAT User Authentication Flow]]
- [[BUG Audio Glitch on Handover]]

## In Progress
- [[FEAT Offline Message Queue]]

## Code Review
- [[FEAT BLE Scan Optimization]]

## Done
- [[FEAT Initial BLE Scan]]
```

### 9.2 ADR Pipeline (`20-Resources/adr/ADR Pipeline.kanban`)
```markdown
# ADR Pipeline

## Draft
- [[ADR-007: Background Sync Strategy]]

## Review
- [[ADR-006: Navigation 3 Polymorphic Backstack]]

## Accepted
- [[ADR-001: Shared Logic vs Native UI]]
- [[ADR-002: BLE Mesh Flooding Algorithm]]
- [[ADR-003: Audio Codec Selection (Opus)]]
- [[ADR-004: Crypto: Pure Kotlin ChaCha20-Poly1305]]
- [[ADR-005: Ktor WebSocket for Cloud Relay]]

## Implemented
- (Linked to Feature specs in Projects)

## Archived
- [[ADR-000: Deprecated JNI Approach]]
```

---

## 10. Integration with Intercom-Alpha Workflow

### 10.1 Ralph Story Cycle Integration
| Phase | Vault Action |
|-------|--------------|
| **Select & Branch** | Create `00-Projects/[FEAT] <Story ID>.md` from template; link to Sprint |
| **Orient** | Read ADR Index, relevant Area docs, Domain Model MOC |
| **Implement** | Update feature spec with decisions; add code snippets; link ADRs in KDoc |
| **Test & Build** | Update sprint note with test results; mark tasks done |
| **Review Gate** | Create `00-Projects/[CR] PR #N.md` from template; run OpenCodeReview |
| **Remediate** | Update feature spec with fixes; add retrospective items |
| **Commit & Merge** | Move feature to Done; archive sprint note if complete; `graphify update .` |
| **Track** | Update `tasks/ralph/progress.txt`; append patterns to `docs/MEMORY.md` |

### 10.2 GSD Phase Gates
- **Phase Plan:** `00-Projects/[PHASE] <name>.md` with exit criteria
- **Verification:** Dataview query for "All Phase Stories Done"
- **Retrospective:** `[RETRO] Phase N.md` in Archives

### 10.3 MemPalace Capture
After each story:
1. `graphify query "<story topic>" --budget 200` → verify knowledge graph updated
2. Add new nodes for: classes, protocols, decisions
3. Position spatially near related module room
4. Link to Canvas whiteboard for that module

---

## 11. Setup Checklist

- [ ] Create vault at `docs/obsidian-vault/`
- [ ] Install Core Plugins: Canvas, Daily Notes, Outliner, Page Preview, Templates, Workspaces
- [ ] Install Community Plugins: Dataview, Git, Templater, QuickAdd, Buttons, Tasks, Kanban, Periodic Notes, Excalidraw, Mermaid Tools, LSP, Graphify, Graph Analysis, Code Runner, Advanced URI
- [ ] Configure LSP servers (kotlin-language-server, sourcekit-lsp, typescript-language-server)
- [ ] Configure Git plugin (remote: origin, auto-commit: 5min, branch: main)
- [ ] Create folder structure per Section 1
- [ ] Add templates to `00-Projects/_templates/`
- [ ] Create Dataview dashboards in Area index files
- [ ] Create Kanban boards for Sprint and ADR Pipeline
- [ ] Configure Graphify: manual layout, groups for modules, Canvas integration
- [ ] Add Obsidian URI comments to key source files (PacketCipher, IntercomBridge, BleMeshManager)
- [ ] Run `graphify update .` to initialize knowledge graph
- [ ] Document vault structure in `docs/MEMORY.md` for team onboarding

---

## 12. Maintenance Cadence

| Frequency | Action |
|-----------|--------|
| **Daily** | Update Daily Standup; move tasks on Kanban; `graphify update .` if code changed |
| **Sprint Start** | Create Sprint note; populate from backlog; Sprint Planning meeting |
| **Sprint End** | Retrospective; archive completed features; update Release Notes |
| **Weekly** | Graphify analysis (`graphify query "orphaned" --budget 100`); prune dead links |
| **Monthly** | Review ADR status; update Domain Model MOC; sync Graphify wiki |
| **Release** | Finalize Release Notes; tag Graphify snapshot; archive Sprint notes |

---

*This document lives at `docs/OBSIDIAN_VAULT_STRUCTURE.md` and is the single source of truth for vault conventions. Update it when processes evolve.*