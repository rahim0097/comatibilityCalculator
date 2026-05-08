package comatibility.cal

import androidx.compose.ui.graphics.Color

data class Trait(
    val id: String,
    val name: String,
    val emoji: String,
    val category: TraitCategory
)

enum class TraitCategory {
    PERSONALITY, LIFESTYLE, HABIT
}

data class CompatibilityResult(
    val percentage: Int,
    val title: String,
    val description: String,
    val color: Color,
    val relationshipType: String
)

sealed class AppTheme(val name: String) {
    object Cyberpunk : AppTheme("Cyberpunk")
    object NeonPink : AppTheme("Soft Neon")
    object Minimal : AppTheme("Minimal")
}