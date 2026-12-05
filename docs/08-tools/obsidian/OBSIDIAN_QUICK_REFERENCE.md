# Obsidian Vault Quick Reference — Intercom-Alpha

> **One-page cheat sheet for vault structure, plugins, and workflows**

---

## 📁 PARA Folder Structure (Target)

```
docs/obsidian-vault/
├── 00-Projects/              # Active work (Features, Bugs, Sprints, Releases)
│   ├── _templates/           # 10 Templater templates
│   └── [FEAT]..., [BUG]..., [SPRINT]..., [RELEASE]...
├── 10-Areas/                 # Long-term module ownership
│   ├── shared/               # sharedLogic (commonMain)
│   ├── androidApp/           # Android Compose
│   ├── iosApp/               # iOS SwiftUI (100% Native)
│   ├── server/               # Ktor WebSocket SFU
│   ├── build-logic/          # Gradle Convention Plugins
│   ├── design-system/        # Cross-platform UI Contract
│   ├── ci-cd/                # GitHub Actions / Fastlane
│   └── architecture/         # ADR Index, System Maps (Canvas)
├── 20-Resources/             # Reference & Knowledge Base
│   ├── adr/                  # 18 ADRs (MADR format)
│   ├── platform-refs/        # Android/iOS reference guides
│   ├── kmp-internals/        # KMP deep-dive notes
│   ├── code-snippets/        # Reusable implementations
│   ├── domain-modeling/      # GLOSSARY, Domain Entities, MOCs
│   ├── meeting-notes/        # Timestamped meeting records
│   └── external-refs/        # RFCs, Specs, Standards
└── 30-Archives/              # Cold storage (never delete)
    ├── 2024-Q4/
    ├── deprecated/
    └── old-release-notes/
```

---

## 🔌 Plugin Ecosystem — Install Status

### ✅ Already Installed (23)
| Plugin | Purpose |
|--------|---------|
| obsidian-git | Auto-commit, push, branch |
| obsidian-kanban | Sprint & ADR boards |
| calendar | Visual date navigation |
| dataview | Live queries (dashboards) |
| templater | Dynamic templates + JS |
| advanced-tables | Table editing |
| excalidraw | Architecture sketches |
| markdown-preprocessor | Pre-render transforms |
| text-expand | Snippet expansion |
| nldates-obsidian | Natural language dates |
| obsidian-tasks-plugin | Queryable tasks with recurrence |
| periodic-notes | Sprint/Daily/Weekly notes |
| quickadd | Capture macros |
| remember-cursor-position | UX |
| table-editor-obsidian | Spreadsheet-like tables |
| unique-attachments | Dedupe images |
| various-complements | Autocomplete |
| cm-editor-syntax-highlight-obsidian | Code blocks |
| file-tree-alternative | Better file explorer |
| folding | Collapse sections |
| heading-link | Deep link to headings |
| note-refactor | Extract decisions |
| outliner | Hierarchical editing |

### ❌ **Missing Critical Plugins (Install These)**
| Plugin | Install Via | Purpose |
|--------|-------------|---------|
| **obsidian-lsp** | Community | Kotlin/Swift/TS code intelligence |
| **obsidian-github-copilot** | Community | AI completion in vault |
| **graph-analysis** | Community | Centrality, communities, orphans |
| **mermaid-tools** | Community | Better Mermaid rendering |
| **plantuml** | Community | Class diagrams for domain model |
| **code-runner** | Community | Execute Kotlin/Python snippets |
| **advanced-uri** | Community | Deep linking from code comments |
| **buttons** | Community | Toolbar template invocation |

---

## 🎯 Key Workflows

### Ralph Story Cycle → Vault Actions
| Phase | Vault Action |
|-------|--------------|
| **Select & Branch** | `New Feature` button → creates `[FEAT] Story.md` linked to Sprint |
| **Orient** | Read ADR Index, Area docs, Domain MOC |
| **Implement** | Update feature spec, add code snippets, link ADRs in KDoc |
| **Test & Build** | Mark tasks done in feature note |
| **Review Gate** | `New Code Review` button → `[CR] PR #N.md` |
| **Commit & Merge** | Move to Done, `graphify update .` |
| **Track** | Update progress.txt, append to MEMORY.md |

