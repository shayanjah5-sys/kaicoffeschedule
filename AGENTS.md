# AGENTS.md — Kai Coffee Co. (`kai-coffee-skaj-`)

This file provides repository context, design rules, and scheduling constraints for developers and AI coding agents working on the Kai Coffee Co. scheduling frontend and its Kotlin Multiplatform (`Skaj`) integration.

## 1. Project Overview
- **Primary Deliverable (`index.html`):** Standalone RTL Persian web application for Kai Coffee Co. shift scheduling (Staff, Manager, and Developer panels).
- **KMP Integration Target:** Designed to serve as the Compose Multiplatform UI layer (`org.example.project.ui.kai`) on top of the `AmirrezaHakam/Skaj` shared domain and ViewModels (`AuthViewModel`, `StaffScheduleViewModel`, `ManagerScheduleViewModel`, `BranchScheduleSolver`).

## 2. Core Design System (Strict)
- **Direction & Font:** Always `RTL` (Persian) using `Vazirmatn`.
- **Palette:** Olive `#43533F`, Cream `#F4EFE6`, Espresso `#3B2B20`, Morning `#FFF8EB`, Night `#ECEFF4`, Draft `#F6E6B4`.

## 3. Domain & Validation Rules
1. **Mandatory Off Days:** Every staff member must select at least **1 Off day** per week.
2. **2-Day Off Manager Approval:** Selecting **2 or more Off days** requires explicit manager approval. Rejecting it automatically unlocks the staff member's weekly schedule.
3. **Middle Shift Rule:** Minimum **1 Middle shift** per week, **except** staff rated **4 or 5 stars** (morning or night).
4. **Daily Shift Minimum:** Selecting **1 shift** (or "آزاد") on a working day is sufficient.
5. **5-Star Rating Scale:** `1..5` Morning, `1..5` Night, `0..5` Baker.
6. **Weekend Lock:** Thursday and Friday default to locked "آزاد" unless approved university schedule exists.
7. **Dual-Entry Integration (`Skaj`):** Keep all Kai UI code isolated under `shared/src/commonMain/kotlin/org/example/project/ui/kai/` with `KaiPortalConfig.showKaiCoffeeEntry` boolean control.
