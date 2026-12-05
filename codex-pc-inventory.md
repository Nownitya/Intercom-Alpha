# Codex and Windows inventory

Snapshot for 28 November 2026. Registered, configured, and discovered items are labeled by source.

## Intercom-Alpha filter

| Priority | Tools and skills | Reason |
|---|---|---|
| Keep for coding | Ponytail Full | Keep the smallest complete diff and the checks it needs. The publisher's 39-task Claude Code benchmark reported 45% fewer output tokens and 26% lower cost. Codex savings on this repo are unmeasured. |
| Keep for daily development | Graphify, Git, Gradle wrapper, Android SDK and Android CLI | Graphify scopes codebase exploration and is required by the project. Build and device tools provide direct verification. Limit their output to what the task needs. |
| Keep for stories and releases | GSD, Ralph, OpenCodeReview, GitHub CLI | Use the mandated planning, implementation, review, and release gates when the work calls for them. Use MemPalace when prior decisions matter. |
| Trim duplicate workflows first | gstack review, QA and verify, ECC review, TDD and verification, overlapping project skills | Use the project workflow when applicable. Add another workflow only when it provides a distinct check the task needs. Skip councils and agent loops unless requested. |
| Keep ECC selectively | android-clean-architecture, compose-multiplatform-patterns, kotlin-coroutines-flows, kotlin-ktor-patterns, kotlin-testing, swiftui-patterns, swift-protocol-di-testing | ECC has 328 cached skills. These few match the project stack. Load them for concrete questions and keep iOS UI native SwiftUI. |
| Use MCP and browser tools on demand | Chrome DevTools, browser and computer use, Context7, GitHub MCP, Stitch | Choose the interface that can answer the question or verify the behavior. Avoid fetching the same data through multiple interfaces. |
| Leave outside routine coding | Finance, Gmail, Pets, document and slide tools, unrelated ECC stacks | Use these when the requested work needs them. |
| Leave on disk | Dormant checkouts, apps, model files, and unused caches | Installation alone does not spend model tokens. |

The recurring context costs to watch are skill and tool descriptions injected into a turn, loaded instructions, hook output, and tool results. The inventory counts disk entries and configuration. No plugins or settings were changed.

### Workflow trim list

| Job | Use first | Skip by default |
|---|---|---|
| Debug a failing build or test | Project systematic-debugging | A second debugging pass with diagnosing-bugs or ECC debugging skills, unless the first pass stalls |
| Verify a code change | Project verification-before-completion and the applicable Gradle checks | gstack-verify and ECC verification-loop for the same checks |
| Review a story before commit | OpenCodeReview and the required repo gate | gstack-review, ponytail-review, and ECC security-review as additional routine passes |
| Write a regression test | One project TDD skill where applicable | ECC tdd-workflow or a second TDD skill for the same change |
| Plan or verify a full phase | The applicable GSD phase skill | Parallel planning or review workflows covering the same scope |
| Diagnose a UI flow | One browser or device tool suited to the target | Multiple tools checking the same interaction |

## Enabled Codex plugins

| Plugin | Version |
|---|---|
| documents@openai-primary-runtime | 26.1123.11515 |
| pdf@openai-primary-runtime | 26.1123.11515 |
| spreadsheets@openai-primary-runtime | 26.1123.11515 |
| presentations@openai-primary-runtime | 26.1123.11515 |
| template-creator@openai-primary-runtime | 26.1123.11515 |
| codex-app-tools@openai-bundled | 26.1120.50957 |
| browser@openai-bundled | 26.1120.50957 |
| unified-computer-use@openai-bundled | 26.1120.50957 |
| computer-use@openai-bundled | 26.1120.50957 |
| visualize@openai-bundled | 1.0.114 |
| ecc@ecc | 2.2.3 |
| ponytail@ponytail | 5.3.3 |

## MCP servers and connected tools

| Server or namespace | Source and status |
|---|---|
| chrome-devtools | Codex CLI · enabled True |
| codex_app | Codex CLI · enabled False |
| cua_repl | Codex CLI · enabled True |
| node_repl | Codex CLI · enabled True |
| gsd | Intercom-Alpha .agents/mcp_config.json · configured |
| context7 | Intercom-Alpha .agents/mcp_config.json · configured |
| github | Intercom-Alpha .agents/mcp_config.json · configured |
| stitch | Intercom-Alpha .agents/mcp_config.json · configured |
| artifact_session | Exposed in this Codex chat |
| chrome_devtools | Exposed in this Codex chat |
| codex_app | Exposed in this Codex chat |
| codex_apps | Exposed in this Codex chat |
| codex_apps__foliyo_stocks___mfs | Exposed in this Codex chat |
| node_repl | Exposed in this Codex chat |
| cua_repl | Exposed in this Codex chat |
| AlphaStocks | Connected app exposed in this Codex chat |
| ChatGPT Space | Connected app exposed in this Codex chat |
| Codex Document Control | Connected app exposed in this Codex chat |
| Foliyo Stocks & MFs | Connected app exposed in this Codex chat |
| Gmail | Connected app exposed in this Codex chat |
| Google Drive | Connected app exposed in this Codex chat |
| Hotline | Connected app exposed in this Codex chat |
| Pets | Connected app exposed in this Codex chat |
| Plugin Management | Connected app exposed in this Codex chat |
| Safety Settings | Connected app exposed in this Codex chat |
| Search Service | Connected app exposed in this Codex chat |
| Sites | Connected app exposed in this Codex chat |

## Git repositories and worktrees

| Checkout | Location |
|---|---|
| ecc | C:/Users/Nownitya/.codex/.tmp/marketplaces/ecc |
| ponytail | C:/Users/Nownitya/.codex/.tmp/marketplaces/ponytail |
| gstack | C:/Users/Nownitya/.gstack/repos/gstack |
| intercom-release-ce94f860-52da-4849-bc58-dab6cded97a5 | C:/Users/Nownitya/AppData/Local/Temp/intercom-release-ce94f860-52da-4849-bc58-dab6cded97a5 |
| multi-container-app | D:/Code/Repos/GitClone/Docker/First/multi-container-app |
| welcome-to-docker | D:/Code/Repos/GitClone/Docker/First/welcome-to-docker |
| bindmount-apps | D:/Code/Repos/GitClone/Docker/Second/bindmount-apps |
| multi-container-app | D:/Code/Repos/GitClone/Docker/Second/multi-container-app |
| FinCalc | D:/Code/Repos/GitClone/FinCalc |
| example | D:/Code/Sandbox/UV/example |
| Notes | D:/Projects/Android/AndroidCompose/Project4/Notes |
| ToDo | D:/Projects/Android/AndroidCompose/Project4/ToDo |
| ToDo | D:/Projects/Android/AndroidCompose/Projects1/ToDo |
| Project3 | D:/Projects/Antigravity/Project3 |
| Ai-Models-List | D:/Projects/Antigravity/Project4/Ai-Models-List |
| Intercom-Alpha | D:/Projects/Antigravity/Project4/Intercom-Alpha |
| ICA-3704 | D:/Projects/Antigravity/Project4/Intercom-Alpha/scratch/ICA-3704 |
| NEXORA | D:/Projects/Antigravity/Project4/NEXORA |
| 00-Official | D:/Projects/OpenCode/Study/BPSC-TRE-4/00-Official |
| 01-Computer-Science | D:/Projects/OpenCode/Study/BPSC-TRE-4/01-Computer-Science |
| 02-General-Studies | D:/Projects/OpenCode/Study/BPSC-TRE-4/02-General-Studies |
| 03-Language | D:/Projects/OpenCode/Study/BPSC-TRE-4/03-Language |
| 04-Mock-Tests | D:/Projects/OpenCode/Study/BPSC-TRE-4/04-Mock-Tests |
| 05-Revision | D:/Projects/OpenCode/Study/BPSC-TRE-4/05-Revision |
| 99-Archive | D:/Projects/OpenCode/Study/BPSC-TRE-4/99-Archive |
| Chopify | D:/Software/Apps/Chopify |
| Chopify-original | D:/Software/Portable/AutoClipping-RelocationBackup/Chopify-original |

