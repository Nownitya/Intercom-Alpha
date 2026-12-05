---
title: "Agent Coordination Plan — Intercom-Alpha"
type: "coordination"
status: "active"
owner: "All"
last_updated: "2025-06-15"
sprint: "Sprint 38"
branch: "feature/ICA-3801-basecamp-console"
commits: ["806dee6", "5516dc3"]
github_issue: "#8"
github_pr: "#7"
tags: ["coordination", "multi-agent", "workflow", "sprint-38"]
---

# Agent Coordination Plan — Intercom-Alpha

> **Purpose:** Single source of truth for multi-agent coordination (Nemotron in Android Studio, Codex, Human).
> **Scope:** Sprint 38 (ICA-3801 closeout → ICA-3802 start) and ongoing.
> **Updated:** 2025-06-15
> **Owners:** Nemotron (Android Studio), Codex (GitHub/CLI), Human (Hardware/Decisions)

---

## 1. Agent Roles & Capabilities

| Agent | Environment | Strengths | Claims Work Via |
|-------|-------------|-----------|-----------------|
| **Nemotron** | Android Studio (this session) | Kotlin/Compose/Swift edits, Gradle builds, Graphify, local tests, device logs | This chat session |
| **Codex** | GitHub Web / CLI (separate session) | GitHub Issues/PRs, CI/CD, cross-repo search, web research, multi-file refactors | GitHub Issues |
| **Human** | Physical devices, GitHub UI | Real hardware tests, architectural decisions, merge approvals | GitHub UI / Voice |

---

## 2. Work Claiming Protocol (Mandatory)

### Before Starting Any Task
1. **Read** the GitHub issue for the task
2. **Claim** by commenting: `🔒 CLAIMED by <Agent> — <App/Session> — Branch: <branch-name>`
3. **Verify** no other agent has claimed it (earliest timestamp wins)
4. **Re-verify** claim before first edit

### During Work
- Update issue status: `Ready → In Progress → Blocked / In Review → Done`
- Each agent works on its own branch or worktree
- Shared hardware (test phone) = single owner at a time

### At Handoff / Completion
Leave **exactly three lines** on the issue:
```
1. What changed: <one sentence>
2. What passed: <commit SHA | test log | device result>
3. What remains: <next step or "none">
```
Record disagreements/blockers so next agent picks up without re-reading chat.

---

## 3. Sprint 38 Task Breakdown & Ownership

### ICA-3801 Closeout (Current Phase)

| Task ID | Description | Owner | Branch | Status | GitHub Issue |
|---------|-------------|-------|--------|--------|--------------|
| **ICA-3801-WEB** | Clean web app: remove all Bluetooth/Basecamp code, landing page only | **Nemotron** | `cleanup/web-landing-page` | ✅ Done | #8 |
| **ICA-3801-DOC** | Update `docs/ICA-3801-PLAN.md`: record "website = landing page only" | **Nemotron** | same | ✅ Done | #8 |
| **ICA-3801-CLEAN** | Remove leftover Bluetooth imports from `webApp` sources | **Nemotron** | same | ✅ Done | #8 |
| **ICA-3801-MOBILE** | Mobile operator flow: HomeUiState, RepeaterUiState expose isRepeaterModeActive & repeaterTelemetry | **Nemotron** | `feature/ICA-3801-basecamp-console` | ✅ Done | #8 |
| **ICA-3801-PHYSICAL** | Physical test: Phone A (repeater) + Phone B (operator) → forwarding, ping/pong, stale telemetry, reconnect recovery | **Human** | N/A | ⏳ Pending | #8 |
| **ICA-3801-EVIDENCE** | Record build SHA, device models, test results on GitHub issue | **Human** | N/A | ⏳ Pending | #8 |
| **ICA-3801-MERGE** | Final PR review, auto-merge enable, verify merge | **Codex** | `main` | ⏳ Pending | #8 |

### ICA-3802 Fleet Monitoring (Next Phase)

| Task ID | Description | Owner | Branch | Status | GitHub Issue |
|---------|-------------|-------|--------|--------|--------------|
| **ICA-3802-SERVER** | Fleet registry, squad registry, telemetry aggregator | **Codex** | `feat/fleet-server` | ⏳ Planned | #TBD |
| **ICA-3802-SHARED** | FleetMonitor model, squad registry, telemetry collection | **Nemotron** | `feat/fleet-shared` | ⏳ Planned | #TBD |
| **ICA-3802-ANDROID** | Fleet monitoring Compose screen, multi-squad picker | **Nemotron** | `feat/fleet-android` | ⏳ Planned | #TBD |
| **ICA-3802-IOS** | Fleet monitoring SwiftUI screen, squad picker | **Codex** | `feat/fleet-ios` | ⏳ Planned | #TBD |
| **ICA-3802-TELEMETRY** | Battery health, peer connectivity, link quality per squad | **Nemotron** | `feat/fleet-telemetry` | ⏳ Planned | #TBD |

---

## 4. Communication Channels

