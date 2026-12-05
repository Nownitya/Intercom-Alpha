# Obsidian Vault Implementation Plan for Intercom-Alpha

> **Status:** Ready for Execution  
> **Target:** Transform current vault to optimal PARA+Zettelkasten structure with full plugin ecosystem  
> **Timeline:** 1-2 days of focused setup  

---

## Current State Analysis

### ✅ What's Already Good
| Asset | Location | Status |
|-------|----------|--------|
| **Core Plugins** | 21 enabled (Canvas, Daily Notes, Outliner, Page Preview, Templates, Workspaces) | ✅ |
| **Community Plugins** | 23 installed (Git, Kanban, Dataview, Templater, Tasks, Excalidraw, Periodic Notes, QuickAdd, etc.) | ✅ |
| **Graphify** | `06_AI-Sync/Graphify/` with spatial graph (1866-line graph.json) | ✅ Advanced |
| **ADRs** | 17 ADRs in `02_Architecture/ADRs/` | ✅ Complete |
| **Templates** | 7 templates in `07_Meta/Templates/` | ✅ Basic |
| **Knowledge Base** | `05_Knowledge-Base/` with domain folders | ✅ Started |
| **Platform Guides** | `04_Platform-Guides/` (Android, iOS, Server, KMP) | ✅ Good |

### ❌ Critical Gaps to Fix
| Gap | Impact | Priority |
|-----|--------|----------|
| **No PARA Structure** | Flat folders mix active/archived/reference | 🔴 Critical |
| **Missing Key Plugins** | No LSP, GitHub Copilot, Graph Analysis, Buttons, Advanced URI, Mermaid Tools, PlantUML, Code Runner | 🔴 Critical |
| **Templates Not Dynamic** | Static markdown vs Templater with user scripts | 🔴 Critical |
| **No Dataview Dashboards** | No live queries for ADRs, Features, Bugs, Sprints | 🔴 Critical |
| **No Kanban Boards** | Kanban plugin installed but no boards created | 🔴 Critical |
| **No Codebase Linking** | No Obsidian URIs in source code KDoc/Swift DocC | 🔴 Critical |
| **Graphify Underutilized** | Has spatial data but no module rooms, Canvas bridge, MemPalace metaphor | 🟡 High |
| **Inbox Not Processed** | `00_Inbox/` exists but no capture workflow | 🟡 High |
| **Legacy Planning Docs** | `Planning/`, `01_Management/TASKS.md` outdated (10 sprints behind) | 🟡 High |
| **No Automation Scripts** | No Templater user modules for ADR/Sprint/Graphify helpers | 🟡 High |

### 🟡 Missing Plugins to Install
```json
[
  "obsidian-lsp",           // Code intelligence (Kotlin, Swift, TypeScript)
  "obsidian-github-copilot", // AI completion via LSP
  "graph-analysis",         // Graph metrics (centrality, communities)
  "mermaid-tools",          // Better Mermaid rendering
  "plantuml",               // Class diagrams
  "code-runner",            // Execute Kotlin/Python snippets
  "advanced-uri",           // Deep linking from code
  "buttons",                // Toolbar template buttons
  "dataviewjs",             // Custom dashboard rendering (built into Dataview)
  "note-refactor",          // Already have - for extracting decisions
  "outliner"                // Already have - for hierarchical notes
]
```

---

## Phase 1: Foundation Setup (2-3 hours)

