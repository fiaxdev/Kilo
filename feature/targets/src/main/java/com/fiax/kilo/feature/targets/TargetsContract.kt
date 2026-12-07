package com.fiax.kilo.feature.targets

import com.fiax.kilo.core.model.KiloTarget
import com.fiax.kilo.core.ui.UiEffect
import com.fiax.kilo.core.ui.UiIntent
import com.fiax.kilo.core.ui.UiState

data class TargetsUiState(
    val isLoading: Boolean = false,
    val targets: List<KiloTarget> = emptyList()
) : UiState

sealed interface TargetsUiIntent : UiIntent {
    data object LoadTargets : TargetsUiIntent
}

sealed interface TargetsUiEffect : UiEffect
