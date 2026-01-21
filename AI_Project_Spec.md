# Beer Conversion Calculator – Product & Dev Handoff


## Interview Decisions (v1 UX + Rules)
These decisions were confirmed in the alignment interview and are now the source of truth for v1 build.

### UX structure
- **Single-screen calculator**, inspired by the **iOS Calculator** feel (clean, simple), plus our beer-specific controls.
- Inputs (top → down):
  1) **Period** (dropdown): `Standard`, `Weekly→Year`, `Monthly→Year`
  2) **Input amount** (numeric entry, decimals allowed, **no negatives**)
  3) **Source unit** (dropdown)
  4) **Target unit** (dropdown)
- Outputs:
  - **Primary result**: one big conversion for Source → Target
  - **Secondary list**: expandable conversion list shown **directly below the primary result**
    - Shows **all units**
    - Default state: **expanded/open**
    - Stays open until the user collapses it (persist this UI state later if desired)
    - The row matching the selected **Target unit** is **highlighted** (Excel-style cue): **filled background + outline**
    - Highlight moves immediately when Target unit changes

### Defaults
- Default Period: **Standard**
- Default Source unit: **50L keg**
- Default Target unit: **Brewers Barrel (BB)**

### Period multipliers (unchanged logic)
- Standard: ×1
- Weekly→Year: ×52
- Monthly→Year: ×12

### Unit ordering in dropdowns and list (most used → least used)
Pin these first (then show the rest after, in the same dropdown without extra pages/filters):
1) Brewers Barrel (BB)
2) Hectolitre (hL)
3) Gallon (imp)
4) Litre (L)
5) Keg 50L
6) Keg 30L
7) Keg 19.5L
8) Pint (imp)
9) Case 24×330mL
10) Case 15×500mL

### Number formatting
- Use **smart decimals** (dynamic precision) with **thousands separators**.
- Very small values should show **expanded decimals** rather than rounding to 0.
- No fractional pint display (always decimal).

### Validation / edge cases
- Blank/empty input shows **0**.
- Same source & target: show identical value (no special-case message).
- No login, no backend, no analytics, no payments for v1.
- Conversion constants are static (hardcoded / file-based), not user-editable.

## 1) Goal
Create a **standard-calculator-style** mobile/web app that converts beer volumes **from any unit to any unit**, with an optional **period scaling** control:
- **Standard** – normal conversion
- **Per Week -> Year** – treat input as weekly, scale by 52
- **Per Month -> Year** – treat input as monthly, scale by 12

Logic mirrors the final Excel workbook the team uses internally.

---

## 2) Single Source of Truth (Formula)
**Value_in_Target = Amount × (L_per_Source ÷ L_per_Target) × Period_Multiplier**

Period multipliers:
- Standard → **1**
- Per Week → Year → **52**
- Per Month → Year → **12**

All conversions route through **litres**.

---

## 3) Units Catalog (from the Excel sheet)
Use this exact mapping (also provided as JSON and embedded in libs):

- Brewers Barrel (BB): **163.659157**
- Hectolitre (hL): **100.0**
- Litre (L): **1.0**
- Millilitre (mL): **0.001**
- Gallon (imp): **163.659157/36.0 ≈ 4.545532**
- Pint (imp): **163.659157/288.0 ≈ 0.568340**
- 50L Keg: **50.0**
- 30L Keg: **30.0**
- 19.5L Keg: **19.5**
- Case 24 x 330mL: **7.92**
- Case 15 x 500mL: **7.5**
- Case 12 x 330mL: **3.96**
- Case 24 x 355mL: **8.52**
- Case 24 x 250mL: **6.0**

JSON export provided: `beer-converter-npm/beer_conversion_constants.json`

---

## 4) UX – Look & Feel like the Standard Calculator
### Layout
- **Top display** (large, right-aligned): shows the **Result (in Target Unit)**
- Row 1: **Period selector** (menu: Standard / Per Week -> Year / Per Month -> Year), **Amount** input (numeric keypad)
- Row 2: **Source Unit** selector, **Target Unit** selector
- Section: **Quick Conversions** (table/list) – same input and period, but shows conversion to common targets

### Visual Design
- **Typography**: System font, large display (~36–44 pt), medium weights
- **Color**: Neutral/light background; subtle dividers; green/blue accent for result
- **Controls**: Native pickers/menus; number field with **decimal keypad**; clear and backspace affordances
- **Haptics** (mobile): Light feedback on period change and unit selection
- **Accessibility**: Dynamic Type / scalable text; sufficient contrast; VoiceOver/TalkBack labels (announce units & result)

### Interaction
- **Immediate recalculation** on any change
- **Error handling**: Unknown unit → disable calculate; invalid amount → show "–"
- **Optional**: Toggle to show **Per-Period vs Per-Year** results side-by-side

---

## 5) Public API & Modules
### JavaScript (ESM)
- Module: `@pulsr/beer-converter`
- Functions: `convert`, `quickConversions`, `periodMultiplier`
- Data: `DEFAULT_CONSTANTS`, `COMMON_TARGETS`

### iOS (Swift / SwiftUI)
- `BeerConverter.convert(amount:sourceUnit:targetUnit:period:) -> Double`
- `Period` enum with `.standard`, `.perWeek`, `.perMonth`
- `ContentView.swift` shows a calculator-like screen

### Android (Kotlin / Compose)
- `BeerConverter.convert(amount, sourceUnit, targetUnit, period)`
- Compose UI mirrors iOS layout

---

## 6) Validation / Tests
- **Node test harness** provided (`run_tests.js`):
  - 1 BB → hL = 1.636592
  - 3 BB → pints = 864
  - 5 × 50L / week → BB / year = (5×50×52)/163.659157
  - 100 L / month → hL / year = 12

Add more cases as needed.

---

## 7) Roadmap (nice-to-haves)
- UK/US system toggle (add US pint/gal, casks: firkin, kilderkin, etc.)
- Per-Quarter → Year
- History / Favourites
- Share/export conversion results
- Rounding modes (ceil to whole kegs/cases)
- i18n (labels, decimal separators)

---

## 8) Files You Can Use Directly
- **NPM module & demo**: `/mnt/data/beer-converter-npm`
  - `src/beerConverter.mjs`, `tests/run_tests.js`, `demo/index.html`, `README.md`, `package.json`
- **iOS SwiftUI sample**: `/mnt/data/ios-swiftui`
  - `BeerConverter.swift`, `ContentView.swift`
- **Android Compose sample**: `/mnt/data/android-compose`
  - `BeerConverter.kt`, `MainActivity.kt`

---

## 9) Implementation Notes
- Keep math in double precision; format at UI (2–3 dp default)
- Unknown units → user-friendly error
- Unit lists come from the JSON / embedded maps (keep in sync)
- No persistent state required; pure functions; easy to test