### 1.1 Create PARA Folder Structure
```bash
# In vault root: D:/ObsidianVault/Vault1/ObsidianVault/01_Projects/Mobile-Android/Intercom-Alpha/
mkdir -p "00-Projects/_templates"
mkdir -p "10-Areas/shared"
mkdir -p "10-Areas/androidApp"
mkdir -p "10-Areas/iosApp"
mkdir -p "10-Areas/server"
mkdir -p "10-Areas/build-logic"
mkdir -p "10-Areas/design-system"
mkdir -p "10-Areas/ci-cd"
mkdir -p "10-Areas/architecture"
mkdir -p "20-Resources/adr"
mkdir -p "20-Resources/platform-refs/android"
mkdir -p "20-Resources/platform-refs/ios"
mkdir -p "20-Resources/kmp-internals"
mkdir -p "20-Resources/code-snippets/shared"
mkdir -p "20-Resources/code-snippets/android"
mkdir -p "20-Resources/code-snippets/ios"
mkdir -p "20-Resources/domain-modeling"
mkdir -p "20-Resources/meeting-notes"
mkdir -p "20-Resources/external-refs"
mkdir -p "30-Archives/2024-Q4"
mkdir -p "30-Archives/deprecated"
mkdir -p "30-Archives/old-release-notes"
mkdir -p "scripts"  # For Templater user modules
```

### 1.2 Migrate Existing Content
| From | To | Action |
|------|-----|--------|
| `02_Architecture/ADRs/*.md` | `20-Resources/adr/` | Move + add MADR frontmatter |
| `07_Meta/Templates/*.md` | `00-Projects/_templates/` | Convert to Templater syntax |
| `05_Knowledge-Base/*/` | `20-Resources/domain-modeling/` | Consolidate |
| `04_Platform-Guides/android/*` | `20-Resources/platform-refs/android/` | Move |
| `04_Platform-Guides/ios/*` | `20-Resources/platform-refs/ios/` | Move |
| `04_Platform-Guides/server/*` | `10-Areas/server/` | Move |
| `04_Platform-Guides/Shared-KMP/*` | `10-Areas/shared/` | Move |
| `01_Management/Reports/*` | `30-Archives/` | Archive old |
| `Planning/*` | `30-Archives/` | Archive old (keep Roadmap) |
| `01_Management/TASKS.md` | `30-Archives/` | Archive (Roadmap is current) |
| `06_AI-Sync/Graphify/*.md` (non-graph) | `20-Resources/kmp-internals/` | Move AST nodes |

### 1.3 Install Missing Plugins
```bash
# Via Obsidian Community Plugin browser or BRAT
# Search and install:
# 1. LSP (obsidian-lsp) - REQUIRES: kotlin-language-server, sourcekit-lsp, typescript-language-server
# 2. GitHub Copilot (obsidian-github-copilot)
# 3. Graph Analysis (graph-analysis)
# 4. Mermaid Tools (mermaid-tools)
# 5. PlantUML (plantuml)
# 6. Code Runner (code-runner)
# 7. Advanced URI (advanced-uri)
# 8. Buttons (buttons)
```

### 1.4 Configure LSP Servers
Create `.obsidian/plugins/lsp/settings.json`:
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

**Prerequisites:**
```bash
# Install language servers
npm install -g kotlin-language-server
# sourcekit-lsp comes with Xcode
npm install -g typescript-language-server typescript
```

---

## Phase 2: Templates & Automation (2-3 hours)

### 2.1 Create 10 Dynamic Templates in `00-Projects/_templates/`
Use the templates from `docs/OBSIDIAN_VAULT_STRUCTURE.md` Section 6:
- `adr.md` (MADR format with platform impacts)
- `feature-spec.md` (with module breakdown)
- `bug-report.md` (with severity, environment, root cause)
- `sprint-planning.md` (with capacity, DoD checklist)
- `daily-standup.md` (Periodic Notes + Dataview queries)
- `retrospective.md` (Start/Stop/Continue + action items)
- `code-review.md` (security, perf, arch, testing, docs checklists)
- `release-notes.md` (highlights, breaking changes, artifacts)
- `meeting-note.md` (decisions + action items as Tasks)
- `spike-poc.md` (hypothesis, findings, recommendation)

### 2.2 Create Templater User Modules in `scripts/`
- `adr-helpers.js` — next ADR ID, link in index, Graphify node
- `sprint-helpers.js` — current sprint ID, date ranges
- `graphify-sync.js` — run `graphify update .`, create nodes from classes

