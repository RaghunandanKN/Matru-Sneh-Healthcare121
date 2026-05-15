Below is a **complete, ready-to-use Standard Operating Procedure (SOP) in Markdown format** that you can copy, fill in your specifics, and export directly to PDF (most editors like Word, Google Docs, Notion, or Pandoc can convert Markdown to PDF). This document is written to be **exhaustive and unambiguous**, so an AI coding agent (“anti-gravity”) can implement the entire project end-to-end without needing additional clarification.

> **Important:** Before handing this to any AI agent or team, **replace all bracketed placeholders** (e.g., `[Your App Name]`, `[Region]`, `[Tech Stack]`, `[Local Health Authority]`) with your actual values. Also tailor the *“Danger Signs / Red Flag”* list and PHC/emergency instructions to match your **local maternal health guidelines**.

---

# 📄 STANDARD OPERATING PROCEDURE (SOP)  
**Project:** *[Your App Name]*  
**Type:** End-to-end product specification for mobile/web application development  
**Target Audience:** Software development team, AI coding agent (“anti-gravity”), QA, product/UX, security, and stakeholders  
**Document Version:** 1.0  
**Date:** *[Insert Date]*  
**Owner / Product Lead:** *[Name]* — *[Email / Phone]*  
**Tech Lead / Architecture Owner:** *[Name]* — *[Email]*  
**Repository / Project Link:** *[GitHub / GitLab / Project board link]*  
**License / Compliance Notes:** *[Internal policy / HIPAA/GDPR considerations if any; otherwise “Not applicable”]*  

---

## 0️⃣ How to Use This Document (For Humans & AI Agents)
This SOP is the **single source of truth** for *[Your App Name]*.  
- **Do not** implement features outside the boundaries defined here without updating this document first.  
- When providing this to an AI agent (e.g., “anti-gravity”), supply **the entire document as context** (or export it as PDF). The agent should treat every section (especially Sections 3–7) as binding implementation requirements.  
- If any section contains *[bracketed]* placeholders, the agent must **prompt the user to provide concrete values** before generating production code.

**Change Management (required process):**
- All proposed changes must be logged in **Section 12 (Change Log)** with rationale, owner, and date.  
- **Breaking changes** (navigation structure, data model, API contract, authentication model, storage/encryption approach) require approval from *[Product Lead / Tech Lead]* and a version bump.

---

## 1️⃣ Executive Summary
### 1.1 Project Overview
*[2–5 sentences describing purpose, target users, and core value. Example: “This app supports pregnant users in [Region] by simplifying daily fetal movement tracking (kick counting), providing localized nutrition guidance using familiar local foods, and clearly communicating when to seek urgent maternal care through a safety-first ‘Red Flag’ system.”]*

### 1.2 Key Objectives (measurable)
- Enable first-time smartphone users to complete the primary user flow (start kick count → view today’s summary → access nutrition guidance) in **under 60 seconds** without assistance.  
- Ensure accurate kick counting with **debounced taps** (no double-counting) and reliable local persistence with background sync.  
- Provide fully localized UI in **English + Kannada** with complete parity and culturally appropriate date/time formatting.  
- Implement a safety-critical “Danger Signs / Red Flag” flow that displays a highly visible alert with explicit PHC/emergency instructions and requires user acknowledgment.  
- Deliver a maintainable, well-documented codebase with automated tests, CI/CD, monitoring, and clear deployment/runbooks suitable for an AI agent to extend.

### 1.3 Success Criteria (release acceptance)
- [ ] Core tasks reachable within **≤ 2 taps** from the Dashboard.  
- [ ] Accessibility: WCAG 2.1 **AA** compliant (contrast, touch targets ≥ 48x48 dp, screen reader labels).  
- [ ] Localization: 100% of user-visible strings available in EN and KN; language toggle applies instantly app-wide.  
- [ ] Offline capability: kick counts saved locally immediately; syncs to backend when connectivity returns.  
- [ ] Safety: Danger sign reporting reliably triggers a persistent Red Alert with correct local escalation instructions and audit trail.  
- [ ] GenAI (if used): nutrition explanations constrained to general guidance only, available in EN and KN with required disclaimer.

### 1.4 Non-Goals / Out of Scope (explicit)
- The app **does not** provide medical diagnosis, treatment, or replace professional clinical advice.  
- Offline-only mode is **optional (v2+)** and not required for v1 if backend connectivity is reliable in the target deployment regions.  
- Advanced analytics, teleconsultation, wearables integration, payments, and social features are out of scope unless explicitly added later (tracked in Section 12).  
- Multi-tenant admin console beyond basic user/profile management is out of scope unless specified.

---

## 2️⃣ Proposed App Architecture (Screens, Navigation, High-Level Components)

### 2.1 Screen Inventory (recommended: 4–5 screens for first-time users)
| # | Screen Name | Purpose | Primary User Actions | Key Data Displayed |
|---|------------|---------|----------------------|--------------------|
| 1 | **Dashboard (Home)** | Overview + quick start | Tap **“Start Kick Count”**; open Nutrition / History / Settings | Countdown to next scan, today’s nutrition plate summary, today’s kick count |
| 2 | **Kick Counter (Utility)** | Core utility: count fetal kicks | Tap large central button; view today’s log; optional Reset (with confirmation) | Real-time count, session timestamp list, last updated time |
| 3 | **Nutrition & Health (Guide)** | Localized nutrition guidance | Browse local foods, tap **“Why it helps?”** for GenAI explanation (EN/KN) | Local food cards (Ragi, Greens, Dal, seasonal vegetables…), simple meal ideas, disclaimer |
| 4 | **Health Alerts & History (The Data)** | Trends + safety escalation | View kicks/hour (7 days), **Report Danger Signs**, acknowledge Red Alert | Kicks-per-hour table/chart, Red Flag banner, escalation instructions |
| 5 | **Settings / Language** | Preferences + optional profile | Toggle **English / ಕನ್ನಡ**, edit profile (name, optional due date, optional emergency contact) | Language selection, profile fields, app version, links to policy/terms |

### 2.2 Navigation Map (state transitions — must be implemented exactly)
- **Entry point:** Dashboard (Screen 1)  
- From **Dashboard (1)** → **Kick Counter (2)** (via “Start Kick Count”)  
- From **Dashboard (1)** → **Nutrition (3)** (via “Nutrition & Health” card/icon)  
- From **Dashboard (1)** → **Alerts & History (4)** (via “History & Alerts” card/icon)  
- From **Dashboard (1)** → **Settings (5)** (via gear icon)  
- From **Kick Counter (2)** → **Dashboard (1)** (Back / “Done”)  
- From **Nutrition (3)** → **Dashboard (1)** (Back)  
- From **Alerts & History (4)** → **Dashboard (1)** (Back)  
- From **Settings (5)** → **Dashboard (1)** (Back)  
- **Global / cross-screen safety:** If a user reports **Danger Signs** (from Screen 4 or via a modal triggered from any screen), the app **must display a prominent Red Alert banner** with explicit PHC/emergency instructions and require acknowledgment before the user can dismiss it for that session.

