package comatibility.cal

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import comatibility.cal.ui.theme.NeonBlue
import comatibility.cal.ui.theme.NeonPink
import comatibility.cal.ui.theme.NeonPurple
import kotlin.random.Random

class CompatibilityViewModel : ViewModel() {

    val allTraits = listOf(
        Trait("intro", "Introvert", "🏠", TraitCategory.PERSONALITY),
        Trait("extro", "Extrovert", "🎉", TraitCategory.PERSONALITY),
        Trait("night", "Night Owl", "🌙", TraitCategory.LIFESTYLE),
        Trait("fast", "Fast Replier", "⚡", TraitCategory.HABIT),
        Trait("gamer", "Gamer", "🎮", TraitCategory.LIFESTYLE),
        Trait("music", "Music Lover", "🎵", TraitCategory.LIFESTYLE),
        Trait("coffee", "Coffee Addict", "☕", TraitCategory.HABIT),
        Trait("over", "Overthinker", "🧠", TraitCategory.PERSONALITY),
        Trait("adv", "Adventurous", "🧗", TraitCategory.PERSONALITY),
        Trait("org", "Organized", "📂", TraitCategory.HABIT),
        Trait("chao", "Chaotic", "🌪️", TraitCategory.HABIT),
        Trait("rom", "Romantic", "💖", TraitCategory.PERSONALITY),
        Trait("quiet", "Quiet", "🤫", TraitCategory.PERSONALITY),
        Trait("funny", "Funny", "😂", TraitCategory.PERSONALITY)
    )

    private val _selectedTraits = mutableStateOf<Set<String>>(emptySet())
    val selectedTraits: State<Set<String>> = _selectedTraits

    private val _result = mutableStateOf<CompatibilityResult?>(null)
    val result: State<CompatibilityResult?> = _result

    private val _isAnalyzing = mutableStateOf(false)
    val isAnalyzing: State<Boolean> = _isAnalyzing

    fun toggleTrait(traitId: String) {
        if (_selectedTraits.value.contains(traitId)) {
            _selectedTraits.value -= traitId
        } else {
            _selectedTraits.value += traitId
        }
        _result.value = null // Clear result when selection changes
    }

    fun reset() {
        _selectedTraits.value = emptySet()
        _result.value = null
    }

    fun randomize() {
        val count = Random.nextInt(3, 7)
        _selectedTraits.value = allTraits.shuffled().take(count).map { it.id }.toSet()
        _result.value = null
    }

    fun calculate() {
        if (_selectedTraits.value.isEmpty()) return
        
        _isAnalyzing.value = true
        // Simulated delay for "analysis" effect is handled in UI, but here we generate data
        
        val traits = _selectedTraits.value.toList()
        val seed = traits.joinToString("").hashCode()
        val random = Random(seed)
        
        val percentage = random.nextInt(60, 100)
        
        val combinations = listOf(
            "Chaotic Soulmates" to "Your shared chaos creates a beautiful harmony. You both understand that life is too short to be organized.",
            "Midnight Thinkers" to "The world sleeps while you both thrive. Deep conversations at 3 AM are your love language.",
            "Creative Rivals" to "Your combined energy is explosive. You challenge each other to be better and more imaginative every day.",
            "Digital Nomads" to "Synchronized replies and shared gaming sessions. You're perfectly tuned to the same frequency.",
            "Cozy Comrades" to "Peace, quiet, and mutual understanding. You don't need words to feel connected.",
            "Electric Duo" to "High energy and constant excitement. There's never a dull moment when you're together."
        )
        
        val (title, description) = combinations[random.nextInt(combinations.size)]
        val color = listOf(NeonPurple, NeonBlue, NeonPink)[random.nextInt(3)]
        
        _result.value = CompatibilityResult(
            percentage = percentage,
            title = title,
            description = description,
            color = color,
            relationshipType = "Sync Level: ${if (percentage > 90) "Divine" else "High"}"
        )
        _isAnalyzing.value = false
    }
}