### 2.3 Configure QuickAdd Macros
| Macro | Steps |
|-------|-------|
| **New ADR** | Prompt title → create from `adr.md` → `tp.user.adr.linkInIndex()` → open |
| **New Feature** | Prompt title → create from `feature-spec.md` → link to current Sprint → open |
| **New Bug** | Prompt title → create from `bug-report.md` → add to Triage Kanban → open |
| **Daily Standup** | Open/create today's periodic note → pre-fill from template |
| **Sprint Planning** | Create sprint note → query Tasks for `status: Ready` → populate table |

### 2.4 Add Toolbar Buttons
Configure **Buttons** plugin with:
- `New ADR` → runs QuickAdd "New ADR"
- `New Feature` → runs QuickAdd "New Feature"
- `New Bug` → runs QuickAdd "New Bug"
- `Daily Standup` → opens today's daily note
- `Graphify Sync` → runs `tp.user.graphifySync.updateFromCodebase()`

---

## Phase 3: Dataview Dashboards & Kanban (1-2 hours)

### 3.1 Create Dashboard Files
| File | Location | Query |
|------|----------|-------|
| `ADR Index.md` | `10-Areas/architecture/` | ADR Status Board (Section 8.1) |
| `Active Features.md` | `10-Areas/architecture/` | Features by Module (Section 8.2) |
| `Bug Triage.md` | `10-Areas/architecture/` | Open Bugs by Severity (Section 8.3) |
| `Sprint Dashboard.md` | `00-Projects/` | Sprint Task Board (Section 8.4) |
| `Code Snippet Index.md` | `20-Resources/code-snippets/` | Snippet Index (Section 8.5) |

### 3.2 Create Kanban Boards
| Board | Location | Columns |
|-------|----------|---------|
| `Sprint Board.kanban` | `00-Projects/` | Backlog → Ready → In Progress → Code Review → Done |
| `ADR Pipeline.kanban` | `20-Resources/adr/` | Draft → Review → Accepted → Implemented → Archived |
| `Feature Pipeline.kanban` | `00-Projects/` | Idea → Spec → Ready → In Progress → Review → Done |

---

## Phase 4: Graphify & MemPalace Deep Integration (2-3 hours)

### 4.1 Configure Graphify Spatial Layout
```json
// Managed via Graphify UI - manual layout with groups:
// Groups:
// - "kmp-core" (shared, build-logic, crypto, audio-dsp, mesh-net, geofence)
// - "clients" (androidApp, iosApp, desktopApp, webApp)
// - "infrastructure" (server, ci-cd)
// - "decisions" (all ADRs)
// - "design-system" (tokens, components)
```

### 4.2 MemPalace Room Setup
| Room (Module) | Key Nodes | Canvas Whiteboard |
|---------------|-----------|-------------------|
| **sharedLogic** | PacketCipher, PacketDeduplicator, AudioCodec, MeshTransport, MeshKeyRatchet | `sharedLogic.canvas` |
| **androidApp** | AndroidPlatformBridge, IntercomForegroundService, BleMeshManager, AudioEngine | `androidApp.canvas` |
| **iosApp** | IntercomBridge, AVAudioEngine, CoreBluetooth, SwiftUI Views | `iosApp.canvas` |
| **server** | SignalingServerManager, PeerSession, WebSocket Routes | `server.canvas` |
| **design-system** | IntercomTokens, TacticalTheme, SwiftUI Theme | `design-system.canvas` |

### 4.3 Canvas ↔ Graphify Bridge Workflow
1. **Graphify → Canvas**: Right-click node cluster → "Open in Canvas" → detailed whiteboard
2. **Canvas → Graphify**: Arrange nodes spatially → "Sync to Graphify" → updates positions
3. **System Maps**: Create `10-Areas/architecture/System Context Diagram.canvas`
3. **Data Flow**: Create `10-Areas/architecture/Data Flow Voice→Mesh→Voice.canvas`
4. **Threat Model**: Create `10-Areas/architecture/Threat Model.canvas`

