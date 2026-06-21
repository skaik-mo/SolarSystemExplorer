# 🪐 Solar System Explorer

A submission for the **Chance World Cup Challenge (TCWC)** a competitive challenge for those who have participated in **The Chance** across all years.

This task was to build a **Solar System Explorer** app: an immersive, swipe-driven experience that transitions from Earth into a full planetary overview. The focus was on smooth, performant animations with **zero recompositions** during interaction, achieved through lambda-based state reading.

---

## 📱 Demo

### Full App Flow
> Swipe up from Earth to explore the solar system

https://github.com/user-attachments/assets/8a9cedd7-5f7a-4644-9041-0abb0ca026bf

---

## ✨ Features

- **Swipe-to-explore gesture** — drag up to transition from Earth view to the solar system
- **Stacked card slider** — planets stack and collapse as you scroll, with smooth layering
- **Per-planet data** — weight, day duration, temperature, and a fun fact for each planet
- **Zero recomposition animations** — all animations use `() -> Float` lambda providers to avoid triggering recomposition on every frame
- **Edge-to-edge UI** — fully immersive dark space theme with starry background
- **Animated arrow indicator** — wave-phase animation on the "Swipe up" arrows

---

## 🏗️ Project Structure

```
com.skaik_mo.tcwc_2/
├── MainActivity.kt
├── ui/
│   ├── screen/
│   │   └── SolarSystemScreen.kt
│   ├── components/
│   │   ├── StarryUniverseBackground.kt
│   │   ├── EarthView.kt
│   │   ├── header/
│   │   │   ├── StartHeaderView.kt
│   │   │   ├── EndHeaderView.kt
│   │   │   └── TransitionHeader.kt
│   │   ├── indicator/
│   │   │   ├── ExploreIndicator.kt
│   │   │   └── ArrowIndicator.kt
│   │   └── card/
│   │       ├── CardSlider.kt
│   │       ├── PlanetCard.kt
│   │       ├── PlanetCardHeader.kt
│   │       ├── PlanetInfoGrid.kt
│   │       ├── InfoCell.kt
│   │       └── TemperatureText.kt
│   └── theme/
│       └── AppColors.kt
│       └── AppFonts

https://github.com/user-attachments/assets/d56388a1-debe-4d25-8695-cbe516f808f4

.kt
├── model/
│   ├── Planet.kt
│   └── WeightRange.kt
├── data/
│   └── MockPlanets.kt
└── util/
    ├── CardSliderMetrics.kt
    ├── ScaleUtils.kt
    ├── GestureUtils.kt
    ├── AnimationUtils.kt
    └── DrawModifiers.kt
```

---

## 🛠️ Tech Stack

| | |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose |
| Animation | `Animatable`, `graphicsLayer`, `infiniteRepeatable` |
| Scroll | `rememberScrollState` + `NestedScrollConnection` |
| Gestures | `detectDragGestures` + `pointerInput` |
| Fonts | Rubik, Lily Script One |

---

## 📄 License

```
MIT License — feel free to use, modify, and distribute.
```