| Channel | Purpose | Participants |
|---------|---------|--------------|
| **GitHub Issues** | Task claims, status, handoffs, evidence | All agents |
| **PR Comments** | Code review, merge decisions | Codex + Human |
| **This Chat (Nemotron)** | Code edits, builds, Graphify, local tests | Nemotron + Human |
| **Codex Session** | GitHub ops, CI/CD, web research, multi-file refactors | Codex + Human |
| **Voice/Slack** | Architectural decisions, blockers | Human + (any) |

---

## 5. Evidence Standards (Reuse, Don't Re-run)

| Evidence Type | Format | Reuse Window |
|---------------|--------|--------------|
| **Unit Tests** | `./gradlew test` log + commit SHA | Until code changes |
| **Android Build** | `assembleDebug` success + APK path | Until Android sources change |
| **Web Build** | `compileKotlinJs` success | Until web sources change |
| **Device Test** | Phone models, Android/iOS versions, build SHA, video/log | Until hardware/env changes |
| **Graphify** | `graphify update .` + node count | Until code changes |

**Rule:** Cite evidence by commit SHA on GitHub issue. Re-run only when code or environment changes.

---

## 6. Branch & Merge Rules

| Rule | Detail |
|------|--------|
| **One task = one branch** | `feat/ica-3801-web-cleanup`, `feat/ica-3802-fleet-server` |
| **Branch from `origin/main`** | Always |
| **PR targets `main`** | Direct, no intermediate branches |
| **Auto-merge enabled** | After CI passes + Human approval |
| **Squash merge** | Keeps history clean |
| **Delete branch after merge** | Yes |

---

## 7. Immediate Next Actions (This Session)

| Step | Action | Agent | Done? |
|------|--------|-------|-------|
| 1 | Create GitHub issue "ICA-3801 Closeout Checklist" with table above | **Human** | ✅ |
| 2 | Link PR #7 in that issue | **Human** | ✅ |
| 3 | Clean web app (remove Bluetooth code) | **Nemotron** | ✅ |
| 4 | Update `docs/ICA-3801-PLAN.md` | **Nemotron** | ✅ |
| 5 | Push commit, update issue with SHA | **Nemotron** | ✅ |
| 6 | Physical device test (2 phones) | **Human** | ⏳ |
| 7 | Record evidence on issue | **Human** | ⏳ |
| 8 | Codex reviews PR, enables auto-merge | **Codex** | ⏳ |

---

## 8. Quick Reference for Codex

When you open the repo:
1. **Read** this file (`docs/AGENT_COORDINATION_PLAN.md`)
2. **Check** GitHub issue "ICA-3801 Closeout Checklist" for unclaimed items
3. **Claim** with `🔒 CLAIMED by Codex — GitHub Web — Branch: <name>`
4. **Work** on your branch, push, open PR
5. **Handoff** with three lines on the issue

**Codex-owned tasks this sprint:**
- ICA-3801-MERGE (final PR review/merge)
- ICA-3802-SERVER (fleet registry + telemetry aggregator)
- ICA-3802-IOS (SwiftUI fleet screen)

---

## 9. Quick Reference for Nemotron

In this Android Studio session:
1. **Read** this file and the linked GitHub issue
2. **Claim** web cleanup tasks in chat
3. **Edit** code, run builds/tests, update Graphify
3. **Handoff** with three lines in chat + commit SHA

**Nemotron-owned tasks this sprint:**
- ICA-3801-WEB (web app cleanup)
- ICA-3801-DOC (plan update)
- ICA-3801-CLEAN (Bluetooth import removal)
- ICA-3802-SHARED / ANDROID / TELEMETRY (next phase)

---

## 10. Quick Reference for Human

- **Create** the GitHub issue now (template below)
- **Run** physical test when code ready
- **Approve** PR merge
- **Decide** architectural questions

---

## Appendix: GitHub Issue Template (Copy-Paste)

```markdown
# ICA-3801 Closeout Checklist

## Tasks
- [ ] **ICA-3801-WEB** Clean web app — remove Bluetooth/Basecamp code, landing page only
  - Owner: Nemotron | Branch: cleanup/web-landing-page
- [ ] **ICA-3801-DOC** Update ICA-3801-PLAN.md — "website = landing page only"
  - Owner: Nemotron
- [ ] **ICA-3801-CLEAN** Remove leftover Bluetooth imports from webApp
  - Owner: Nemotron
- [ ] **ICA-3801-PHYSICAL** Physical test: Phone A (repeater) + Phone B (operator)
  - Owner: Human
  - Criteria: forwarding telemetry ✅, ping/pong ✅, stale telemetry after disconnect ✅, reconnect recovery ✅
- [ ] **ICA-3801-EVIDENCE** Record build SHA, device models, test results
  - Owner: Human
- [ ] **ICA-3801-MERGE** Final PR review, auto-merge, verify merge
  - Owner: Codex | PR: #7

## Handoff Log
<!-- Agents leave 3-line handoffs here -->
```

---

*This document lives at `docs/AGENT_COORDINATION_PLAN.md`. Update it when roles, tasks, or protocols change. All agents must read before starting work.*