### 4.4 Graphify + Codebase Sync Protocol
```bash
# After each story completion:
cd /path/to/Intercom-Alpha
graphify update .                    # AST-only sync (fast, no API cost)
graphify query "<story topic>" --budget 200  # Verify knowledge graph updated

# Monthly:
graphify analyze                     # Find orphans, over-connected hubs
# Review Graphify wiki for new nodes
```

---

## Phase 5: Codebase Linking (1-2 hours)

### 5.1 Add Obsidian URIs to Key Source Files
**Kotlin (KDoc):**
```kotlin
// sharedLogic/src/commonMain/kotlin/.../PacketCipher.kt
/**
 * ChaCha20-Poly1305 implementation per RFC 8439.
 * See: obsidian://open?vault=Intercom-Alpha&file=20-Resources%2Fadr%2FADR-004-Crypto.md
 * See: obsidian://open?vault=Intercom-Alpha&file=20-Resources%2Fcode-snippets%2Fshared%2FPacketCipher.md
 */
```

**Swift (DocC):**
```swift
// iosApp/IntercomBridge.swift
/// Kotlin/Swift interop bridge using CancellationHandle for memory safety.
/// See: obsidian://open?vault=Intercom-Alpha&file=10-Areas%2FiosApp%2FIntercomBridge.kt%20Patterns.md
/// See: obsidian://open?vault=Intercom-Alpha&file=20-Resources%2Fcode-snippets%2Fios%2FKotlin%20Flow%20AsyncSequence%20Bridge.md
```

**Key Files to Tag:**
| Source File | Vault Target |
|-------------|--------------|
| `PacketCipher.kt` | ADR-004, code-snippet |
| `PacketDeduplicator.kt` | ADR-002, code-snippet |
| `IntercomBridge.kt` (iosMain) | iosApp Area, code-snippet |
| `AndroidPlatformBridge.kt` | androidApp Area, code-snippet |
| `MeshTransport.kt` | ADR-002, shared Area |
| `AudioCodec.kt` | ADR-003, ADR-010, code-snippet |
| `AdaptiveBitrateEngine.kt` | ADR-015, code-snippet |
| `MeshPacketFecEngine.kt` | ADR-016, code-snippet |
| `BleMtuAggregator.kt` | ADR-018, code-snippet |
| `SignalingProtocol.kt` | ADR-005, core Area |
| `MeshKeyRatchet.kt` | ADR-008, crypto snippet |

### 5.2 Configure Advanced URI
- Enable `advanced-uri` plugin
- Test: `obsidian://open?vault=Intercom-Alpha&file=20-Resources/adr/ADR-004-Crypto.md`

---

## Phase 6: Migration & Cleanup (1-2 hours)

### 6.1 Archive Legacy Content
```bash
# Move outdated planning docs to archive
mv Planning/* 30-Archives/2024-Q4/
mv "01_Management/TASKS.md" 30-Archives/
mv "01_Management/Reports/*" 30-Archives/
# Keep: 01_Management/Roadmap.md, 01_Management/Kanban.md, 01_Management/Sprints.base
```

### 6.2 Create Area Index Files
| File | Content |
|------|---------|
| `10-Areas/shared/Architecture Overview.md` | Module purpose, key classes, expect/actual contracts |
| `10-Areas/androidApp/Build Config & Flavors.md` | From existing docs |
| `10-Areas/iosApp/Xcode Project Config.md` | From existing docs |
| `10-Areas/architecture/ADR Index.md` | Dataview dashboard |
| `10-Areas/architecture/System Context Diagram.canvas` | New Canvas |

### 6.3 Create Domain MOCs
| File | Content |
|------|---------|
| `20-Resources/domain-modeling/MOC.md` | Links to MeshNode, Packet, Session, Group, Channel |
| `20-Resources/kmp-internals/MOC.md` | Links to Gradle Metadata, Memory Model, Expect/Actual, Publishing |