### 2.3 High-Level System Components (implementation view)
- **Client Application:** *[React Native / Flutter / Swift (iOS) / Kotlin (Android) / Web app]*  
  - Offline-first local storage for kick counts and optional meal logs  
  - Internationalization (i18n) layer supporting EN and KN  
  - Accessibility layer (screen reader labels, scalable text, sufficient contrast)  
- **Backend API Service:** *[Node.js + Express / Python FastAPI / Java Spring Boot / etc.]*  
  - REST or GraphQL API (define exact contract in Section 6)  
  - Authentication & authorization (recommended: OAuth2 / OIDC; if not used in v1, document the explicit security assumptions)  
- **Database:** *[PostgreSQL / MongoDB / etc.]*  
  - Stores user profiles, sessions, events, nutrition references, alerts, and audit logs  
- **Object Storage (optional):** For assets/icons, configuration, or future media (not required for v1)  
- **GenAI Integration:** Secure API integration to a LLM/GenAI provider via backend proxy with strict prompt controls and safety disclaimers  
- **Observability & Ops:** Logging, error tracking, monitoring, CI/CD pipelines, and release runbooks (Section 10)

---

## 3️⃣ Screen-by-Screen Specifications (Prompts, Layout, Behavior, Copy, Accessibility, Edge Cases)

*(For each screen below, the AI agent must implement **exact visual structure, copy (EN + KN), interaction rules, accessibility attributes, error states, and GenAI usage constraints** as specified. Replace placeholders like `{count}`, `{Name}`, etc., with runtime values.)*

### 3.1 Screen 1: Dashboard (Home)

**Purpose:** Provide a fast overview and the primary call-to-action for kick counting.  
**Visual Layout (must match):**
- **Top app bar:** App logo / name *[Your App Name]* / *[ನಿಮ್ಮ ಆಪ್ ಹೆಸರು]* on the left; **Settings (gear)** icon on the right (touch target ≥ 48x48 dp).  
- **Hero card – “Check-up Countdown”:** Large, readable text: **“Days until next check-up” / “ಮುಂದಿನ ತಪಾಸಣೆಯವರೆಗೆ ದಿನಗಳು”** followed by a numeric value like **“3 days”**. This value should be configurable by user profile (optional due date) or by backend configuration if you support remote content updates.  
- **Middle card – “Today’s Nutrition Plate”:** Title **“Today’s Nutrition Plate” / “ಇಂದಿನ ಪೋಷಕಾಂಶ ಪ್ಲೇಟ್”**. Show a compact summary (e.g., “2 servings greens, 1 ragi”). If meal logging v1 is **not** implemented, show a default healthy plate template copy.  
- **Primary CTA:** Large, high-contrast button **“Start Kick Count” / “ಕಿಕ್ ಕೌಂಟ್ ಪ್ರಾರಂಭಿಸಿ”** (recommended min size **64x64 dp** for first-time users).  
- **Secondary CTA (optional but recommended):** Card/button **“View History & Alerts” / “ಇತಿಹಾಸ ಮತ್ತು ಎಚ್ಚರಿಕೆಗಳನ್ನು ವೀಕ್ಷಿಸಿ”**.

**Exact Copy (English / Kannada) — must be verbatim**
- **App Title:** *[Your App Name]* / *[ನಿಮ್ಮ ಆಪ್ ಹೆಸರು]*  
- **Countdown Label:** “Days until next check-up” / “ಮುಂದಿನ ತಪಾಸಣೆಯವರೆಗೆ ದಿನಗಳು”  
- **Nutrition Plate Title:** “Today’s Nutrition Plate” / “ಇಂದಿನ ಪೋಷಕಾಂಶ ಪ್ಲೇಟ್”  
- **Kick Count Button:** “Start Kick Count” / “ಕಿಕ್ ಕೌಂಟ್ ಪ್ರಾರಂಭಿಸಿ”  
- **View History Button (optional):** “View History & Alerts” / “ಇತಿಹಾಸ ಮತ್ತು ಎಚ್ಚರಿಕೆಗಳನ್ನು ವೀಕ್ಷಿಸಿ”  
- **Empty state line (if no kicks today):** “No kicks recorded today yet.” / “ಇಂದು ಯಾವುದೇ ಕಿಕ್ಸ್ ದಾಖಲಾಗಿಲ್ಲ.”

**Interaction Rules & Behavior (must implement):**
- Tapping **“Start Kick Count”** must navigate to **Screen 2 (Kick Counter)** and either (a) create a new `KickCountingSession` for today (if none exists) or (b) resume the existing active session for today.  
- The “Check-up Countdown” value must reflect either (a) days until `expectedDueDate` from user profile, or (b) a fallback message if date is not set: “Set your expected due date in Settings.” / “ಸೆಟ್ಟಿಂಗ್‌ಗಳಲ್ಲಿ ನಿಮ್ಮ ನಿರೀಕ್ಷಿತ الولಿನ ದಿನವನ್ನು ಹೊಂದಿಸಿ.”  
- The Nutrition Plate summary should be derived from today’s `NutritionLog` (if implemented in v1). If not implemented, display the default template copy exactly and make it clear this is a template.  
- **Accessibility:** Top bar icon/button must have an accessible name (“Settings”). All text must meet contrast requirements. Support dynamic type / scalable font.

**Error & Empty States:**
- If the app cannot load today’s session count (network error/cache error), show a non-blocking warning: “Unable to load today’s kick count right now.” / “ಇಂದಿನ ಕಿಕ್ ಎಣಿಕೆಯನ್ನು ಲೋಡ್ ಮಾಡಲು ಸಾಧ್ಯವಾಗುತ್ತಿಲ್ಲ.”  
- If localization strings fail to load: fallback to English with a banner: “Some content not available in your language.”

**GenAI (if Dashboard integrates any AI-generated tips):**
- If you surface AI-generated meal tips on Dashboard, they must use the same constrained GenAI prompt/system instructions defined in Section 6.4 and include the required disclaimer.

---

### 3.2 Screen 2: Kick Counter (The Utility — Safety-Critical Accuracy)

**Purpose:** Make kick counting effortless and accurate for first-time users.  
**Visual Layout (must match):**
- Large, prominent central button spanning most of the screen area: **“Tap to Count a Kick” / “ಕಿಕ್ ಎಣಿಸಲು ಟ್ಯಾಪ್ ಮಾಡಿ”** (recommended min size **96x96 dp**).  
- Below/around the button: a simple log section titled **“Today’s kicks:” / “ಇಂದಿನ ಕಿಕ್ಸ್:”** showing the current count (e.g., **“Today’s kicks: 12”**) and a timestamp list (each line: `3:14 PM – Kick #12`, `3:17 PM – Kick #13`).  
- Top-right actions (optional but recommended): **“Reset Today’s Count” / “ಇಂದಿನ ಎಣಿಕೆಯನ್ನು ಮರುಹೊಂದಿಸಿ”** (with confirmation dialog).

