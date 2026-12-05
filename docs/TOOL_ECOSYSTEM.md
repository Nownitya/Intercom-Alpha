---
title: "Tool Ecosystem Architecture — Intercom-Alpha"
type: "architecture"
status: "active"
owner: "Nemotron"
last_updated: "2025-06-15"
sprint: "Sprint 38"
branch: "feature/ICA-3801-basecamp-console"
tags: ["architecture", "tools", "ecosystem", "diagram", "obsidian", "graphify", "memPalace", "archify"]
---

# Tool Ecosystem Architecture — Intercom-Alpha

> **Purpose:** Visual map of all tools, their relationships, data flows, and integration points for the Intercom-Alpha project.

---

## Mermaid Diagram: Complete Tool Ecosystem

```mermaid
flowchart TB
    %% ==================== CORE REPOSITORY ====================
    subgraph REPO["📦 Intercom-Alpha Repository"]
        direction TB
        
        subgraph SOURCE["📁 Source Code"]
            KMP["KMP Modules\n:sharedLogic, :sharedUI\n:androidApp, :iosApp\n:desktopApp, :webApp\n:core, :server"]
            DOCS["📄 Documentation\nSESSION_LOG.md\nTASKS.md, SPRINT.md\nROADMAP.md, CHANGELOG.md\nICA-3801-PLAN.md"]
            CONFIG["⚙️ Build Config\nbuild.gradle.kts\nlibs.versions.toml\nsettings.gradle.kts"]
        end
        
        subgraph TESTS["🧪 Tests"]
            UNIT["Unit Tests\n:sharedLogic, :sharedUI\n:androidApp"]
            INTEGRATION["Integration Tests\nCross-platform"]
        end
    end

    %% ==================== BUILD & CI/CD ====================
    subgraph CI["⚙️ Build & CI/CD (GitHub Actions)"]
        GRADLE["Gradle Build\n:app:androidApp:assembleDebug\n:app:webApp:compileKotlinJs\n:app:sharedUI:compileKotlinJvm"]
        TESTS_CI["Test Execution\n./gradlew test"]
        LINT["Lint & Format\nktlint, detekt\nktfmt"]
        GRAPHIFY_CI["Graphify Auto-Update\n.graphify update ."]
        OCR["OpenCodeReview\nPR Review Gate"]
        DEPLOY["Deploy Artifacts\nAPK, AAB, IPA, Web"]
    end

    %% ==================== KNOWLEDGE GRAPH LAYER ====================
    subgraph KG["🧠 Knowledge Graph Layer"]
        GRAPHIFY["Graphify\n(github.com/tt-a1i/graphify)\nAST-based code graph\n5306 nodes, 11117 edges\n337 communities"]
        MEMPALACE["MemPalace\nSpatial memory system\nRooms=Modules\nCorridors=Dependencies\nLandmarks=ADRs"]
        ARCHIFY["Archify\n(github.com/tt-a1i/archify)\nArchitecture visualization\nInteractive HTML/JSON\nintercom-alpha-architecture.html"]
    end

    %% ==================== OBSIDIAN VAULT ====================
    subgraph OBS["📓 Obsidian Vault\n(01_Projects/Mobile-Android/Intercom-Alpha)"]
        VAULT_STRUCTURE["PARA Structure\n00-Projects/\n10-Areas/\n20-Resources/\n30-Archives/"]
        
        subgraph PLUGINS["🔌 Core Plugins (21)"]
            CORE_PLUGINS["Canvas, Daily Notes\nOutliner, Page Preview\nTemplates, Workspaces"]
        end
        
        subgraph COMMUNITY_PLUGINS["🔌 Community Plugins (29)"]
            DATVIEW["Dataview\nLive queries, dashboards"]
            TEMPLATER["Templater\nDynamic templates + JS"]
            QUICKADD["QuickAdd\nCapture macros"]
            TASKS["Tasks\nQueryable task engine"]
            KANBAN["Kanban\nBoards from markdown"]
            EXCALIDRAW["Excalidraw\nHand-drawn diagrams"]
            MERMAID["Mermaid Tools\nDiagram rendering"]
            LSP["LSP\nCode intelligence"]
            GIT["Obsidian Git\nAuto-commit, push"]
            GRAPH_ANALYSIS["Graph Analysis\nCentrality, communities"]
            ADV_URI["Advanced URI\nDeep linking"]
            BUTTONS["Buttons\nToolbar actions"]
        end
        
        subgraph VAULT_CONTENT["📄 Vault Content"]
            SESSION_LOG["SESSION_LOG.md\nComplete project memory"]
            TASKS_MD["TASKS.md\nTask breakdown"]
            SPRINT_MD["SPRINT.md\nSprint status"]
            ROADMAP_MD["ROADMAP.md\nMilestones"]
            CHANGELOG_MD["CHANGELOG.md\nKeep a Changelog"]
            COORD_PLAN["AGENT_COORDINATION_PLAN.md"]
            ICA_PLAN["ICA-3801-PLAN.md"]
            ARCHIVE["30-Archives/\nHistorical sprints"]
        end
        
        GRAPHIFY_OBS["Graphify Plugin\nSpatial graph view\nManual layout\nCanvas integration"]
    end

    %% ==================== EXTERNAL TOOLS ====================
    subgraph EXT["🌐 External Tools & Services"]
        GITHUB["GitHub\nIssues, PRs, Actions\nProjects, Wiki"]
        GIT["Git\nVersion control"]
        DOCKER["Docker\nContainerization"]
        K8S["Kubernetes\nDeployment"]
        SLACK["Slack/Discord\nTeam communication"]
        IDE["Android Studio\nIntelliJ IDEA\nVS Code"]
    end

    %% ==================== DATA FLOWS ====================
    
    %% Source to Build
    SOURCE --> GRADLE
    SOURCE --> TESTS_CI
    SOURCE --> LINT
    
    %% Build to CI
    GRADLE --> TESTS_CI
    TESTS_CI --> OCR
    LINT --> OCR
    
    %% CI to Knowledge Graph
    GRADLE --> GRAPHIFY_CI
    TESTS_CI --> GRAPHIFY_CI
    OCR --> GRAPHIFY_CI
    
    %% Knowledge Graph Internal
    GRAPHIFY_CI --> GRAPHIFY
    GRAPHIFY <--> MEMPALACE
    GRAPHIFY <--> ARCHIFY
    GRAPHIFY <--> GRAPHIFY_OBS
    
    %% Obsidian Vault
    VAULT_STRUCTURE --> VAULT_CONTENT
    COMMUNITY_PLUGINS --> VAULT_CONTENT
    VAULT_CONTENT --> GRAPHIFY_OBS
    GRAPHIFY_OBS --> GRAPHIFY
    
    %% External Integration
    GITHUB --> GIT
    GITHUB --> CI
    CI --> GITHUB
    GRAPHIFY --> GITHUB
    ARCHIFY --> GITHUB
    OBS --> GITHUB
    
    %% Documentation Flow
    SOURCE --> DOCS
    CI --> DOCS
    DOCS --> OBS
    
    %% Knowledge Retrieval
    GRAPHIFY -->|"RAG Query\n'How does X work?'"| IDE
    MEMPALACE -->|"Spatial Navigation\n'Walk to Repeater Room'"| IDE
    ARCHIFY -->|"Architecture View\n'Show Module Dependencies'"| IDE
    OBS -->|"Dataview Query\n'Active ICA-3801 tasks'"| IDE

    %% Styling
    classDef repo fill:#e3f2fd,stroke:#1976d2,stroke-width:2px
    classDef ci fill:#fff3e0,stroke:#f57c00,stroke-width:2px
    classDef kg fill:#f3e5f5,stroke:#7b1fa2,stroke-width:2px
    classDef obs fill:#e8f5e9,stroke:#388e3c,stroke-width:2px
    classDef ext fill:#fafafa,stroke:#757575,stroke-width:1px
    classDef flow fill:#fff8e1,stroke:#fbc02d,stroke-width:2px
    
    class SOURCE,TESTS,DOCS,CONFIG repo
    class GRADLE,TESTS_CI,LINT,GRAPHIFY_CI,OCR,DEPLOY ci
    class GRAPHIFY,MEMPALACE,ARCHIFY kg
    class VAULT_STRUCTURE,VAULT_CONTENT,GRAPHIFY_OBS,CORE_PLUGINS,COMMUNITY_PLUGINS obs
    class GITHUB,GIT,DOCKER,K8S,SLACK,IDE ext
```