### Daily Standup (Periodic Note)
```markdown
# Standup 2025-01-15

## ✅ Yesterday
```dataview TASK FROM "00-Projects" WHERE completed = date(today) ```

## 🎯 Today
```dataview TASK FROM "00-Projects" WHERE due = date(today) OR status = "in-progress" ```

## 🚧 Blockers
- 

## Sprint: [[SPRINT 2025-W03]]
```

---

## 📊 Dataview Dashboards (Create These)

| Dashboard | Location | Key Query |
|-----------|----------|-----------|
| **ADR Index** | `10-Areas/architecture/` | `TABLE status, date FROM "20-Resources/adr"` |
| **Active Features** | `10-Areas/architecture/` | `TABLE status, priority FROM "00-Projects" WHERE type="feature"` |
| **Bug Triage** | `10-Areas/architecture/` | `TABLE severity, status FROM "00-Projects" WHERE type="bug"` |
| **Sprint Board** | `00-Projects/` | `TASK FROM "00-Projects" GROUP BY status` |
| **Code Snippets** | `20-Resources/code-snippets/` | `TABLE language, tags FROM "20-Resources/code-snippets"` |

---

## 🧠 Graphify / MemPalace Setup

### Spatial Layout (Manual Positioning)
```
Graphify Groups (Rooms):
├── kmp-core (center)          ← shared, build-logic, crypto, audio-dsp, mesh-net
├── clients (right)            ← androidApp, iosApp, desktopApp, webApp
├── infrastructure (top)       ← server, ci-cd
├── decisions (left)           ← All 18 ADRs as landmarks
└── design-system (bottom)     ← tokens, components
```

### Canvas Whiteboards (Per Room)
| Canvas File | Purpose |
|-------------|---------|
| `sharedLogic.canvas` | Packet flow, Audio pipeline, Crypto |
| `androidApp.canvas` | Compose Nav, BLE Service, AudioRecord |
| `iosApp.canvas` | SwiftUI State, IntercomBridge, AVAudioEngine |
| `server.canvas` | WebSocket Protocol, SFU Routing |
| `System Context Diagram.canvas` | Full system map |
| `Data Flow Voice→Mesh→Voice.canvas` | End-to-end sequence |

### Sync Protocol
```bash
# After each story:
cd /path/to/Intercom-Alpha
graphify update .                              # AST sync (fast)
graphify query "<topic>" --budget 200         # Verify

# Monthly:
graphify analyze                               # Find orphans, hubs
```

---

## 🔗 Codebase Linking (Add to Source Files)

### Kotlin (KDoc)
```kotlin
/**
 * See: obsidian://open?vault=Intercom-Alpha&file=20-Resources%2Fadr%2FADR-004-Crypto.md
 * See: obsidian://open?vault=Intercom-Alpha&file=20-Resources%2Fcode-snippets%2Fshared%2FPacketCipher.md
 */
```

### Swift (DocC)
```swift
/// See: obsidian://open?vault=Intercom-Alpha&file=10-Areas%2FiosApp%2FIntercomBridge.kt%20Patterns.md
/// See: obsidian://open?vault=Intercom-Alpha&file=20-Resources%2Fcode-snippets%2Fios%2FKotlin%20Flow%20AsyncSequence%20Bridge.md
```

### Top 10 Files to Tag
1. `PacketCipher.kt` → ADR-004, snippet
2. `PacketDeduplicator.kt` → ADR-002, snippet
3. `IntercomBridge.kt` (iosMain) → iosApp Area, snippet
4. `AndroidPlatformBridge.kt` → androidApp Area, snippet
5. `MeshTransport.kt` → ADR-002, shared Area
6. `AudioCodec.kt` → ADR-003/010, snippet
7. `AdaptiveBitrateEngine.kt` → ADR-015, snippet
8. `MeshPacketFecEngine.kt` → ADR-016, snippet
9. `BleMtuAggregator.kt` → ADR-018, snippet
10. `MeshKeyRatchet.kt` → ADR-008, snippet