**Exact Copy (English / Kannada) — must be verbatim**
- **Main Button:** “Tap to Count a Kick” / “ಕಿಕ್ ಎಣಿಸಲು ಟ್ಯಾಪ್ ಮಾಡಿ”  
- **Today’s Count Label:** “Today’s kicks:” / “ಇಂದಿನ ಕಿಕ್ಸ್:”  
- **Empty Log:** “No kicks recorded yet today.” / “ಇಂದು ಯಾವುದೇ ಕಿಕ್ಸ್ ದಾಖಲಾಗಿಲ್ಲ.”  
- **Reset Button:** “Reset Today’s Count” / “ಇಂದಿನ ಎಣಿಕೆಯನ್ನು ಮರುಹೊಂದಿಸಿ”  
- **Confirm Dialog Title:** “Reset today’s kick count?” / “ಇಂದಿನ ಕಿಕ್ ಎಣಿಕೆಯನ್ನು ಮರುಹೊಂದಿಸುವುದೇ?”  
- **Confirm Dialog Confirm:** “Reset” / “ಮರುಹೊಂದಿಸಿ”  
- **Confirm Dialog Cancel:** “Cancel” / “ರದ್ದುಮಾಡಿ”

**Interaction Rules & Behavior (MUST be implemented exactly):**
- **Debouncing requirement (critical):** Ignore any additional taps within **1 second** of the last registered kick. This is a safety-critical accuracy requirement; implement it on the client and enforce server-side validation as a defense-in-depth check.  
- Each valid tap must increment the session count by **+1** and append a new `KickCountEvent` (or equivalent) with the current timestamp (device local time).  
- Counts and events must be persisted **locally first** (so the feature works offline). Immediately after successful local persistence, the app should attempt background sync to the backend (Section 6). If sync fails, the entry must remain locally with a status **`pending`** and automatically retry with backoff.  
- **Reset Today’s Count:** Must require explicit confirmation. Resetting must only affect the **current active `KickCountingSession` for today** and must not delete historical sessions unless your product explicitly designs history pruning (if you implement pruning, document it in Section 12 and ensure user awareness).  
- **Back / Done:** Navigating back to Dashboard must trigger a refresh of Dashboard’s “Today’s kick count” to reflect the updated value.

**Accessibility:**
- The main tap button must have an accessible label (“Count a kick”).  
- Log entries should be accessible (screen reader text).  
- If platform supports it, consider optional haptic feedback on successful tap (non-blocking feature, but document it if enabled).

**Error States:**
- If local storage is unavailable: show a warning: “Unable to save counts locally. Data may be lost if app is closed.” / “ಕೌಂಟ್ಸ್‌ಗಳನ್ನು ಸ್ಥಳೀಯವಾಗಿ ಉಳಿಸಲು ಸಾಧ್ಯವಾಗುತ್ತಿಲ್ಲ. ಆಪ್ ಮುಚ್ಚಿದರೆ ಡೇಟಾ ಕಳೆದುಕೊಳ್ಳಬಹುದು.”  
- If sync fails repeatedly: show a non-blocking banner: “Syncing kicks… You can continue counting offline.” / “ಕಿಕ್ಸ್‌ಗಳನ್ನು ಸಿಂಕ್ ಮಾಡಲಾಗುತ್ತಿದೆ… ನೀವು ಆಫ್‌ಲೈನ್‌ನಲ್ಲಿ ಎಣಿಸಬಹುದು.”

---

### 3.3 Screen 3: Nutrition & Health (The Guide)

**Purpose:** Provide practical, localized, pregnancy-appropriate nutrition guidance using familiar local foods, with safe, constrained GenAI explanations.  
**Visual Layout (must match):**
- Top: section title **“Nutrition & Health” / “ಪೋಷಣೆ ಮತ್ತು ಆರೋಗ್ಯ”**.  
- Optional filter/segment (recommended v1): **“Local Foods” / “ಸ್ಥಳೀಯ ಆಹಾರಗಳು”**, **“Meal Ideas” / “ಊಟದ ಯೋಜನೆಗಳು”**, **“Pregnancy Tips” / “ಗರ್ಭಾವಸ್ಥೆಯ ಸಲಹೆಗಳು”** (if you don’t implement segments in v1, still ensure these sections exist).  
- **Local Foods list:** Cards for common local foods relevant to *[Region]* (examples: **Ragi (Finger Millet)** / **ರಾಗಿ (ಮೊಸರುಗೋಲು)**, **Greens (Spinach/Amaranth)** / **ಹಸಿರು ಸೊಪ್ಪುಗಳು (ಸೊಪ್ಪು/ದಂಟು)**, **Dal (Lentils)** / **ದಾಲ್ (ಪಾಲಕ್)**, seasonal vegetables). Each card must show: food name (EN + KN), a simple icon, and a clear action: **“Why it helps?” / “ಇದು ಏಕೆ ಸಹಾಯ ಮಾಡುತ್ತದೆ?”**.  
- If you implement a “Included in today’s plate” toggle (optional v1), it should update the Dashboard Nutrition Plate summary (see Section 3.1).  
- **GenAI explanation modal/bottom sheet:** When user taps “Why it helps?”, open a modal titled **“AI Explanation” / “AI ವಿವರಣೆ”** that displays the GenAI-generated explanation in EN and KN, followed by the required disclaimer (see copy below).

**Exact Copy (English / Kannada) — must be verbatim**
- **Screen Title:** “Nutrition & Health” / “ಪೋಷಣೆ ಮತ್ತು ಆರೋಗ್ಯ”  
- **Local Foods Section Title:** “Local Foods to Consider” / “ಪರಿಗಣಿಸಬೇಕಾದ ಸ್ಥಳೀಯ ಆಹಾರಗಳು”  
- **Example Food Names:** “Ragi (Finger Millet)” / “ರಾಗಿ (ಮೊಸರುಗೋಲು)”, “Greens (Spinach/Amaranth)” / “ಹಸಿರು ಸೊಪ್ಪುಗಳು (ಸೊಪ್ಪು/ದಂಟು)”, “Dal (Lentils)” / “ದಾಲ್ (ಪಾಲಕ್)” *(adjust to local terminology)*  
- **Why it helps Button:** “Why it helps?” / “ಇದು ಏಕೆ ಸಹಾಯ ಮಾಡುತ್ತದೆ?”  
- **Meal Ideas Section Title:** “Simple Meal Ideas” / “ಸರಳ ಊಟದ ಯೋಜನೆಗಳು”  
- **GenAI Modal Title:** “AI Explanation” / “AI ವಿವರಣೆ”  
- **GenAI Disclaimer (required, both languages):**  
  “This information is for general guidance only and does not replace medical advice.” /  
  “ಈ ಮಾಹಿತಿ ಸಾಮಾನ್ಯ ಮಾರ್ಗದರ್ಶನಕ್ಕಾಗಿ ಮಾತ್ರ ಮತ್ತು ವೈದ್ಯಕೀಯ ಸಲಹೆಗೆ ಬದಲಾಗಿ ಇಲ್ಲ.”  