---

## Mermaid Diagram: Data Flow & Agent Interaction

```mermaid
flowchart LR
    subgraph AGENTS["🤖 Agents"]
        HUMAN["👤 Human\n(Owner, Decisions\nPhysical Tests)"]
        NEMOTRON["🤖 Nemotron\n(Android Studio)\nImplementation, Builds\nGraphify, Tests"]
        CODEX["🤖 Codex\n(GitHub/CLI)\nPR Review, Merge\nServer, iOS, Web"]
    end

    subgraph ARTIFACTS["📦 Shared Artifacts"]
        ISSUE["GitHub Issue #8\nICA-3801 Checklist"]
        PR["PR #7\nImplementation PR"]
        LOG["SESSION_LOG.md\nComplete Memory"]
        GRAPH["Graphify Graph\n5306 nodes"]
        MEM["MemPalace\nSpatial Memory"]
        ARCH["Archify\nArchitecture Viz"]
    end

    subgraph TOOLS["🔧 Tools & Platforms"]
        GH["GitHub\nIssues, PRs, Actions"]
        OBSIDIAN["Obsidian Vault\nPARA + Plugins"]
        GRAPHIFY_TOOL["Graphify CLI\n+ Plugin"]
        ARCHIFY_TOOL["Archify\nArchitecture Viz"]
        GRADLE_TOOL["Gradle\nBuild System"]
        IDE_TOOL["Android Studio\nIntelliJ, VS Code"]
    end

    %% Agent -> Artifact Interactions
    HUMAN -->|"Creates, Decides\nApproves, Tests"| ISSUE
    HUMAN -->|"Approves Merge\nPhysical Tests"| PR
    HUMAN -->|"Records Evidence"| LOG
    
    NEMOTRON -->|"Implements\nBuilds, Tests\nGraphify Sync"| PR
    NEMOTRON -->|"Updates Log\nCommits"| LOG
    NEMOTRON -->|"Syncs Graph\nUpdates"| GRAPH
    NEMOTRON -->|"Updates Spatial\nMemory"| MEM
    
    CODEX -->|"Reviews PR\nEnables Auto-merge"| PR
    CODEX -->|"Reviews Issue\nUpdates Tasks"| ISSUE
    CODEX -->|"Plans Next Phase"| LOG
    
    %% Artifact Interactions
    PR -.->|"Linked"| ISSUE
    PR -.->|"Commits to"| LOG
    LOG -.->|"Feeds"| GRAPH
    LOG -.->|"Feeds"| MEM
    GRAPH -.->|"Visualizes"| ARCH
    MEM -.->|"Spatial View"| ARCH
    
    %% Tool Connections
    GH -.->|"Hosts"| PR
    GH -.->|"Hosts"| ISSUE
    GH -.->|"Runs"| CI
    
    OBSIDIAN -.->|"Hosts"| LOG
    OBSIDIAN -.->|"Visualizes"| GRAPHIFY_TOOL
    OBSIDIAN -.->|"Navigates"| MEM
    
    GRAPHIFY_TOOL -.->|"Updates"| GRAPH
    ARCHIFY_TOOL -.->|"Generates"| ARCH
    
    GRADLE_TOOL -.->|"Builds"| PR
    IDE_TOOL -.->|"Edits"| PR
    IDE_TOOL -.->|"Queries"| GRAPHIFY_TOOL
    IDE_TOOL -.->|"Navigates"| OBSIDIAN

    %% Styling
    classDef agent fill:#e3f2fd,stroke:#1976d2,stroke-width:2px
    classDef artifact fill:#f3e5f5,stroke:#7b1fa2,stroke-width:2px
    classDef tool fill:#e8f5e9,stroke:#388e3c,stroke-width:2px
    
    class HUMAN,NEMOTRON,CODEX agent
    class ISSUE,PR,LOG,GRAPH,MEM,ARCH artifact
    class GH,OBSIDIAN,GRAPHIFY_TOOL,ARCHIFY_TOOL,GRADLE_TOOL,IDE_TOOL tool
```