## Skills

| Scope or package | Skill |
|---|---|
| Codex system | create-statusline |
| Codex system | imagegen |
| Codex system | openai-docs |
| Codex system | review-agent |
| Codex system | skill-creator |
| Codex system | skill-installer |
| Codex user | android-cli |
| Codex user | gstack |
| Codex user | gstack-autoplan |
| Codex user | gstack-benchmark |
| Codex user | gstack-benchmark-models |
| Codex user | gstack-browse |
| Codex user | gstack-canary |
| Codex user | gstack-careful |
| Codex user | gstack-claude-code |
| Codex user | gstack-context-restore |
| Codex user | gstack-context-save |
| Codex user | gstack-cso |
| Codex user | gstack-design-consultation |
| Codex user | gstack-design-html |
| Codex user | gstack-design-motion |
| Codex user | gstack-design-review |
| Codex user | gstack-design-shotgun |
| Codex user | gstack-deslop-shared-libs |
| Codex user | gstack-devex-review |
| Codex user | gstack-diagram |
| Codex user | gstack-document-generate |
| Codex user | gstack-document-release |
| Codex user | gstack-eval-plan |
| Codex user | gstack-freeze |
| Codex user | gstack-guard |
| Codex user | gstack-health |
| Codex user | gstack-ios-clean |
| Codex user | gstack-ios-design-review |
| Codex user | gstack-ios-fix |
| Codex user | gstack-ios-qa |
| Codex user | gstack-ios-sync |
| Codex user | gstack-land-and-deploy |
| Codex user | gstack-landing-report |
| Codex user | gstack-learn |
| Codex user | gstack-make-pdf |
| Codex user | gstack-modernize |
| Codex user | gstack-office-hours |
| Codex user | gstack-open-gstack-browser |
| Codex user | gstack-pair-agent |
| Codex user | gstack-plan-ceo-review |
| Codex user | gstack-plan-design-review |
| Codex user | gstack-plan-devex-review |
| Codex user | gstack-plan-eng-review |
| Codex user | gstack-plan-tune |
| Codex user | gstack-qa |
| Codex user | gstack-qa-only |
| Codex user | gstack-retro |
| Codex user | gstack-review |
| Codex user | gstack-runaway-stopper |
| Codex user | gstack-scrape |
| Codex user | gstack-setup-browser-cookies |
| Codex user | gstack-setup-deploy |
| Codex user | gstack-setup-gbrain |
| Codex user | gstack-ship |
| Codex user | gstack-skillify |
| Codex user | gstack-spec |
| Codex user | gstack-sync-gbrain |
| Codex user | gstack-test-audit |
| Codex user | gstack-ubicloud |
| Codex user | gstack-unfreeze |
| Codex user | gstack-upgrade |
| Codex user | gstack-verify |
| Codex user | gstack-write-skill |
| Codex project | graphify |
| Intercom-Alpha shared | brainstorming |
| Intercom-Alpha shared | code-review |
| Intercom-Alpha shared | codebase-design |
| Intercom-Alpha shared | diagnosing-bugs |
| Intercom-Alpha shared | diagnosing-superpowers |
| Intercom-Alpha shared | dispatching-parallel-agents |
| Intercom-Alpha shared | domain-modeling |
| Intercom-Alpha shared | executing-plans |
| Intercom-Alpha shared | finishing-a-development-branch |
| Intercom-Alpha shared | git-guardrails-claude-code |
| Intercom-Alpha shared | grilling |
| Intercom-Alpha shared | gsd-execute-phase |
| Intercom-Alpha shared | gsd-forensics |
| Intercom-Alpha shared | gsd-manager |
| Intercom-Alpha shared | gsd-map-codebase |
| Intercom-Alpha shared | gsd-mempalace-capture |
| Intercom-Alpha shared | gsd-mempalace-recall |
| Intercom-Alpha shared | gsd-milestone-summary |
| Intercom-Alpha shared | gsd-plan-phase |
| Intercom-Alpha shared | gsd-progress |
| Intercom-Alpha shared | gsd-verify-work |
| Intercom-Alpha shared | prototype |
| Intercom-Alpha shared | receiving-code-review |
| Intercom-Alpha shared | requesting-code-review |
| Intercom-Alpha shared | research |
| Intercom-Alpha shared | setup-pre-commit |
| Intercom-Alpha shared | subagent-driven-development |
| Intercom-Alpha shared | systematic-debugging |
| Intercom-Alpha shared | tdd |
| Intercom-Alpha shared | test-driven-development |
| Intercom-Alpha shared | ui-ux-pro-max |
| Intercom-Alpha shared | using-git-worktrees |
| Intercom-Alpha shared | using-superpowers |
| Intercom-Alpha shared | verification-before-completion |
| Intercom-Alpha shared | writing-plans |
| Intercom-Alpha shared | writing-skills |
| Claude Code user | android-cli |
| ecc@ecc (2.2.3, cached) | accessibility |
| ecc@ecc (2.2.3, cached) | agent-architecture-audit |
| ecc@ecc (2.2.3, cached) | agent-eval |
| ecc@ecc (2.2.3, cached) | agent-harness-construction |
| ecc@ecc (2.2.3, cached) | agent-introspection-debugging |
| ecc@ecc (2.2.3, cached) | agent-payment-x402 |
| ecc@ecc (2.2.3, cached) | agent-runtime-gateway-smoke-test |
| ecc@ecc (2.2.3, cached) | agent-security-hardening |
| ecc@ecc (2.2.3, cached) | agent-self-evaluation |
| ecc@ecc (2.2.3, cached) | agent-sort |
| ecc@ecc (2.2.3, cached) | agentic-engineering |
| ecc@ecc (2.2.3, cached) | agentic-os |
| ecc@ecc (2.2.3, cached) | ai-first-engineering |
| ecc@ecc (2.2.3, cached) | ai-regression-testing |
| ecc@ecc (2.2.3, cached) | android-clean-architecture |
| ecc@ecc (2.2.3, cached) | angular-developer |
| ecc@ecc (2.2.3, cached) | api-connector-builder |
| ecc@ecc (2.2.3, cached) | api-design |
| ecc@ecc (2.2.3, cached) | architecture-decision-records |
| ecc@ecc (2.2.3, cached) | article-writing |
| ecc@ecc (2.2.3, cached) | automation-audit-ops |
| ecc@ecc (2.2.3, cached) | autonomous-agent-harness |
| ecc@ecc (2.2.3, cached) | autonomous-loops |
| ecc@ecc (2.2.3, cached) | backend-patterns |
| ecc@ecc (2.2.3, cached) | benchmark |
| ecc@ecc (2.2.3, cached) | benchmark-methodology |
| ecc@ecc (2.2.3, cached) | benchmark-optimization-loop |
| ecc@ecc (2.2.3, cached) | bengali-nlp |
| ecc@ecc (2.2.3, cached) | blender-motion-state-inspection |
| ecc@ecc (2.2.3, cached) | blueprint |
| ecc@ecc (2.2.3, cached) | brand-discovery |
| ecc@ecc (2.2.3, cached) | brand-voice |
| ecc@ecc (2.2.3, cached) | brownfield-retrospective |
| ecc@ecc (2.2.3, cached) | browser-qa |
| ecc@ecc (2.2.3, cached) | bun-runtime |
| ecc@ecc (2.2.3, cached) | canary-watch |
| ecc@ecc (2.2.3, cached) | carrier-relationship-management |
| ecc@ecc (2.2.3, cached) | change-impact |
| ecc@ecc (2.2.3, cached) | cisco-ios-patterns |
| ecc@ecc (2.2.3, cached) | ck |
| ecc@ecc (2.2.3, cached) | click-path-audit |
| ecc@ecc (2.2.3, cached) | clickhouse-io |
| ecc@ecc (2.2.3, cached) | code-tour |
| ecc@ecc (2.2.3, cached) | codebase-onboarding |
| ecc@ecc (2.2.3, cached) | codehealth-mcp |
| ecc@ecc (2.2.3, cached) | coding-standards |
| ecc@ecc (2.2.3, cached) | competitive-platform-analysis |
| ecc@ecc (2.2.3, cached) | competitive-report-structure |
| ecc@ecc (2.2.3, cached) | compose-multiplatform-patterns |
| ecc@ecc (2.2.3, cached) | config-gc |
| ecc@ecc (2.2.3, cached) | config-health |
| ecc@ecc (2.2.3, cached) | configure-ecc |
| ecc@ecc (2.2.3, cached) | connections-optimizer |
| ecc@ecc (2.2.3, cached) | content-engine |
| ecc@ecc (2.2.3, cached) | content-hash-cache-pattern |
| ecc@ecc (2.2.3, cached) | context-and-decisions |
| ecc@ecc (2.2.3, cached) | context-budget |
| ecc@ecc (2.2.3, cached) | continuous-agent-loop |
| ecc@ecc (2.2.3, cached) | continuous-learning |
| ecc@ecc (2.2.3, cached) | continuous-learning-v2 |
| ecc@ecc (2.2.3, cached) | contract-first |
| ecc@ecc (2.2.3, cached) | conventional-commit-review |
| ecc@ecc (2.2.3, cached) | cost-aware-llm-pipeline |
| ecc@ecc (2.2.3, cached) | cost-tracking |
| ecc@ecc (2.2.3, cached) | council |
| ecc@ecc (2.2.3, cached) | council-multi-model |
| ecc@ecc (2.2.3, cached) | counterparty-channel-discipline |
| ecc@ecc (2.2.3, cached) | cpp-coding-standards |
| ecc@ecc (2.2.3, cached) | cpp-testing |
| ecc@ecc (2.2.3, cached) | crosspost |
| ecc@ecc (2.2.3, cached) | csharp-testing |
| ecc@ecc (2.2.3, cached) | customer-billing-ops |
| ecc@ecc (2.2.3, cached) | customs-trade-compliance |
| ecc@ecc (2.2.3, cached) | dart-flutter-patterns |
| ecc@ecc (2.2.3, cached) | dashboard-builder |
| ecc@ecc (2.2.3, cached) | data-scraper-agent |
| ecc@ecc (2.2.3, cached) | data-throughput-accelerator |
| ecc@ecc (2.2.3, cached) | database-migrations |
| ecc@ecc (2.2.3, cached) | deep-research |
| ecc@ecc (2.2.3, cached) | deepseek-harness-setup |
| ecc@ecc (2.2.3, cached) | defi-amm-security |
| ecc@ecc (2.2.3, cached) | delivery-gate |
| ecc@ecc (2.2.3, cached) | deployment-patterns |
| ecc@ecc (2.2.3, cached) | design-system |
| ecc@ecc (2.2.3, cached) | dev-team |
| ecc@ecc (2.2.3, cached) | devfleet |
| ecc@ecc (2.2.3, cached) | django-celery |
| ecc@ecc (2.2.3, cached) | django-patterns |
| ecc@ecc (2.2.3, cached) | django-security |
| ecc@ecc (2.2.3, cached) | django-tdd |
| ecc@ecc (2.2.3, cached) | django-verification |
| ecc@ecc (2.2.3, cached) | dmux-workflows |
| ecc@ecc (2.2.3, cached) | docker-patterns |
| ecc@ecc (2.2.3, cached) | docs-governance |
| ecc@ecc (2.2.3, cached) | documentation-lookup |
| ecc@ecc (2.2.3, cached) | dotnet-patterns |
| ecc@ecc (2.2.3, cached) | dynamic-workflow-mode |
| ecc@ecc (2.2.3, cached) | e2e-testing |
| ecc@ecc (2.2.3, cached) | ecc-contribution-review |
| ecc@ecc (2.2.3, cached) | ecc-guide |
| ecc@ecc (2.2.3, cached) | ecc-recipes |
| ecc@ecc (2.2.3, cached) | ecc-tools-cost-audit |
| ecc@ecc (2.2.3, cached) | email-ops |
| ecc@ecc (2.2.3, cached) | energy-procurement |
| ecc@ecc (2.2.3, cached) | enterprise-agent-ops |
| ecc@ecc (2.2.3, cached) | error-handling |
| ecc@ecc (2.2.3, cached) | esign-field-placement |
| ecc@ecc (2.2.3, cached) | eval-harness |
| ecc@ecc (2.2.3, cached) | evm-token-decimals |
| ecc@ecc (2.2.3, cached) | exa-search |
| ecc@ecc (2.2.3, cached) | fal-ai-media |
| ecc@ecc (2.2.3, cached) | fastapi-patterns |
| ecc@ecc (2.2.3, cached) | finance-billing-ops |
| ecc@ecc (2.2.3, cached) | flox-environments |
| ecc@ecc (2.2.3, cached) | flutter-dart-code-review |
| ecc@ecc (2.2.3, cached) | foundation-models-on-device |
| ecc@ecc (2.2.3, cached) | frontend-a11y |
| ecc@ecc (2.2.3, cached) | frontend-design-direction |
| ecc@ecc (2.2.3, cached) | frontend-patterns |
| ecc@ecc (2.2.3, cached) | frontend-slides |
| ecc@ecc (2.2.3, cached) | fsharp-testing |
| ecc@ecc (2.2.3, cached) | gan-style-harness |
| ecc@ecc (2.2.3, cached) | gateguard |
| ecc@ecc (2.2.3, cached) | generating-python-installer |
| ecc@ecc (2.2.3, cached) | git-workflow |
| ecc@ecc (2.2.3, cached) | github-ops |
| ecc@ecc (2.2.3, cached) | godot-patterns |
| ecc@ecc (2.2.3, cached) | godot-testing |
| ecc@ecc (2.2.3, cached) | golang-patterns |
| ecc@ecc (2.2.3, cached) | golang-testing |
| ecc@ecc (2.2.3, cached) | google-workspace-ops |
| ecc@ecc (2.2.3, cached) | growth-log |
| ecc@ecc (2.2.3, cached) | healthcare-cdss-patterns |
| ecc@ecc (2.2.3, cached) | healthcare-emr-patterns |
| ecc@ecc (2.2.3, cached) | healthcare-eval-harness |
| ecc@ecc (2.2.3, cached) | healthcare-phi-compliance |
| ecc@ecc (2.2.3, cached) | hermes-imports |
| ecc@ecc (2.2.3, cached) | hexagonal-architecture |
| ecc@ecc (2.2.3, cached) | hipaa-compliance |
| ecc@ecc (2.2.3, cached) | homelab-network-readiness |
| ecc@ecc (2.2.3, cached) | homelab-network-setup |
| ecc@ecc (2.2.3, cached) | homelab-pihole-dns |
| ecc@ecc (2.2.3, cached) | homelab-vlan-segmentation |
| ecc@ecc (2.2.3, cached) | homelab-wireguard-vpn |
| ecc@ecc (2.2.3, cached) | hookify-rules |
| ecc@ecc (2.2.3, cached) | i18n-sync |
| ecc@ecc (2.2.3, cached) | inherit-legacy-style |
| ecc@ecc (2.2.3, cached) | intent-driven-development |
| ecc@ecc (2.2.3, cached) | inventory-demand-planning |
| ecc@ecc (2.2.3, cached) | investor-materials |
| ecc@ecc (2.2.3, cached) | investor-outreach |
| ecc@ecc (2.2.3, cached) | ios-icon-gen |
| ecc@ecc (2.2.3, cached) | issue-review |
| ecc@ecc (2.2.3, cached) | iterative-retrieval |
| ecc@ecc (2.2.3, cached) | ito-baskets |
| ecc@ecc (2.2.3, cached) | ito-compute |
| ecc@ecc (2.2.3, cached) | ito-inference |
| ecc@ecc (2.2.3, cached) | ito-training |
| ecc@ecc (2.2.3, cached) | java-coding-standards |
| ecc@ecc (2.2.3, cached) | jira-integration |
| ecc@ecc (2.2.3, cached) | jpa-patterns |
| ecc@ecc (2.2.3, cached) | knowledge-ops |
| ecc@ecc (2.2.3, cached) | kotlin-coroutines-flows |
| ecc@ecc (2.2.3, cached) | kotlin-exposed-patterns |
| ecc@ecc (2.2.3, cached) | kotlin-ktor-patterns |
| ecc@ecc (2.2.3, cached) | kotlin-patterns |
| ecc@ecc (2.2.3, cached) | kotlin-testing |
| ecc@ecc (2.2.3, cached) | kubernetes-patterns |
| ecc@ecc (2.2.3, cached) | laravel-patterns |
| ecc@ecc (2.2.3, cached) | laravel-plugin-discovery |
| ecc@ecc (2.2.3, cached) | laravel-security |
| ecc@ecc (2.2.3, cached) | laravel-tdd |
| ecc@ecc (2.2.3, cached) | laravel-verification |
| ecc@ecc (2.2.3, cached) | latency-critical-systems |
| ecc@ecc (2.2.3, cached) | lead-intelligence |
| ecc@ecc (2.2.3, cached) | leanrea |
| ecc@ecc (2.2.3, cached) | liquid-glass-design |
| ecc@ecc (2.2.3, cached) | living-docs-governance |
| ecc@ecc (2.2.3, cached) | llm-trading-agent-security |
| ecc@ecc (2.2.3, cached) | logistics-exception-management |
| ecc@ecc (2.2.3, cached) | loop-design-check |
| ecc@ecc (2.2.3, cached) | mailtrap-email-integration |
| ecc@ecc (2.2.3, cached) | make-interfaces-feel-better |
| ecc@ecc (2.2.3, cached) | manim-video |
| ecc@ecc (2.2.3, cached) | market-research |
| ecc@ecc (2.2.3, cached) | marketing-campaign |
| ecc@ecc (2.2.3, cached) | master-agreement-generator |
| ecc@ecc (2.2.3, cached) | mcp-dependency-review |
| ecc@ecc (2.2.3, cached) | mcp-server-patterns |
| ecc@ecc (2.2.3, cached) | messages-ops |
| ecc@ecc (2.2.3, cached) | ml-adoption-playbook |
| ecc@ecc (2.2.3, cached) | mle-workflow |
| ecc@ecc (2.2.3, cached) | module-governance |
| ecc@ecc (2.2.3, cached) | module-regression |
| ecc@ecc (2.2.3, cached) | motion-advanced |
| ecc@ecc (2.2.3, cached) | motion-foundations |
| ecc@ecc (2.2.3, cached) | motion-patterns |
| ecc@ecc (2.2.3, cached) | mybatis-patterns |
| ecc@ecc (2.2.3, cached) | mysql-patterns |
| ecc@ecc (2.2.3, cached) | nanoclaw-repl |
| ecc@ecc (2.2.3, cached) | nasiko-control-plane |
| ecc@ecc (2.2.3, cached) | nestjs-patterns |
| ecc@ecc (2.2.3, cached) | netmiko-ssh-automation |
| ecc@ecc (2.2.3, cached) | network-bgp-diagnostics |
| ecc@ecc (2.2.3, cached) | network-config-validation |
| ecc@ecc (2.2.3, cached) | network-interface-health |
| ecc@ecc (2.2.3, cached) | nextjs-turbopack |
| ecc@ecc (2.2.3, cached) | nodejs-keccak256 |
| ecc@ecc (2.2.3, cached) | nutrient-document-processing |
| ecc@ecc (2.2.3, cached) | nuxt4-patterns |
| ecc@ecc (2.2.3, cached) | openclaw-persona-forge |
| ecc@ecc (2.2.3, cached) | opensource-pipeline |
| ecc@ecc (2.2.3, cached) | operator-approval-loop |
| ecc@ecc (2.2.3, cached) | orch-add-feature |
| ecc@ecc (2.2.3, cached) | orch-build-mvp |
| ecc@ecc (2.2.3, cached) | orch-change-feature |
| ecc@ecc (2.2.3, cached) | orch-fix-defect |
| ecc@ecc (2.2.3, cached) | orch-pipeline |
| ecc@ecc (2.2.3, cached) | orch-refine-code |
| ecc@ecc (2.2.3, cached) | osint-investigation |
| ecc@ecc (2.2.3, cached) | parallel-execution-optimizer |
| ecc@ecc (2.2.3, cached) | perl-patterns |
| ecc@ecc (2.2.3, cached) | perl-security |
| ecc@ecc (2.2.3, cached) | perl-testing |
| ecc@ecc (2.2.3, cached) | plan-canvas |
| ecc@ecc (2.2.3, cached) | plan-orchestrate |
| ecc@ecc (2.2.3, cached) | plankton-code-quality |
| ecc@ecc (2.2.3, cached) | platform-factory |
| ecc@ecc (2.2.3, cached) | postgres-patterns |
| ecc@ecc (2.2.3, cached) | prediction-market-oracle-research |
| ecc@ecc (2.2.3, cached) | prediction-market-risk-review |
| ecc@ecc (2.2.3, cached) | prisma-patterns |
| ecc@ecc (2.2.3, cached) | product-capability |
| ecc@ecc (2.2.3, cached) | product-lens |
| ecc@ecc (2.2.3, cached) | production-audit |
| ecc@ecc (2.2.3, cached) | production-scheduling |
| ecc@ecc (2.2.3, cached) | project-flow-ops |
| ecc@ecc (2.2.3, cached) | prompt-caching-strategy |
| ecc@ecc (2.2.3, cached) | prompt-optimizer |
| ecc@ecc (2.2.3, cached) | python-patterns |
| ecc@ecc (2.2.3, cached) | python-testing |
| ecc@ecc (2.2.3, cached) | pytorch-patterns |
| ecc@ecc (2.2.3, cached) | quality-nonconformance |
| ecc@ecc (2.2.3, cached) | quarkus-patterns |
| ecc@ecc (2.2.3, cached) | quarkus-security |
| ecc@ecc (2.2.3, cached) | quarkus-tdd |
| ecc@ecc (2.2.3, cached) | quarkus-verification |
| ecc@ecc (2.2.3, cached) | rails-patterns |
| ecc@ecc (2.2.3, cached) | rails-security |
| ecc@ecc (2.2.3, cached) | ralphinho-rfc-pipeline |
| ecc@ecc (2.2.3, cached) | react-native-patterns |
| ecc@ecc (2.2.3, cached) | react-patterns |
| ecc@ecc (2.2.3, cached) | react-performance |
| ecc@ecc (2.2.3, cached) | react-testing |
| ecc@ecc (2.2.3, cached) | recsys-pipeline-architect |
| ecc@ecc (2.2.3, cached) | recursive-decision-ledger |
| ecc@ecc (2.2.3, cached) | redis-patterns |
| ecc@ecc (2.2.3, cached) | regex-vs-llm-structured-text |
| ecc@ecc (2.2.3, cached) | remotion-video-creation |
| ecc@ecc (2.2.3, cached) | repo-scan |
| ecc@ecc (2.2.3, cached) | research-ops |
| ecc@ecc (2.2.3, cached) | returns-reverse-logistics |
| ecc@ecc (2.2.3, cached) | roundhouse-x402 |
| ecc@ecc (2.2.3, cached) | rules-distill |
| ecc@ecc (2.2.3, cached) | rust-patterns |
| ecc@ecc (2.2.3, cached) | rust-testing |
| ecc@ecc (2.2.3, cached) | safety-guard |
| ecc@ecc (2.2.3, cached) | santa-method |
| ecc@ecc (2.2.3, cached) | scientific-db-openalex-database |
| ecc@ecc (2.2.3, cached) | scientific-db-pubmed-database |
| ecc@ecc (2.2.3, cached) | scientific-db-uspto-database |
| ecc@ecc (2.2.3, cached) | scientific-pkg-gget |
| ecc@ecc (2.2.3, cached) | scientific-thinking-literature-review |
| ecc@ecc (2.2.3, cached) | scientific-thinking-scholar-evaluation |
| ecc@ecc (2.2.3, cached) | search-first |
| ecc@ecc (2.2.3, cached) | security-bounty-hunter |
| ecc@ecc (2.2.3, cached) | security-review |
| ecc@ecc (2.2.3, cached) | security-scan |
| ecc@ecc (2.2.3, cached) | seo |
| ecc@ecc (2.2.3, cached) | short-video-distribution |
| ecc@ecc (2.2.3, cached) | skill-comply |
| ecc@ecc (2.2.3, cached) | skill-host-compat |
| ecc@ecc (2.2.3, cached) | skill-scout |
| ecc@ecc (2.2.3, cached) | skill-stocktake |
| ecc@ecc (2.2.3, cached) | social-graph-ranker |
| ecc@ecc (2.2.3, cached) | social-publisher |
| ecc@ecc (2.2.3, cached) | springboot-patterns |
| ecc@ecc (2.2.3, cached) | springboot-security |
| ecc@ecc (2.2.3, cached) | springboot-tdd |
| ecc@ecc (2.2.3, cached) | springboot-verification |
| ecc@ecc (2.2.3, cached) | story-lifecycle |
| ecc@ecc (2.2.3, cached) | strategic-compact |
| ecc@ecc (2.2.3, cached) | swift-actor-persistence |
| ecc@ecc (2.2.3, cached) | swift-concurrency-6-2 |
| ecc@ecc (2.2.3, cached) | swift-protocol-di-testing |
| ecc@ecc (2.2.3, cached) | swiftui-patterns |
| ecc@ecc (2.2.3, cached) | taste |
| ecc@ecc (2.2.3, cached) | taste-application |
| ecc@ecc (2.2.3, cached) | taste-distillation |
| ecc@ecc (2.2.3, cached) | tasteforge-video |
| ecc@ecc (2.2.3, cached) | tdd-workflow |
| ecc@ecc (2.2.3, cached) | team-agent-orchestration |
| ecc@ecc (2.2.3, cached) | team-builder |
| ecc@ecc (2.2.3, cached) | terminal-opener |
| ecc@ecc (2.2.3, cached) | terminal-ops |
| ecc@ecc (2.2.3, cached) | terraform-patterns |
| ecc@ecc (2.2.3, cached) | test-collaboration |
| ecc@ecc (2.2.3, cached) | tinystruct-patterns |
| ecc@ecc (2.2.3, cached) | token-budget-advisor |
| ecc@ecc (2.2.3, cached) | token-card |
| ecc@ecc (2.2.3, cached) | typescript-patterns |
| ecc@ecc (2.2.3, cached) | ui-canvas |
| ecc@ecc (2.2.3, cached) | ui-demo |
| ecc@ecc (2.2.3, cached) | ui-to-vue |
| ecc@ecc (2.2.3, cached) | uncloud |
| ecc@ecc (2.2.3, cached) | unified-memory |
| ecc@ecc (2.2.3, cached) | unified-notifications-ops |
| ecc@ecc (2.2.3, cached) | verification-loop |
| ecc@ecc (2.2.3, cached) | video-editing |
| ecc@ecc (2.2.3, cached) | videodb |
| ecc@ecc (2.2.3, cached) | visa-doc-translate |
| ecc@ecc (2.2.3, cached) | vite-patterns |
| ecc@ecc (2.2.3, cached) | vue-patterns |
| ecc@ecc (2.2.3, cached) | web-perimeter-owasp-2025-audit |
| ecc@ecc (2.2.3, cached) | windows-desktop-e2e |
| ecc@ecc (2.2.3, cached) | workspace-surface-audit |
| ecc@ecc (2.2.3, cached) | x-api |
| ecc@ecc (2.2.3, cached) | yoruba-localization-testing |
| computer-use@openai-bundled (26.1120.50957, cached) | computer-use |
| visualize@openai-bundled (1.0.114, cached) | visualize |
| google-drive@openai-curated-remote (0.1.28, cached) | google-docs |
| google-drive@openai-curated-remote (0.1.28, cached) | google-drive |
| google-drive@openai-curated-remote (0.1.28, cached) | google-drive-comments |
| google-drive@openai-curated-remote (0.1.28, cached) | google-sheets |
| google-drive@openai-curated-remote (0.1.28, cached) | google-slides |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-analytics-dashboard |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-business-review |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-design-report |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-experiment-analysis |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-financial-budget |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-investment-committee-memo |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-legal-memorandum |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-market-trends-report |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-minimal-letterhead |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-operating-calendar |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-operating-review |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-project-kickoff |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-project-tracker |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-sales-pipeline |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-simple-dark-mode |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-simple-light-mode |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-strategy-memorandum |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-system-design |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-team-alignment |
| openai-templates@openai-curated-remote (0.1.1, cached) | artifact-template-three-statement-forecast |
| pages@openai-curated-remote (0.1.26, cached) | maintain-space |
| pages@openai-curated-remote (0.1.26, cached) | manage-schedules |
| pages@openai-curated-remote (0.1.26, cached) | organize-space |
| pages@openai-curated-remote (0.1.26, cached) | write-page |
| plugin-management@openai-curated-remote (0.1.0, cached) | plugin-management |
| sites@openai-curated-remote (1.1.7, cached) | sites |
| sites@openai-curated-remote (1.1.7, cached) | sites-remix |
| stock-etf-panel-screener@openai-curated-remote (2.5.9, cached) | screen-stocks-etfs |
| visualize@openai-curated-remote (1.0.109, cached) | visualize |
| work-pets@openai-curated-remote (0.1.6, cached) | create-pet |
| work-pets@openai-curated-remote (0.1.6, cached) | pets |
| work-pets@openai-curated-remote (0.1.6, cached) | update-pet |
| documents@openai-primary-runtime (26.1123.11515, cached) | documents |
| pdf@openai-primary-runtime (26.1123.11515, cached) | pdf |
| presentations@openai-primary-runtime (26.1123.11515, cached) | presentations |
| spreadsheets@openai-primary-runtime (26.1123.11515, cached) | excel-live-control |
| spreadsheets@openai-primary-runtime (26.1123.11515, cached) | spreadsheets |
| template-creator@openai-primary-runtime (26.1123.11515, cached) | template-creator |
| ponytail@ponytail (5.3.3, cached) | ponytail |
| ponytail@ponytail (5.3.3, cached) | ponytail-audit |
| ponytail@ponytail (5.3.3, cached) | ponytail-debt |
| ponytail@ponytail (5.3.3, cached) | ponytail-gain |
| ponytail@ponytail (5.3.3, cached) | ponytail-help |
| ponytail@ponytail (5.3.3, cached) | ponytail-review |