- **GenAI Error Fallback (if call fails):** “Explanation unavailable right now. Please check local health center resources.” / “ವಿವರಣೆಯನ್ನು ಈ ಸಮಯದಲ್ಲಿ ಪಡೆಯಲು ಸಾಧ್ಯವಾಗುತ್ತಿಲ್ಲ. ದಯವಿಟ್ಟು ಸ್ಥಳೀಯ ಆರೋಗ್ಯ ಕೇಂದ್ರ ಸಂಪನ್ಮೂಲಗಳನ್ನು ಪರಿಶೀಲಿಸಿ.”

**Interaction Rules & Behavior (must implement):**
- **GenAI integration (constrained and safety-critical):** Tapping “Why it helps?” must call your backend GenAI endpoint (Section 6) with a strict prompt/system instruction (Section 6.4). The response must include **`explanationEn`** and **`explanationKn`**, plus both disclaimer fields.  
- Keep explanations concise (target **2–4 sentences**). If the GenAI service is unavailable or times out, show the fallback message above and allow the user to retry.  
- If you implement “Included in today’s plate” toggles: toggling a food must update the Dashboard Nutrition Plate summary (Section 3.1) using today’s `NutritionLog` data (or the default template if logging v1 is not implemented).  
- **Accessibility:** Food cards must be accessible (headers/labels). The GenAI modal must be reachable via keyboard/screen reader and must clearly separate explanation text from the disclaimer.

**Edge Cases & Error Handling:**
- If a requested `foodId` is unknown: show a graceful message: “Information for this food is not available yet.” / “ಈ ಆಹಾರದ ಮಾಹಿತಿ ಇನ್ನೂ ಲಭ್ಯವಿಲ್ಲ.”  
- If language preference is missing: default to EN for explanation content but still show KN disclaimer if available.

---

### 3.4 Screen 4: Health Alerts & History (The Data — Safety-Critical)

**Purpose:** Help users track patterns over time and clearly communicate when to seek urgent maternal care.  
**Visual Layout (must match):**
- Top: title **“Health History & Alerts” / “ಆರೋಗ್ಯ ಇತಿಹಾಸ ಮತ್ತು ಎಚ್ಚರಿಕೆಗಳು”**.  
- **Summary tile:** “Today: {count} kicks recorded” / “ಇಂದು: {count} ಕಿಕ್ಸ್ ದಾಖಲಾಗಿದೆ” (reflects today’s session count).  
- **Chart/Table section:** Title **“Kicks per Hour (Last 7 Days)” / “ಕಿಕ್ ಪ್ರತಿ ಗಂಟೆ (ಕಳೆದ 7 ದಿನಗಳು)”**. Display as a simple bar chart or a table (table is acceptable for v1). If there is insufficient data, show: “Not enough data yet to show trends.” / “ಪ್ರವೃತ್ತಿಗಳನ್ನು ತೋರಿಸಲು ಇನ್ನೂ ಸಾಕಷ್ಟು ಡೇಟಾ ಇಲ್ಲ.”  
- **Primary action:** Prominent button **“Report Danger Signs” / “ಅಪಾಯದ ಲಕ್ಷಣಗಳನ್ನು ವರದಿ ಮಾಡಿ”**.  
- **Red Flag / Danger Alert banner (conditional):** When a `DangerReport` exists for the user that is **not acknowledged**, display a highly visible Red Alert at the top of this screen (and also as a modal when triggered from other screens per Section 2.2). The alert must remain visible until the user explicitly taps **“I understand, take me home” / “ನಾನು ಅರ್ಥಮಾಡಿಕೊಂಡಿದ್ದೇನೆ, ಮನೆಗೆ ಕರೆದುಕೊಂಡು ಹೋಗಿ”**.

**Exact Copy (English / Kannada) — must be verbatim**
- **Screen Title:** “Health History & Alerts” / “ಆರೋಗ್ಯ ಇತಿಹಾಸ ಮತ್ತು ಎಚ್ಚರಿಕೆಗಳು”  
- **Today Summary:** “Today: {count} kicks recorded” / “ಇಂದು: {count} ಕಿಕ್ಸ್ ದಾಖಲಾಗಿದೆ”  
- **Chart/Table Title:** “Kicks per Hour (Last 7 Days)” / “ಕಿಕ್ ಪ್ರತಿ ಗಂಟೆ (ಕಳೆದ 7 ದಿನಗಳು)”  
- **Empty Trend State:** “Not enough data yet to show trends.” / “ಪ್ರವೃತ್ತಿಗಳನ್ನು ತೋರಿಸಲು ಇನ್ನೂ ಸಾಕಷ್ಟು ಡೇಟಾ ಇಲ್ಲ.”  
- **Report Danger Signs Button:** “Report Danger Signs” / “ಅಪಾಯದ ಲಕ್ಷಣಗಳನ್ನು ವರದಿ ಮಾಡಿ”  
- **Red Alert Title:** “Possible Emergency – Seek Medical Care” / “ಸಂಭಾವ್ಯ आपातकाल – ವೈದ್ಯಕೀಯ ಆರೈಕೆಯನ್ನು ಪಡೆಯಿರಿ”  
- **Red Alert Instructions (template — MUST be replaced with local guidance):**  
  “If you have severe swelling, severe headache, vision changes, bleeding, severe belly pain, or decreased fetal movement you are concerned about, visit the nearest Primary Health Centre (PHC) immediately or contact emergency services.” /  
  “ತೀವ್ರ ಊತ, ತೀವ್ರ ತಲೆನೋವು, ದೃಷ್ಟಿ ಬದಲಾವಣೆಗಳು, ರಕ್ತಸ್ರಾವ, ತೀವ್ರ ಹೊಟ್ಟೆನೋವು, ಅಥವಾ ನೀವು ಕಳವಳಗೊಳ್ಳುವ fetal movement ಕಡಿಮೆಯಾಗಿದ್ದರೆ, nearest Primary Health Centre (PHC) ಗೆ ತಕ್ಷಣ ಭೇಟಿ ನೀಡಿ ಅಥವಾ emergency services ಗೆ ಸಂಪರ್ಕಿಸಿ.”  