---

## Diagram: Archify Integration Points

```mermaid
flowchart TB
    subgraph ARCHIFY_ECOSYSTEM["🏗️ Archify Ecosystem (github.com/tt-a1i/archify)"]
        ARCHIFY_CLI["Archify CLI\n`archify generate`\n`archify serve`\n`archify export`"]
        ARCHIFY_CORE["Archify Core\nTypeScript/Node.js\nArchitecture DSL\nGraph Algorithms"]
        ARCHIFY_RENDER["Renderers\nHTML (Interactive)\nJSON (Data)\nMermaid (Diagrams)\nPlantUML (Export)"]
        ARCHIFY_PLUGINS["Plugin System\nCustom Analyzers\nCustom Renderers\nCustom Exporters"]
    end

    subgraph OBSIDIAN_INTEGRATION["📓 Obsidian Integration"]
        ARCHIFY_MD["Archify Markdown Export\n`.archify.md` files\nFront matter + Diagrams"]
        OBS_CANVAS["Obsidian Canvas\n`.canvas` files\nArchify nodes as cards"]
        OBS_GRAPH["Obsidian Graph View\nArchify nodes in graph\nCommunity plugins"]
        ARCHIFY_OBS_PLUGIN["⚠️ No Official Obsidian Plugin Yet\n\nWorkarounds:\n1. Export .archify.md → Import\n2. Canvas import from JSON\n3. Graph view via Dataview\n4. Manual copy to 20-Resources/archify/"]
    end

    subgraph INTERCOM_ALPHA["Intercom-Alpha Integration"]
        ARCHIFY_HTML["intercom-alpha-architecture.html\nInteractive Architecture\n337 communities, 1271 edges"]
        ARCHIFY_JSON["intercom-alpha-architecture.json\nRaw graph data\nNodes, edges, communities"]
        ARCHIFY_MD_FILES["*.archify.md files\nPer-module architecture docs\nIn 20-Resources/archify/"]
        GRAPHIFY_SYNC["Graphify → Archify Sync\nShared AST data\nUnified node IDs"]
    end

    %% Connections
    ARCHIFY_CLI --> ARCHIFY_CORE
    ARCHIFY_CORE --> ARCHIFY_RENDER
    ARCHIFY_CORE --> ARCHIFY_PLUGINS
    
    ARCHIFY_RENDER --> ARCHIFY_HTML
    ARCHIFY_RENDER --> ARCHIFY_JSON
    ARCHIFY_RENDER --> ARCHIFY_MD
    
    ARCHIFY_MD --> ARCHIFY_MD_FILES
    ARCHIFY_MD --> OBS_CANVAS
    ARCHIFY_MD --> OBS_GRAPH
    ARCHIFY_MD_FILES -.-> ARCHIFY_OBS_PLUGIN
    
    GRAPHIFY_SYNC -.->|"Shared AST\nUnified IDs"| ARCHIFY_CORE
    ARCHIFY_HTML -.->|"View in Browser"| ARCHIFY_RENDER
    ARCHIFY_JSON -.->|"Data Source"| ARCHIFY_RENDER
    
    %% Styling
    classDef archify fill:#f3e5f5,stroke:#7b1fa2,stroke-width:2px
    classDef obs fill:#e8f5e9,stroke:#388e3c,stroke-width:2px
    classDef intercom fill:#fff3e0,stroke:#f57c00,stroke-width:2px
    
    class ARCHIFY_CLI,ARCHIFY_CORE,ARCHIFY_RENDER,ARCHIFY_PLUGINS archify
    class ARCHIFY_MD,OBS_CANVAS,OBS_GRAPH,ARCHIFY_OBS_PLUGIN obs
    class ARCHIFY_HTML,ARCHIFY_JSON,ARCHIFY_MD_FILES,GRAPHIFY_SYNC intercom
```

