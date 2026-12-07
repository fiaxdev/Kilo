package com.fiax.kilo.feature.targets

import com.fiax.kilo.core.model.KiloTarget
import com.fiax.kilo.core.ui.MviViewModel

class TargetsViewModel : MviViewModel<TargetsUiState, TargetsUiIntent, TargetsUiEffect>(TargetsUiState()) {

    init {
        sendIntent(TargetsUiIntent.LoadTargets)
    }

    override suspend fun handleIntent(intent: TargetsUiIntent) {
        when (intent) {
            TargetsUiIntent.LoadTargets -> {
                updateState { copy(isLoading = true) }
                val sampleTargets = listOf(
                    KiloTarget("1", "Daily Maintenance", 2200, 160, 220, 70),
                    KiloTarget("2", "Weight Loss Goal", 1800, 150, 175, 55)
                )
                updateState { copy(isLoading = false, targets = sampleTargets) }
            }
        }
    }
}