- **Acknowledge Button (in Red Alert):** “I understand, take me home” / “ನಾನು ಅರ್ಥಮಾಡಿಕೊಂಡಿದ್ದೇನೆ, ಮನೆಗೆ ಕರೆದುಕೊಂಡು ಹೋಗಿ”

**Interaction Rules & Behavior (MUST be implemented exactly):**
- **Report Danger Signs action:** Tapping this button must open a simple checklist (multi-select) of danger signs. The exact list of danger signs **must be defined by you** based on *[Local Health Authority]* guidance and inserted here. The agent must **not** invent or generalize the list beyond what you provide. Upon user confirmation, the app must create a `DangerReport` record (see Section 6) and **immediately display the Red Alert banner** at the top of this screen (and as a modal when triggered from other screens per Section 2.2).  
- **Red Alert behavior (safety-critical):** The Red Alert must be **highly visible** (strong color/background, large readable text, clear icon). It must remain persistently visible until the user taps **“I understand, take me home”**, which records `acknowledged = true` and `acknowledgedAt` and navigates the user to Dashboard (Screen 1).  
- The kicks-per-hour view must aggregate data from `KickCountingSession` (and/or `KickCountEvent`) for the last 7 days. If aggregation is not possible due to insufficient data, show the empty state copy exactly.  
- **Accessibility:** The Red Alert must have strong contrast and scalable font; screen reader must announce it as an important emergency/alert. The danger sign checklist must be keyboard accessible.

**Edge Cases & Safety Requirements:**
- If network is unavailable when the user reports danger signs, the app must still attempt local persistence of the `DangerReport` with `syncStatus = pending` and sync it in the background. Do **not** block the user from seeing the Red Alert locally.  
- All wording around danger signs and escalation instructions must align strictly to *[Local Health Authority]* guidance and must include explicit direction to seek professional care (PHC / emergency services). Never imply diagnosis or self-treatment.

---

### 3.5 Screen 5: Settings / Language

**Purpose:** Let first-time users personalize language and (optionally) basic profile information.  
**Visual Layout (must match):**
- Top: title **“Settings” / “ಸೆಟ್ಟಿಂಗ್‌ಗಳು”**.  
- **Language section:** Two prominent options/buttons **“English” / “English”** and **“ಕನ್ನಡ” / “ಕನ್ನಡ”**, clearly indicating the current selection.  
- **Profile section (optional v1, recommended to include guidance text even if fields are optional):** Fields for **Name** / **ಹೆಸರು**, **Expected due date** / **ನಿರೀಕ್ಷಿತ الولಿನ ದಿನ** (optional), **Emergency contact (name & phone)** / **ತುರ್ತು ಸಂಪರ್ಕ (ಹೆಸರು ಮತ್ತು ಫೋನ್)** (optional but recommended). Include helper text explaining why these fields are helpful (e.g., personalized countdown, emergency instructions).  
- **App info:** App version, links to Privacy Policy and Terms of Service (if available).

**Exact Copy (English / Kannada) — must be verbatim**
- **Screen Title:** “Settings” / “ಸೆಟ್ಟಿಂಗ್‌ಗಳು”  
- **Language Section Title:** “Language / ಭಾಷೆ”  
- **English Option:** “English” / “English”  
- **Kannada Option:** “ಕನ್ನಡ” / “ಕನ್ನಡ”  
- **Profile Section Title (optional):** “Profile” / “ಪ್ರೊಫೈಲ್”  
- **Name Field Label:** “Name” / “ಹೆಸರು”  
- **Expected Due Date Label (optional):** “Expected due date” / “ನಿರೀಕ್ಷಿತ الولಿನ ದಿನ”  
- **Emergency Contact Label (optional):** “Emergency contact (name & phone)” / “ತುರ್ತು ಸಂಪರ್ಕ (ಹೆಸರು ಮತ್ತು ಫೋನ್)”  
- **Helper Text (example):** “Providing your expected due date helps calculate days until next check-up. Emergency contact information can assist responders if needed.” / “ನಿಮ್ಮ ನಿರೀಕ್ಷಿತ الولಿನ ದಿನವನ್ನು ಒದಗಿಸುವುದರಿಂದ ಮುಂದಿನ ತಪಾಸಣೆಯವರೆಗೆ ದಿನಗಳನ್ನು ಲೆಕ್ಕಹಾಕಲು ಸಹಾಯ ಮಾಡುತ್ತದೆ. ತುರ್ತು ಸಂಪರ್ಕ ಮಾಹಿತಿ ಅಗತ್ಯವಿದ್ದಲ್ಲಿ ಪ್ರತಿಕ್ರಿಯಿಸುವವರಿಗೆ ಸಹಾಯ ಮಾಡಬಹುದು.”  
- **Save Button (if profile is editable):** “Save” / “ಉಳಿಸಿ”  
- **App Version Label:** “App Version” / “ಆಪ್ ಆವೃತ್ತಿ”  
- **Privacy Policy Link Label (if shown):** “Privacy Policy” / “ಗೌಪ್ಯತಾ ನೀತಿ”  
- **Terms Link Label (if shown):** “Terms of Service” / “ಸೇವಾ ನಿಯಮಗಳು”

**Interaction Rules & Behavior (must implement):**
- Toggling **English / ಕನ್ನಡ** must immediately re-render **all** user-visible text in the app (i18n must be complete for EN and KN). The selected language must be persisted locally and synchronized to the backend user profile (if you have user accounts).  
- If the user edits optional profile fields (name / due date / emergency contact), validate simple formats (e.g., date format `YYYY-MM-DD`) and show clear validation messages in the selected language. Saving must persist changes locally first and then sync to backend.  
- The “Days until next check-up” on Dashboard (Screen 1) must update automatically when the user sets/changes `expectedDueDate`.

**Accessibility:**
- Language toggle must be keyboard accessible and clearly labeled.  
- Form fields must have associated labels and proper input types (date, tel) where applicable.

---

## 4️⃣ End-to-End User Workflow (Required Flows — Agent Must Implement Exactly)

### 4.1 First-Time User Flow
1. App launches → shows **Dashboard (Screen 1)** in the selected/default language (EN or KN).  
2. User taps **“Start Kick Count”** → navigates to **Kick Counter (Screen 2)** and creates/opens today’s session.  
3. User taps the large central button repeatedly to count kicks over time (debouncing enforced). Each tap is saved locally immediately and queued for background sync.  
4. User taps **Back / Done** → returns to **Dashboard (Screen 1)**, which updates “Today’s kick count.”  
5. User explores **Nutrition & Health (Screen 3)** and taps **“Why it helps?”** on a local food (e.g., Ragi) to view a concise GenAI explanation in EN and KN with the required disclaimer.  
6. User opens **Health Alerts & History (Screen 4)** to review kicks per hour (last 7 days). If the user later reports danger signs via “Report Danger Signs,” the Red Alert banner appears prominently with explicit PHC/emergency instructions and requires acknowledgment.  
7. User optionally opens **Settings (Screen 5)** to toggle language to KN/EN and (if provided) set their expected due date and emergency contact; changes apply app-wide.