---

## Diagram: Obsidian Plugin Architecture

```mermaid
flowchart TB
    subgraph OBSIDIAN_CORE["Obsidian Core"]
        CORE_API["Obsidian API\nPlugin API\nWorkspace API\nEditor API\nVault API"]
        CORE_UI["Core UI\nEditor, Sidebar\nGraph View, Canvas\nCommand Palette"]
    end

    subgraph COMMUNITY_PLUGINS["Community Plugins (29 Installed)"]
        subgraph KNOWLEDGE["🧠 Knowledge Management"]
            DATAVIEW["Dataview\nQuery engine, dashboards\nDataviewJS for custom views"]
            TEMPLATER["Templater\nDynamic templates + JS\nUser scripts in scripts/"]
            QUICKADD["QuickAdd\nCapture macros, choices\nTemplate invocation"]
            TASKS["Tasks\nQueryable task engine\nRecurrence, filtering"]
            KANBAN["Kanban\nBoards from markdown\nDrag-drop, columns"]
        end
        
        subgraph VISUAL["🎨 Visual & Diagrams"]
            EXCALIDRAW["Excalidraw\nHand-drawn diagrams\nMermaid ↔ Excalidraw"]
            MERMAID["Mermaid Tools\nDiagram rendering\nLive preview"]
            CANVAS["Canvas\nInfinite spatial canvas\nCards, edges, groups"]
        end
        
        subgraph CODE["💻 Code Intelligence"]
            LSP["LSP (Language Server)\nKotlin, Swift, TypeScript\nHover, goto-def, refs"]
            GIT["Obsidian Git\nAuto-commit, push, pull\nBranch, diff, blame"]
            ADV_URI["Advanced URI\nDeep linking\nobsidian://open?..."]
        end
        
        subgraph PRODUCTIVITY["⚡ Productivity"]
            TEMPLATER2["Templater\n(User scripts in scripts/)"]
            BUTTONS["Buttons\nToolbar actions\nOne-click templates"]
            OUTLINER["Outliner\nHierarchical editing\nFolding, navigation"]
        end
    end

    subgraph GRAPHIFY_INTEGRATION["Graphify Integration"]
        GRAPHIFY_PLUGIN["Graphify Obsidian Plugin\nSpatial graph view\nManual layout, groups\nCanvas integration"]
        GRAPHIFY_SYNC["Graphify Sync\n`graphify update .`\nAST → Obsidian nodes"]
        GRAPHIFY_CANVAS["Graphify ↔ Canvas\nSync positions\nCanvas ↔ Graphify"]
    end

    subgraph ARCHIFY_OBS["Archify ↔ Obsidian (Current State)"]
        ARCHIFY_EXPORT["Archify Export\n.archify.md files\nJSON + Mermaid"]
        CANVAS_IMPORT["Canvas Import\nArchify JSON → Canvas\nManual process"]
        GRAPH_VIEW["Graph View\nArchify nodes in graph\nVia Dataview query"]
        MANUAL_SYNC["⚠️ Manual Sync Required\nNo official plugin yet"]
    end

    %% Connections
    CORE_API --> COMMUNITY_PLUGINS
    CORE_UI --> COMMUNITY_PLUGINS
    
    KNOWLEDGE --> VISUAL
    VISUAL --> CODE
    CODE --> PRODUCTIVITY
    
    GRAPHIFY_PLUGIN -.->|"API"| CORE_API
    GRAPHIFY_SYNC -.->|"Sync"| GRAPHIFY_PLUGIN
    GRAPHIFY_CANVAS -.->|"Bridge"| CANVAS
    
    ARCHIFY_EXPORT -.->|"Import"| OBS_CANVAS
    CANVAS_IMPORT -.->|"Manual"| CANVAS
    GRAPH_VIEW -.->|"Query"| DATAVIEW
    MANUAL_SYNC -.->|"Needed"| ARCHIFY_OBS_PLUGIN
    
    %% Styling
    classDef core fill:#e3f2fd,stroke:#1976d2,stroke-width:2px
    classDef knowledge fill:#f3e5f5,stroke:#7b1fa2,stroke-width:2px
    classDef visual fill:#e8f5e9,stroke:#388e3c,stroke-width:2px
    classDef code fill:#fff3e0,stroke:#f57c00,stroke-width:2px
    classDef prod fill:#fce4ec,stroke:#c2185b,stroke-width:2px
    classDef graphify fill:#fff3e0,stroke:#f57c00,stroke-width:2px
    classDef archify fill:#fce4ec,stroke:#c2185b,stroke-width:2px
    
    class CORE_API,CORE_UI core
    class DATAVIEW,TEMPLATER,QUICKADD,TASKS,KANBAN knowledge
    class EXCALIDRAW,MERMAID,CANVAS visual
    class LSP,GIT,ADV_URI code
    class TEMPLATER2,BUTTONS,OUTLINER prod
    class GRAPHIFY_PLUGIN,GRAPHIFY_SYNC,GRAPHIFY_CANVAS graphify
    class ARCHIFY_EXPORT,CANVAS_IMPORT,GRAPH_VIEW,MANUAL_SYNC,ARCHIFY_OBS_PLUGIN archify
```

