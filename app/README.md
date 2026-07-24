# Predict & Win – Screen

A single Android screen (Kotlin, XML + Material Components) built for the 'Predict & Win' feature.
All data shown is static/mock — no API integration.

## Features implemented
- Current gold price (static)
- 7-Day Challenge card with progress (Day 3 of 7)
- Correct / Wrong / Current Streak values
- Rewards list (3 → 1 Feather, 5 → ₹50 Digital Gold, 7 → ₹500 Digital Gold)
- Community Sentiment — Bullish vs Bearish progress bars
- UP / DOWN prediction toggle (only one selectable at a time, via `MaterialButtonToggleGroup`)
- 'Predict & Invest ₹50' CTA — disabled until a prediction is selected
- Success bottom sheet on submit, showing the chosen prediction

## Setup instructions

1. Open **Android Studio** (Giraffe or newer recommended).
2. `File → New → New Project → Empty Views Activity`
    - Name: `PredictWin`
    - Language: **Kotlin**
    - Minimum SDK: **API 24**
3. Replace the generated `res/layout/activity_main.xml` with the `activity_main.xml` from this repo.
4. Create a new layout file `res/layout/bottom_sheet_success.xml` and paste the contents from this repo.
5. Replace the generated `MainActivity.kt` with the `MainActivity.kt` from this repo.
6. Make sure `app/build.gradle` includes the Material Components dependency (added by default in new projects):
   ```gradle
   implementation("com.google.android.material:material:1.12.0")
   ```
7. Sync Gradle, then click **Run ▶** to launch on an emulator or a connected device.

## Project structure
```
app/src/main/java/com/example/predictwin/MainActivity.kt
app/src/main/res/layout/activity_main.xml
app/src/main/res/layout/bottom_sheet_success.xml
```

## Notes on architecture
- Uses **View Binding** (no `findViewById`) for null-safety and cleaner code.
- State is kept minimal and explicit: a single `selectedPrediction` field drives both the toggle UI
  and the enabled/disabled state of the CTA button.
- `MaterialButtonToggleGroup` with `app:singleSelection="true"` natively guarantees only one of
  UP/DOWN can be active — no manual bookkeeping needed.
- Layout uses `NestedScrollView` + `MaterialCardView` sections so the screen stays responsive
  across different device heights.