### 6.4 Seed Code Snippets
Copy key implementations to `20-Resources/code-snippets/`:
- `shared/PacketCipher ChaCha20-Poly1305.md`
- `shared/PacketDeduplicator Bloom Filter.md`
- `shared/AudioFrame Ring Buffer.md`
- `android/Compose Modal Bottom Sheet.md`
- `android/AudioRecord Low-Latency Config.md`
- `android/BLE Advertise-Scan Coroutines.md`
- `ios/SwiftUI ViewModifier for Keyboard.md`
- `ios/AVAudioEngine Input Tap.md`
- `ios/Kotlin Flow → AsyncSequence Bridge.md`

---

## Phase 7: Workflow Integration & Team Onboarding (30 min)

### 7.1 Document Workflow in `docs/MEMORY.md`
Add vault conventions section referencing `docs/OBSIDIAN_VAULT_STRUCTURE.md`

### 7.2 Create Maintenance Cadence Calendar
| Frequency | Action | Automation |
|-----------|--------|------------|
| **Daily** | Update standup, move Kanban tasks, `graphify update .` | Git auto-commit |
| **Sprint Start** | Create sprint note, populate from backlog | QuickAdd macro |
| **Sprint End** | Retrospective, archive features, update release notes | Template + Tasks query |
| **Weekly** | Graphify analysis, prune dead links | `graphify query "orphaned"` |
| **Monthly** | Review ADR status, update Domain MOC, sync Graphify wiki | Manual |
| **Release** | Finalize release notes, tag Graphify snapshot | Template + git tag |

### 7.3 Team Onboarding Checklist
- [ ] Clone repo, open vault in Obsidian
- [ ] Install missing plugins (LSP, Copilot, Graph Analysis, etc.)
- [ ] Install language servers (kotlin-language-server, sourcekit-lsp)
- [ ] Configure LSP settings
- [ ] Test Graphify sync: `graphify update .`
- [ ] Test code navigation: Ctrl+Click on Obsidian URI in KDoc
- [ ] Review ADR Index, Sprint Board, Feature Pipeline

---

## Execution Order & Dependencies

```
Phase 1 (Foundation) → Phase 2 (Templates) → Phase 3 (Dashboards/Kanban)
                                      ↓
Phase 4 (Graphify/MemPalace) ← Phase 5 (Codebase Linking)
                                      ↓
Phase 6 (Migration/Cleanup) → Phase 7 (Workflow/Onboarding)
```

**Critical Path:** 1 → 2 → 3 → 5 → 4 → 6 → 7  
**Parallelizable:** Phase 4 can start after Phase 1; Phase 5 can start after Phase 1

---

## Success Criteria

| Metric | Target |
|--------|--------|
| **Template Coverage** | 100% of work items use dynamic templates |
| **Dashboard Queries** | 5 live Dataview dashboards with 0 manual updates |
| **Kanban Boards** | 3 active boards (Sprint, ADR, Feature) |
| **Codebase Links** | 20+ Obsidian URIs in source files |
| **Graphify Nodes** | 50+ positioned nodes in 5 module rooms |
| **Canvas Diagrams** | 4 system maps (Context, Data Flow, Threat, Module interiors) |
| **ADR Pipeline** | All 17 ADRs in Kanban with correct status |
| **Search Speed** | Graphify query returns results < 2s |
| **Team Onboarding** | New member productive in < 30 min |

---

## Estimated Effort

| Phase | Hours | Can Parallelize |
|-------|-------|-----------------|
| 1. Foundation | 2-3 | No (blocks all) |
| 2. Templates & Automation | 2-3 | After Phase 1 |
| 3. Dashboards & Kanban | 1-2 | After Phase 2 |
| 4. Graphify/MemPalace | 2-3 | After Phase 1 |
| 5. Codebase Linking | 1-2 | After Phase 1 |
| 6. Migration & Cleanup | 1-2 | After Phases 1-3 |
| 7. Workflow Integration | 0.5 | After Phase 6 |
| **Total** | **10-16 hours** | **~2 days focused** |

---

*This plan is the execution companion to `docs/OBSIDIAN_VAULT_STRUCTURE.md`. Execute phases in order, validate at each step.*