---

## 📝 Templates (In `00-Projects/_templates/`)

| Template | QuickAdd Macro | Key Fields |
|----------|----------------|------------|
| `adr.md` | `New ADR` | status, deciders, platform impacts |
| `feature-spec.md` | `New Feature` | modules, goals, testing, rollout |
| `bug-report.md` | `New Bug` | severity, env, root cause, fix |
| `sprint-planning.md` | `New Sprint` | capacity, DoD checklist |
| `daily-standup.md` | Auto (Periodic) | Dataview queries for tasks |
| `retrospective.md` | `New Retro` | Start/Stop/Continue + actions |
| `code-review.md` | `New Code Review` | Security/Perf/Arch/Testing/Docs |
| `release-notes.md` | `New Release` | highlights, breaking, artifacts |
| `meeting-note.md` | `New Meeting` | decisions (#decision), actions (#action) |
| `spike-poc.md` | `New Spike` | hypothesis, findings, recommendation |

---

## ⚡ Quick Commands

```bash
# Graphify sync (after code changes)
cd ~/Projects/Intercom-Alpha && graphify update .

# Graphify query (before code search)
graphify query "BLE mesh flooding" --budget 500

# Open vault from terminal
obsidian "D:/ObsidianVault/Vault1/ObsidianVault/01_Projects/Mobile-Android/Intercom-Alpha"

# Run tests (verification gate)
./gradlew test
./gradlew :app:androidApp:assembleDebug :app:sharedLogic:compileKotlinIosSimulatorArm64
```

---

## 🔧 LSP Configuration (`.obsidian/plugins/lsp/settings.json`)

```json
{
  "servers": {
    "kotlin-language-server": {
      "command": "kotlin-language-server",
      "rootPatterns": ["settings.gradle.kts", "build.gradle.kts"],
      "filetypes": ["kotlin", "kt"]
    },
    "sourcekit-lsp": {
      "command": "sourcekit-lsp",
      "rootPatterns": ["*.xcodeproj", "*.xcworkspace"],
      "filetypes": ["swift"]
    },
    "typescript-language-server": {
      "command": "typescript-language-server",
      "args": ["--stdio"],
      "rootPatterns": ["package.json", "tsconfig.json"],
      "filetypes": ["typescript", "javascript"]
    }
  }
}
```

**Prerequisites:**
```bash
npm install -g kotlin-language-server typescript-language-server typescript
# sourcekit-lsp included with Xcode
```

---

## 📅 Maintenance Cadence

| When | Action |
|------|--------|
| **Daily** | Standup note, Kanban moves, `graphify update .` |
| **Sprint Start** | Create sprint note, populate from backlog |
| **Sprint End** | Retrospective, archive features, update release notes |
| **Weekly** | `graphify query "orphaned" --budget 100`, prune links |
| **Monthly** | Review ADR status, update Domain MOC, sync Graphify wiki |
| **Release** | Finalize release notes, tag Graphify snapshot, git tag |

---

## 🎯 Success Metrics

- [ ] 10 dynamic templates in use
- [ ] 5 live Dataview dashboards
- [ ] 3 active Kanban boards
- [ ] 20+ Obsidian URIs in source code
- [ ] 50+ Graphify nodes in 5 module rooms
- [ ] 4 Canvas system diagrams
- [ ] All 18 ADRs in Kanban pipeline
- [ ] Team onboarding < 30 min

---

*Full details: `docs/OBSIDIAN_VAULT_STRUCTURE.md` | Implementation plan: `docs/OBSIDIAN_VAULT_IMPLEMENTATION_PLAN.md`*