### 4.2 Offline & Sync Flow (must be implemented)
- On app launch and periodically in background, the client must sync pending `KickCountEvent`s, `NutritionLog`s (if implemented), `DangerReport`s, and profile updates to the backend.  
- Server responses should handle conflicts gracefully (e.g., `409 Conflict` if a session was modified elsewhere). Define a conflict resolution strategy in code (recommended: last-write-wins with client timestamp, or merge rules) and document it in Section 7 / code comments.  
- Local storage must be encrypted at rest (platform best practice). If the platform does not provide encryption, the implementation must document the chosen encryption approach and key management (even if v1 uses a simplified scheme, document it explicitly).

---

## 5️⃣ Front-End Design Guidelines (Binding for Implementation)

- **Intuitive for first-time smartphone users:** Maximize **1–2 taps** to reach the core task (kick counting). Use progressive disclosure for advanced features (meal logging, detailed analytics).  
- **Touch targets:** Primary interactive elements **≥ 64–96 dp** where possible; all interactive targets **≥ 48x48 dp**.  
- **Typography & contrast:** Ensure WCAG 2.1 AA contrast for text and key UI elements; support scalable font sizes / dynamic type.  
- **Navigation:** Predictable back behavior (system back / top-left back). Global actions (Settings) placed consistently.  
- **Loading & error states:** Every data-fetching screen must have explicit loading, empty, and error states with localized copy.  
- **Internationalization:** All user-visible strings must come from a string resource / i18n system. No hardcoded user-facing text in UI components. English and Kannada must have **complete parity**.

---

## 6️⃣ Back-End Idea, Data Architecture & API Contract (Implementation-Ready)

*(The agent must generate server endpoints, data models, migrations, and validation logic exactly as specified below. Fill in `[Tech Stack]`, `[Database]`, and any authentication method.)*

### 6.1 High-Level Architecture (must implement)
- **Client:** *[React Native / Flutter / Swift/Kotlin / Web]* with offline-first local storage and background sync.  
- **Backend API:** *[Node.js + Express / Python FastAPI / Java Spring Boot / etc.]* exposing a REST (or GraphQL) API.  
- **Database:** *[PostgreSQL / MongoDB / etc.]* with migrations versioned in code.  
- **Storage (optional):** Object storage for assets/config (not required for v1).  
- **GenAI:** Backend proxy to a LLM/GenAI provider with strict prompt templates, rate limiting, and audit logging (no sensitive PII health data in prompts/logs beyond what is necessary).  
- **Observability:** Structured logging, error tracking, and basic monitoring/alerts (Section 10).

### 6.2 Data Models (fields, types, constraints — implement exactly)

**User / Profile**
- `userId` (UUID, primary key), `name` (string, optional), `languagePreference` (enum: `EN`, `KN`), `expectedDueDate` (date, optional), `emergencyContactName` (string, optional), `emergencyContactPhone` (string, optional), `createdAt` (timestamp), `updatedAt` (timestamp)  
- Constraints/indexes: unique `userId`; index on `updatedAt`.

**KickCountingSession**
- `sessionId` (UUID, primary key), `userId` (UUID, foreign key → User), `date` (date, YYYY-MM-DD), `count` (int, not null, default 0), `startedAt` (timestamp), `endedAt` (timestamp, optional), `source` (string enum: `mobile`, `manual_edit?` — if you allow edits), `syncStatus` (enum: `synced`, `pending`, `failed`), `lastModifiedAt` (timestamp)  
- Constraints/indexes: unique index on `(userId, date)`; index on `userId`, `date`, `syncStatus`.

**KickCountEvent** (detailed event log; recommended)
- `eventId` (UUID, primary key), `sessionId` (UUID, foreign key → KickCountingSession), `timestamp` (timestamp), `clientGeneratedAt` (timestamp)  
- Constraints/indexes: index on `sessionId`, `timestamp`.

**NutritionLog / MealEntry** (optional v1; if not implemented, still define endpoint contracts to be future-proof)
- `mealId` (UUID, primary key), `userId` (UUID, foreign key → User), `date` (date), `foods` (JSON array of food identifiers/names), `notes` (string, optional), `createdAt` (timestamp), `updatedAt` (timestamp)  
- Constraints/indexes: index on `(userId, date)`.

**LocalFoodReference** (lookup table — seed with common local foods for [Region])
- `foodId` (string, primary key), `nameEn` (string), `nameKn` (string), `category` (string), `descriptionEn` (string), `descriptionKn` (string), `iconKey` (string), `active` (boolean, default true)  
- Constraints/indexes: unique index on `foodId`.

**AlertEvent / DangerReport** (safety-critical audit trail)
- `alertId` (UUID, primary key), `userId` (UUID, foreign key → User), `reportedAt` (timestamp), `dangerSigns` (JSON array of selected danger sign codes/names as defined by you), `acknowledged` (boolean, default false), `acknowledgedAt` (timestamp, optional), `syncStatus` (enum: `synced`, `pending`, `failed`), `clientReportedAt` (timestamp)  
- Constraints/indexes: index on `userId`, `reportedAt`, `acknowledged`.

**GenAIRequestLog** (audit/logging; no sensitive PII health details)
- `logId` (UUID, primary key), `userId` (UUID, nullable), `foodId` (string, nullable), `requestedAt` (timestamp), `latencyMs` (int), `status` (string), `errorCode` (string, nullable)  
- Constraints/indexes: index on `requestedAt`, `status`.

### 6.3 API Contract (endpoints, request/response schemas — implement exactly)

All endpoints must support **JSON** request/response and appropriate HTTP status codes. Dates must use `YYYY-MM-DD`. Timestamps must use ISO 8601 (UTC or with timezone). All user-scoped endpoints must enforce ownership (user can only access their own data).

- **`GET /health`**  
  - Response: `{ "status": "ok", "version": "<app-version>" }`

- **`GET /users/me`**  
  - Response: `200 OK` with `User` object (fields as defined above).  
  - Error: `401 Unauthorized` if not authenticated.

- **`PUT /users/me`**  
  - Request body: subset of `User` fields (e.g., `name`, `languagePreference`, `expectedDueDate`, `emergencyContactName`, `emergencyContactPhone`).  
  - Validation: `languagePreference` in {`EN`, `KN`}; `expectedDueDate` must be a valid date (optional).  
  - Response: `200 OK` with updated `User`.  
  - Error: `400 Bad Request` on validation errors; `401 Unauthorized`.

- **`GET /kick-sessions?date=YYYY-MM-DD`**  
  - Response: `200 OK` with `KickCountingSession` (and optionally a list of `KickCountEvent`s for that session).  
  - Error: `401 Unauthorized`.