---

## Summary: Tool Ecosystem Status

| Category | Tool | Status | Integration Level |
|----------|------|--------|-------------------|
| **Architecture Viz** | **Archify** (tt-a1i/archify) | ✅ Active | HTML/JSON export, manual Obsidian sync |
| **Knowledge Graph** | **Graphify** | ✅ Active | CLI + Obsidian Plugin, auto-sync |
| **Spatial Memory** | **MemPalace** | ✅ Active | Spatial metaphor, Graphify bridge |
| **Note Taking** | **Obsidian** | ✅ Active | PARA vault, 29 plugins, Canvas |
| **Diagrams** | **Mermaid + Excalidraw** | ✅ Active | Live preview, Canvas embed |
| **Code Intelligence** | **LSP** | ✅ Active | Kotlin, Swift, TypeScript |
| **Task Management** | **Tasks + Kanban** | ✅ Active | Dataview queries, boards |
| **Templates** | **Templater + QuickAdd** | ✅ Active | Dynamic templates, macros |
| **Version Control** | **Git + GitHub** | ✅ Active | Auto-commit, PRs, Actions |
| **CI/CD** | **GitHub Actions + Gradle** | ✅ Active | Build, test, Graphify, OCR |
| **Architecture Viz (Obsidian)** | **Archify → Obsidian** | ⚠️ Manual | Export .archify.md → Canvas import |
| **Official Archify Obsidian Plugin** | — | ❌ Missing | Community request needed |

---

## Recommended Next Steps for Archify Integration

1. **Request/Build Obsidian Plugin** for Archify (community issue on tt-a1i/archify)
2. **Automate Sync**: GitHub Action: `graphify update .` → `archify generate` → commit .archify.md
3. **Canvas Automation**: Archify JSON → Obsidian Canvas via script
4. **Unified IDs**: Ensure Graphify node IDs = Archify node IDs for seamless cross-reference
5. **Archify in CI**: Add `archify generate` to CI pipeline for always-current architecture docs