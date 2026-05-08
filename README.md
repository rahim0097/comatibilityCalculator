# Compatibility Matrix Calculator

A futuristic, cyberpunk-themed Android application built with Jetpack Compose that "calculates" compatibility between entities based on selected personality traits, lifestyle habits, and hobbies.

## 🚀 Features

- **Cyberpunk UI**: A high-contrast, neon-infused interface featuring `NeonPurple`, `NeonBlue`, and `NeonPink` accents.
- **Trait Selection**: A grid-based selection system where users can pick various traits like "Introvert", "Gamer", "Night Owl", etc.
- **Matrix Analysis**: An animated calculation process that results in a compatibility percentage and a unique relationship archetype.
- **Haptic Feedback**: Integrated tactile responses for a more immersive user experience.
- **Dynamic Animations**: Smooth transitions using `AnimatedVisibility` and custom `animateFloatAsState` for the compatibility meter.
- **Randomize/Reset**: Tools to quickly test different trait combinations.

## 🛠 Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Icons**: Material Symbols / Icons Extended
- **Dependency Injection**: Manual (ViewModel via `viewModel()` factory)
- **Build System**: Gradle Kotlin DSL

## 📂 Project Structure

```text
comatibility.cal/
├── ui/
│   └── theme/              # Custom colors, typography, and theme definitions
├── MainActivity.kt         # The main entry point and UI composition
├── CompatibilityViewModel.kt # Business logic and state management
└── Models.kt               # Data classes (Trait, CompatibilityResult) and Enums
```

### Core Components

- **`MainActivity.kt`**: Contains the `CompatibilityApp` composable, managing the Scaffold, TopAppBar, and various UI states.
- **`CompatibilityViewModel.kt`**: 
    - Holds the list of available traits.
    - Manages the set of selected traits.
    - Implements the `calculate()` logic which uses a hash-based seed (derived from selected traits) to ensure consistent results for the same selection.
- **`Models.kt`**:
    - `Trait`: Defines the properties of an individual trait (name, emoji, category).
    - `CompatibilityResult`: Encapsulates the output of the analysis.
    - `AppTheme`: Defines available visual styles (Cyberpunk, Neon, Minimal).

## 🧪 Logic: The "Matrix Protocol"

The compatibility is determined using a deterministic pseudo-random algorithm. By hashing the combined IDs of selected traits, the app generates a "Sync Level" that feels personalized but remains consistent for the same inputs.

## ⚠️ Disclaimer

This application is for **entertainment purposes only**. The "Compatibility Matrix" results are generated through localized pseudo-random analysis and should be interpreted as artistic expression rather than actual psychological or social scientific data.

---
*Created as a demonstration of modern Android UI/UX practices.*