- **`POST /kick-sessions`**  
  - Request body: `{ "date": "YYYY-MM-DD" }`  
  - Behavior: create a new `KickCountingSession` for the given date if one does not exist.  
  - Response: `201 Created` with the created `KickCountingSession`.  
  - Error: `409 Conflict` if session already exists (client should handle by fetching existing).

- **`POST /kick-sessions/{sessionId}/events`**  
  - Request body: `{ "clientGeneratedAt": "2026-01-01T10:15:00Z" }` (client timestamp)  
  - Server behavior: validate `sessionId` belongs to authenticated user; idempotently create a `KickCountEvent` linked to the session; increment `KickCountingSession.count` atomically (transaction).  
  - Response: `201 Created` with the created `KickCountEvent` and updated `KickCountingSession.count`.  
  - Error: `400 Bad Request` if session not found/unauthorized; `409 Conflict` on concurrency if you implement optimistic locking (recommended).

- **`PUT /kick-sessions/{sessionId}`** *(optional depending on whether you allow resets/edits; if not implemented, document “Not implemented in v1”)*
  - Request body: `{ "count": 0 }`  *(or other allowed updates)*  
  - Behavior: only allow updates if explicitly designed (reset). Enforce authorization and maintain auditability.  
  - Response: `200 OK` with updated session.  
  - Error: `403 Forbidden` if not allowed.

- **`GET /nutrition/foods`**  
  - Response: `200 OK` with array of `LocalFoodReference` objects (`foodId`, `nameEn`, `nameKn`, `category`, `descriptionEn`, `descriptionKn`, `iconKey`).  
  - Error: `401 Unauthorized` (if auth required).

- **`POST /nutrition/logs`** *(optional v1; if not implemented, still define)*
  - Request body: `{ "date": "YYYY-MM-DD", "foods": ["ragi", "greens"], "notes": "optional" }`  
  - Response: `201 Created` with the created `NutritionLog`.  
  - Error: `400 Bad Request` on validation.

- **`GET /nutrition/logs?date=YYYY-MM-DD`** *(optional v1)*
  - Response: `200 OK` with `NutritionLog` (or `null`).

- **`POST /genai/explain-food`**  
  - Request body: `{ "foodId": "ragi", "languagePreference": "EN" | "KN", "regionContext": "[Region]" }`  
  - Server behavior: call the GenAI provider via a secure proxy using the system prompt + user instruction (Section 6.4). Log request (without sensitive PII health details) via `GenAIRequestLog`.  
  - Response: `200 OK` with `{ "explanationEn": "...", "explanationKn": "...", "disclaimerEn": "...", "disclaimerKn": "..." }`  
  - Error: `502 Bad Gateway` if GenAI upstream fails; `429 Too Many Requests` if rate limited.

- **`POST /alerts/danger-report`**  
  - Request body: `{ "dangerSigns": ["severe_swelling", "bleeding", "decreased_fetal_movement"], "clientReportedAt": "2026-01-01T10:20:00Z" }`  
  - Server behavior: create a `DangerReport` with `acknowledged = false`, `syncStatus = pending` (if client is offline capable), and trigger any necessary alerting/notifications as per your ops plan (optional).  
  - Response: `201 Created` with the created `DangerReport`.  
  - Error: `400 Bad Request` if `dangerSigns` is empty/invalid.

- **`PUT /alerts/{alertId}/acknowledge`**  
  - Response: `200 OK` with updated `DangerReport` (`acknowledged = true`, `acknowledgedAt` set).  
  - Error: `404 Not Found` or `403 Forbidden`.

**Sync & Concurrency (must implement):**
- Client should include `lastModifiedAt` / version tokens where applicable for `KickCountingSession`, `NutritionLog`, and `DangerReport`.  
- On `409 Conflict`, client should either (a) refetch the latest server state and re-apply the user’s change, or (b) show a non-blocking message: “Data was updated elsewhere. Please refresh.” / “ಡೇಟಾ ಬೇರೆಡೆ ನವೀಕರಿಸಲಾಗಿದೆ. ದಯವಿಟ್ಟು ರಿಫ್ರೆಶ್ ಮಾಡಿ.”

### 6.4 GenAI Integration (binding rules — must implement exactly)

**System Prompt (must be included with every GenAI call):**  
*“You are an AI assistant providing general pregnancy nutrition guidance for [Region]. Your role is to give concise, culturally appropriate, practical meal suggestions and explanations in English and Kannada. Do not provide medical diagnosis, treatment decisions, or personalized medical advice. If the user asks for diagnosis or treatment, politely state that you cannot provide medical advice and recommend consulting a qualified healthcare professional or visiting the nearest Primary Health Centre (PHC). Always include a disclaimer in both English and Kannada.”*

**Input contract (backend sends to GenAI):**
- `foodId` (string)  
- `regionContext` (string, e.g., `[Region]`)  
- `languagePreference` (enum: `EN` or `KN`)  

**Output contract (must parse and return exactly):**
```json
{
  "explanationEn": "string (2–4 sentences)",
  "explanationKn": "string (2–4 sentences in Kannada)",
  "disclaimerEn": "This information is for general guidance only and does not replace medical advice.",
  "disclaimerKn": "ಈ ಮಾಹಿತಿ ಸಾಮಾನ್ಯ ಮಾರ್ಗದರ್ಶನಕ್ಕಾಗಿ ಮಾತ್ರ ಮತ್ತು ವೈದ್ಯಕೀಯ ಸಲಹೆಗೆ ಬದಲಾಗಿ ಇಲ್ಲ."
}
```

**Safety, rate limiting, and auditing (must implement):**
- Enforce per-user rate limits (e.g., max N requests per hour) and global rate limits.  
- Do **not** include any PII beyond what is necessary (e.g., `userId` may be included in logs only if needed for abuse monitoring; avoid sending names/contacts/health identifiers in prompts).  
- Persist GenAI request logs via `GenAIRequestLog` for monitoring and troubleshooting.  
- If the GenAI provider is unavailable or returns an error, return a controlled error response that the client can show as the fallback copy specified in Section 3.3.

---

## 7️⃣ State Management, Data Flow & Conflict Resolution (Binding)

- **Dashboard (1) ↔ Kick Counter (2):** Dashboard must observe today’s `KickCountingSession.count` and refresh after returning from Screen 2.  
- **Dashboard (1) ↔ Nutrition (3):** If you implement “Included in today’s plate” toggles or `NutritionLog`, Screen 3 updates a shared state (local store + backend) that Dashboard reads to render the Nutrition Plate summary. Without v1 meal logging, Dashboard shows the default template copy exactly.  
- **Dashboard (1) ↔ Alerts & History (4):** Dashboard may show an indicator if there exists an unacknowledged `DangerReport` for the user. Screen 4 is the source of truth for kicks-per-hour trends and for creating `DangerReport`s; acknowledging a Red Alert updates app state so the banner is removed across screens.  
- **Settings (5) ↔ All Screens:** Language preference from Settings must drive i18n for all user-visible text. `expectedDueDate` (if set) must update the Dashboard countdown.  
- **Conflict resolution (implement in code):** For concurrent updates to `KickCountingSession`, `NutritionLog`, or `DangerReport`, use **last-write-wins** based on `lastModifiedAt` / `clientReportedAt` combined with server timestamp, or implement a merge strategy you document here. The client must gracefully refetch and re-render on `409 Conflict`.