## Windows registered software

| Application | Version |
|---|---|
| Android Studio | 2026.2.2.10 |
| Copilot | 158.0.4370.45 |
| Dell Connected Service Delivery SubAgent | 1.1.2.0 |
| Git | 2.45.1 |
| Google Chrome | 158.0.8127.37 |
| Logi Download Assistant | 2.0.1020 |
| Logi Options+ | 2.9.1013853 |
| Microsoft Edge | 158.0.4370.45 |
| Microsoft Edge WebView2 Runtime | 158.0.4370.45 |
| Microsoft Office Home and Student 2021 - en-us | 16.0.20326.20318 |
| Microsoft OneDrive | 26.212.1029.0006 |
| Microsoft Visual C++ v14 Redistributable (x64) - 14.52.37029 | 14.52.37029.0 |
| Microsoft Visual C++ v14 Redistributable (x86) - 14.52.37029 | 14.52.37029.0 |
| Microsoft Visual Studio Installer | 4.12.34.54489 |
| Microsoft Windows Application Compatibility Fix Database |  |
| Microsoft Windows Desktop Runtime 10.0.12 (x64) | 10.0.12.50000 |
| NVIDIA Graphics Driver 610.74 | 610.74 |
| NVIDIA Install Application | 2.1002.461.0 |
| Photos | 26.212.1029.0006 |
| Visual Studio Community 2026 | 18.12.1 |
| Windows Software Development Kit - Windows 10.0.26100.9457 | 10.1.26100.9457 |