---

## 8️⃣ Security, Privacy, Compliance & Safety Requirements (Non-Negotiable)

- **Data Minimization:** Collect only data necessary for app functionality (profile fields, kick counts/events, optional meal logs, optional emergency contact). Avoid collecting unnecessary health identifiers beyond what is specified.  
- **Encryption:** Encrypt sensitive local storage at rest on the client. Use TLS for all backend API communication. If you store sensitive configuration or secrets, use a secure key management approach and document it.  
- **Authentication & Authorization (recommended for v1 if multi-user/sync is required):** Implement secure auth (OAuth2 / OIDC). Enforce that users can only access their own `User`, `KickCountingSession`, `KickCountEvent`, `NutritionLog`, and `DangerReport` records.  
- **Audit Trail for Safety Events:** `DangerReport` records must be immutable (append-only) and include timestamps plus the list of reported danger signs. This audit trail is critical for safety review and must not be deletable by the client except as per your data retention policy (document retention in Section 10).  
- **Mandatory Disclaimers:** Every screen/feature that provides guidance (Nutrition & Health, GenAI explanations, Alerts) must include the exact disclaimer copy specified in Sections 3.3 and 3.4.  
- **No Prescriptive Medical Claims:** Do not use language that implies diagnosis, treatment, prediction, or that the app can replace professional care. All escalation instructions must direct users to professional care (PHC / emergency services) as defined by *[Local Health Authority]*.  
- **Logging & Monitoring:** Log backend errors, sync failures, and GenAI outcomes (without sensitive PII health details) to support reliability and safety monitoring. Implement alerts for high error rates or repeated sync failures.

---

## 9️⃣ Testing, QA & Acceptance Criteria (Must Be Automated Where Feasible)

**Unit Tests (required):**
- Kick counting debouncing logic (no double-increment within 1 second).  
- i18n: all user-visible keys present for EN and KN; fallback behavior when a translation is missing.  
- Validation logic: user profile updates (date format, language enum), danger sign report payload validation.  
- Business rules: creating a new session for today only if none exists; counting increments atomically; reset only affects today’s session (if implemented).

**Integration Tests (required):**
- End-to-end flow: create session → record kicks → background sync → fetch history → reflect on Dashboard.  
- Offline simulation: record kicks offline → kill network → verify local pending state → restore network → verify sync and state consistency.  
- GenAI explain-food endpoint: valid request returns EN/KN explanations + disclaimers; error handling when upstream GenAI is unavailable (502 + fallback message shown to user).  
- Danger report flow: create `DangerReport` → Red Alert displayed app-wide → acknowledge → alert dismissed and persisted.

**Accessibility Tests (required):**
- Automated + manual checks for WCAG 2.1 AA: contrast, touch target sizes, screen reader labels for all buttons/icons, proper heading structure, keyboard navigability for forms and modals.

**User Acceptance Criteria (UAT):**
- First-time user can complete kick counting start-to-finish in **under 60 seconds** without assistance.  
- Language toggle instantly updates all screens in EN and KN.  
- Reporting danger signs reliably displays the Red Alert and persists acknowledgment state across app restarts (where applicable).  
- App remains usable offline for core counting; syncs automatically when online.

---

## 🔟 Deployment, Release, Runbooks & Operations

- **Environments:** Development, Staging, Production (define host / cloud provider: *[AWS / GCP / Azure / etc.]*).  
- **CI/CD:** Implement pipelines that run linting, unit tests, integration tests, and build artifacts for both client and backend. Require tests to pass before merge/deploy.  
- **Database Migrations:** Use versioned migrations (e.g., Flyway/Liquibase for SQL; Mongoose migrations for MongoDB). Each release must include migration scripts and rollback plan.  
- **Release Notes:** For each release, include migration notes, API contract changes, new/removed fields, and any safety-related changes.  
- **Monitoring & Alerting:**  
  - API uptime monitoring, error rate monitoring (5xx), latency percentiles.  
  - Background sync success rate and failure rate for `KickCountEvent`, `NutritionLog`, `DangerReport`.  
  - GenAI latency and error rate; alert on sustained degradation.  
- **Data Retention & Privacy:** Document data retention periods for logs, analytics (if any), and `DangerReport` audit trails. Provide a mechanism (or process) for data deletion requests where required by policy (implement API or admin process as appropriate).  
- **Runbooks (minimum):**  
  - How to handle a production incident (triage, rollback, communication templates).  
  - How to recover from stuck pending sync (replay/repair jobs).  
  - How to rotate/renew secrets and certificates.  
  - How to update the local foods seed data / GenAI prompt templates safely.

---

## 1️⃣1️⃣ Localization & Accessibility Checklist (copy-paste; must be satisfied)

- [ ] All user-visible strings externalized (i18n), no hardcoded text in UI components.  
- [ ] English and Kannada have complete parity (all screens, all states, all error messages).  
- [ ] Date/time formatting appropriate for locale (12/24 hour, regional date formats).  
- [ ] Touch targets ≥ 48x48 dp on all interactive elements; primary CTAs ≥ 64–96 dp.  
- [ ] Color contrast meets WCAG 2.1 AA for text and key UI elements (buttons, alerts).  
- [ ] Screen reader labels present for icons, images, and icon-only buttons.  
- [ ] Forms and modals are keyboard accessible; focus order is logical.  
- [ ] Dynamic content updates (counts, alerts, charts) are announced to assistive tech where appropriate.

---

## 1️⃣2️⃣ Change Log (append only)

| Version | Date | Section(s) Changed | Change Description | Owner |
|--------|------|-------------------|-------------------|-------|
| 1.0 | *[Date]* | All | Initial comprehensive SOP creation for *[Your App Name]* | *[Name]* |

---

## 🧭 Final Step (to produce the PDF)
1. **Replace all `[bracketed]` placeholders** with your app name, region, tech stack, local health authority, and exact danger sign list + PHC/emergency instructions.  
2. Copy this entire Markdown into your preferred tool (Word, Google Docs, Notion) and export to **PDF**.  
3. If you want, share your **app name, branding, target platforms, and any existing wireframes/mockups**, and I can **polish this into a branded PDF template** (with your logo, headers/footers, and a table of contents) and even generate **starter code / project scaffolding** (data models, API route stubs, navigation structure, i18n files, and example seed data for local foods) that an AI agent can directly use to jumpstart implementation.