## Windows Start menu

| App | App ID |
|---|---|
| Android Studio | D:\Software\Apps\Android\AndroidStudio\bin\studio64.exe |
| Antigravity IDE | Google.AntigravityIDE |
| Apple Music | AppleInc.AppleMusicWin_nzyj5cx40ttqa!App |
| Apple TV | AppleInc.AppleTVWin_nzyj5cx40ttqa!App |
| Application Verifier (WOW) | {D65231B0-B2F1-4857-A4CE-A8E7C6EA7D27}\appverif.exe |
| Application Verifier (X64) | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\appverif.exe |
| Calculator | Microsoft.WindowsCalculator_8wekyb3d8bbwe!App |
| Camera | Microsoft.WindowsCamera_8wekyb3d8bbwe!App |
| Character Map | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\charmap.exe |
| ChatGPT | OpenAI.Codex_2p2nqsd0c76g0!App |
| Click to Do | MicrosoftWindows.Client.CoreAI_cw5n1h2txyewy!ClickToDoApp |
| Clock | Microsoft.WindowsAlarms_8wekyb3d8bbwe!App |
| Command Prompt | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\cmd.exe |
| Component Services | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\comexp.msc |
| Computer Management | Microsoft.AutoGenerated.{8ABD94FB-E7D6-84A6-A997-C918EDDE0AE5} |
| Control Panel | Microsoft.Windows.ControlPanel |
| Copilot | Microsoft.MicrosoftOfficeHub_8wekyb3d8bbwe!Microsoft.MicrosoftOfficeHub |
| Debuggable Package Manager | Microsoft.AutoGenerated.{96690F80-0B7F-841E-E0DB-CC38AC5C839F} |
| Defragment and Optimize Drives | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\dfrgui.exe |
| Dell SupportAssist PC Analytics | Dell.SupportAssistPCAnalytics_18ctm2993j0dg!App |
| Dev Home | Microsoft.Windows.DevHome_8wekyb3d8bbwe!App |
| Developer Command Prompt for VS | Microsoft.AutoGenerated.{DD0C8265-3625-801F-0053-2D8DB20761F4} |
| Developer PowerShell for VS | Microsoft.AutoGenerated.{787F95FA-1A89-BF98-70FA-0F5E0562B005} |
| Disk Cleanup | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\cleanmgr.exe |
| Documentation for Desktop Apps | {7C5A40EF-A0FB-4BFC-874A-C0F2E0B9FA8E}\Windows Kits\10\Shortcuts\DesktopAppsDocumentation.url |
| Documentation for UWP Apps | {7C5A40EF-A0FB-4BFC-874A-C0F2E0B9FA8E}\Windows Kits\10\Shortcuts\UWPAppsDocumentation.url |
| Event Viewer | Microsoft.AutoGenerated.{BB044BFD-25B7-2FAA-22A8-6371A93E0456} |
| Excel | Microsoft.Office.EXCEL.EXE.15 |
| Family | MicrosoftCorporationII.MicrosoftFamily_8wekyb3d8bbwe!App |
| Feedback Hub | Microsoft.WindowsFeedbackHub_8wekyb3d8bbwe!App |
| File Explorer | Microsoft.Windows.Explorer |
| Game Bar | Microsoft.XboxGamingOverlay_8wekyb3d8bbwe!App |
| Get Help | Microsoft.GetHelp_8wekyb3d8bbwe!App |
| Get Started | MicrosoftWindows.Client.CBS_cw5n1h2txyewy!WebExperienceHost |
| Git Bash | Microsoft.AutoGenerated.{0FDD9C6B-656B-0F1F-AB08-B1CDBB7067B3} |
| Git CMD | Microsoft.AutoGenerated.{29591C0F-7C09-B655-C0EB-8544FCA7D1DE} |
| Git FAQs (Frequently Asked Questions) | https://github.com/git-for-windows/git/wiki/FAQ |
| Git GUI | {6D809377-6AF0-444B-8957-A3773F02200E}\Git\cmd\git-gui.exe |
| Git Release Notes | {6D809377-6AF0-444B-8957-A3773F02200E}\Git\ReleaseNotes.html |
| Google Chrome | Chrome |
| IDLE (Python 3.11 64-bit) | Microsoft.AutoGenerated.{A35813D3-E53E-B478-2D8A-EB15505E4772} |
| IDLE (Python 3.14 64-bit) | Microsoft.AutoGenerated.{52104CC1-D047-F710-25CE-3929637E65F7} |
| Intel® Graphics Software | AppUp.IntelArcSoftware_8j3eq9eme6ctt!INTELGRAPHICSSOFTWARE |
| Intel® Rapid Storage Technology Application | AppUp.IntelOptaneMemoryandStorageManagement_8j3eq9eme6ctt!App |
| iSCSI Initiator | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\iscsicpl.exe |
| iTunes | AppleInc.iTunes_nzyj5cx40ttqa!iTunes |
| Live captions | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\LiveCaptions.exe |
| Logi Download Assistant | Logi.Download.Assistant |
| Logi Options+ | Logi.OptionsPlus.App |
| Magnifier | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\magnify.exe |
| MaxxAudio Pro by Waves – Speaker and Microphone Audio Control and Nx 3D Sound | WavesAudio.Dell.MaxxAudioPro |
| MaxxAudioPro | WavesAudio.MaxxAudioProforDell2022_fh4rh281wavaa!App |
| Media Player | Microsoft.ZuneMusic_8wekyb3d8bbwe!Microsoft.ZuneMusic |
| Microsoft Clipchamp | Clipchamp.Clipchamp_yxz26nhyzhsrt!App |
| Microsoft Edge | MSEdge |
| Microsoft News | Microsoft.BingNews_8wekyb3d8bbwe!AppexNews |
| Microsoft Store | Microsoft.WindowsStore_8wekyb3d8bbwe!App |
| Microsoft Teams | MSTeams_8wekyb3d8bbwe!MSTeams |
| Microsoft To Do | Microsoft.Todos_8wekyb3d8bbwe!App |
| Mouzi | cc.mouzi.app |
| Narrator | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\narrator.exe |
| Netflix | 4DF9E0F8.Netflix_mcm4njqhnhss8!Netflix.App |
| Nightly Private Browsing | ACEBDF51E2F8FEE3;PrivateBrowsingAUMID |
| Notepad | Microsoft.WindowsNotepad_8wekyb3d8bbwe!App |
| Obsidian | md.obsidian |
| ODBC Data Sources (32-bit) | {D65231B0-B2F1-4857-A4CE-A8E7C6EA7D27}\odbcad32.exe |
| ODBC Data Sources (64-bit) | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\odbcad32.exe |
| Office Language Preferences | Microsoft.Office.SETLANG.EXE.15 |
| Ollama | D:\Software\Apps\Ollama\ollama app.exe |
| On-Screen Keyboard | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\osk.exe |
| OneDrive | Microsoft.SkyDrive.Desktop |
| OneNote | Microsoft.Office.ONENOTE.EXE.15 |
| Opera Browser | OperaSoftware.OperaWebBrowser.1795230970 |
| Outlook | Microsoft.OutlookForWindows_8wekyb3d8bbwe!Microsoft.OutlookforWindows |
| Paint | Microsoft.Paint_8wekyb3d8bbwe!App |
| Performance Monitor | Microsoft.AutoGenerated.{8AA47365-B2B3-1961-69EB-F866E376B12F} |
| Phone Link | Microsoft.YourPhone_8wekyb3d8bbwe!App |
| Photos | Microsoft.OneDrive.Photos_8wekyb3d8bbwe!OneDrive.App |
| Photos | Microsoft.Windows.Photos_8wekyb3d8bbwe!App |
| Power Automate | Microsoft.PowerAutomateDesktop_8wekyb3d8bbwe!PAD.Console |
| PowerPoint | Microsoft.Office.POWERPNT.EXE.15 |
| Python 3.11 (64-bit) | C:\Users\Nownitya\AppData\Local\Programs\Python\Python311\python.exe |
| Python 3.11 Manuals (64-bit) | C:\Users\Nownitya\AppData\Local\Programs\Python\Python311\Doc\html\index.html |
| Python 3.11 Module Docs (64-bit) | Microsoft.AutoGenerated.{F32F0E04-C9A7-36FD-5BDB-870541882553} |
| Python 3.14 (64-bit) | C:\Users\Nownitya\AppData\Local\Programs\Python\Python314\python.exe |
| Python 3.14 Manuals (64-bit) | C:\Users\Nownitya\AppData\Local\Programs\Python\Python314\Doc\html\index.html |
| Python 3.14 Module Docs (64-bit) | Microsoft.AutoGenerated.{388281D9-53FC-18C1-35E0-4680860E7BD9} |
| Quick Assist | MicrosoftCorporationII.QuickAssist_8wekyb3d8bbwe!App |
| Recovery Drive | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\RecoveryDrive.exe |
| Reference Documentation | http://docs.oracle.com/javase/25/index.html |
| Registry Editor | {F38BF404-1D43-42F2-9305-67DE0B28FC23}\regedit.exe |
| Remote Desktop Connection | Microsoft.Windows.RemoteDesktop |
| Resource Monitor | Microsoft.AutoGenerated.{C804BBA7-FA5F-CBF7-8B55-2096E5F972CB} |
| Run | Microsoft.Windows.Shell.RunDialog |
| Sample Desktop Apps | {7C5A40EF-A0FB-4BFC-874A-C0F2E0B9FA8E}\Windows Kits\10\Shortcuts\DesktopAppsSamples.url |
| Sample UWP Apps | {7C5A40EF-A0FB-4BFC-874A-C0F2E0B9FA8E}\Windows Kits\10\Shortcuts\UWPAppsSamples.url |
| Services | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\services.msc |
| Settings | windows.immersivecontrolpanel_cw5n1h2txyewy!microsoft.windows.immersivecontrolpanel |
| Snipping Tool | Microsoft.ScreenSketch_8wekyb3d8bbwe!App |
| Solitaire & Casual Games | Microsoft.MicrosoftSolitaireCollection_8wekyb3d8bbwe!App |
| Sound Recorder | Microsoft.WindowsSoundRecorder_8wekyb3d8bbwe!App |
| Steps Recorder | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\psr.exe |
| Sticky Notes | Microsoft.MicrosoftStickyNotes_8wekyb3d8bbwe!App |
| Sticky Notes (new) | Microsoft.Office.OneNote.MemoryPreview |
| System Configuration | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\msconfig.exe |
| System Information | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\msinfo32.exe |
| Task Manager | Microsoft.AutoGenerated.{923DD477-5846-686B-A659-0FCCD73851A8} |
| Task Scheduler | Microsoft.AutoGenerated.{C1C6F8AC-40A3-0F5C-146F-65A9DC70BBB4} |
| TeraCopy | TeraCopy_dh7b2k9690c90!CodeSector.TeraCopy |
| Terminal | Microsoft.WindowsTerminal_8wekyb3d8bbwe!App |
| Tools for Desktop Apps | {7C5A40EF-A0FB-4BFC-874A-C0F2E0B9FA8E}\Windows Kits\10\Shortcuts\DesktopAppsToolsDocumentation.url |
| Tools for UWP Apps | {7C5A40EF-A0FB-4BFC-874A-C0F2E0B9FA8E}\Windows Kits\10\Shortcuts\UWPAppsToolsDocumentation.url |
| Uninstall | {6D809377-6AF0-444B-8957-A3773F02200E}\LogiDownloadAssistant\Uninstall.exe |
| Visual Studio | VisualStudio.124c6ffc |
| Visual Studio Code | Microsoft.VisualStudioCode |
| Visual Studio Installer | Microsoft.VisualStudio.Installer |
| Voice access | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\voiceaccess.exe |
| Weather | Microsoft.BingWeather_8wekyb3d8bbwe!App |
| WhatsApp | 5319275A.WhatsAppDesktop_cv1g1gvanyjgm!App |
| Windows App Cert Kit | {7C5A40EF-A0FB-4BFC-874A-C0F2E0B9FA8E}\Windows Kits\10\App Certification Kit\appcertui.exe |
| Windows Backup | MicrosoftWindows.Client.CBS_cw5n1h2txyewy!WindowsBackup |
| Windows Defender Firewall with Advanced Security | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\WF.msc |
| Windows Media Player Legacy | Microsoft.Windows.MediaPlayer32 |
| Windows Memory Diagnostic | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\MdSched.exe |
| Windows PowerShell 5.1 | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\WindowsPowerShell\v1.0\powershell.exe |
| Windows PowerShell 5.1 (x86) | {D65231B0-B2F1-4857-A4CE-A8E7C6EA7D27}\WindowsPowerShell\v1.0\powershell.exe |
| Windows PowerShell ISE 5.1 | {1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\WindowsPowerShell\v1.0\PowerShell_ISE.exe |
| Windows PowerShell ISE 5.1 (x86) | {D65231B0-B2F1-4857-A4CE-A8E7C6EA7D27}\WindowsPowerShell\v1.0\PowerShell_ISE.exe |
| Windows Security | Microsoft.SecHealthUI_8wekyb3d8bbwe!SecHealthUI |
| Windows Software Development Kit | Microsoft.AutoGenerated.{3B6E7DF3-19A3-70DB-96F6-86E65A17E61C} |
| Windows Tools | Microsoft.Windows.AdministrativeTools |
| Word | Microsoft.Office.WINWORD.EXE.15 |
| x64 Native Tools Command Prompt for VS | Microsoft.AutoGenerated.{746E06C6-1C50-2DA0-6A82-A6B5C664B061} |
| x64_x86 Cross Tools Command Prompt for VS | Microsoft.AutoGenerated.{6EBB5143-8306-729E-FA82-C5289A549FC1} |
| x86 Native Tools Command Prompt for VS | Microsoft.AutoGenerated.{90BEBC66-4F9C-3137-BD40-3DBC18AA43CE} |
| x86_x64 Cross Tools Command Prompt for VS | Microsoft.AutoGenerated.{70D46EBA-962F-44DF-5882-662114D32F9E} |
| XBOX | Microsoft.GamingApp_8wekyb3d8bbwe!Microsoft.Xbox.App |

## Developer commands found on PATH

| Command | Location |
|---|---|
| codex.ps1 | D:\Software\Apps\NodeJS\codex.ps1 |
| git.exe | C:\Program Files\Git\cmd\git.exe |
| gh.exe | D:\Software\Apps\GitHubCLI\bin\gh.exe |
| node.exe | D:\Software\Apps\NodeJS\node.exe |
| npm.ps1 | D:\Software\Apps\NodeJS\npm.ps1 |
| pnpm.cmd | C:\Program Files\WindowsApps\OpenAI.CodexPrimaryRuntime.v26-1123-915-0_26.1123.915.0_x64__3k8sg7r9htsxt\dependencies\bin\fallback\pnpm.cmd |
| python.exe | C:\Users\Nownitya\AppData\Local\Programs\Python\Python314\python.exe |
| java.exe | C:\Program Files\Common Files\Oracle\Java\javapath\java.exe |
| android.exe | C:\Users\Nownitya\AppData\AndroidCLI\android.exe |
| graphify.exe | C:\Users\Nownitya\AppData\Local\IntercomTools\Graphify\Scripts\graphify.exe |
| rg.exe | C:\Program Files\WindowsApps\OpenAI.Codex_26.1120.6357.0_x64__2p2nqsd0c76g0\app\resources\rg.exe |
| wsl.exe | C:\WINDOWS\system32\wsl.exe |
| winget.exe | C:\Users\Nownitya\AppData\Local\Microsoft\WindowsApps\winget.exe |
| choco.exe | C:\ProgramData\chocolatey\bin\choco.exe |

## Global npm packages

| Package | Version |
|---|---|
| @openai/codex | 0.172.0 |
| npm | 11.20.0 |

## Software and model folders

| Name | Location |
|---|---|
| Android | D:\Software\Apps\Android |
| AndroidStudio | D:\Software\Apps\AndroidStudio |
| Chopify | D:\Software\Apps\Chopify |
| Chopify-Runtime | D:\Software\Apps\Chopify-Runtime |
| GitHubCLI | D:\Software\Apps\GitHubCLI |
| NodeJS | D:\Software\Apps\NodeJS |
| Ollama | D:\Software\Apps\Ollama |
| Ollama-Models | D:\Software\Apps\Ollama-Models |
| Whisper-Models | D:\Software\Apps\Whisper-Models |
| AutoClipping-RelocationBackup | D:\Software\Portable\AutoClipping-RelocationBackup |
| FFmpeg | D:\Software\Portable\FFmpeg |

Scope limits: Windows Store package enumeration was denied. The Start menu covers discoverable apps. The remote plugin catalog could not be queried, so chat tools and cached packages are shown separately. Git and portable app discovery was limited to the locations checked. MCP entries reflect configuration or visibility in this chat.
