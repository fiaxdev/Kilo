package com.fiax.kilo.feature.history

import com.fiax.kilo.core.ui.UiEffect
import com.fiax.kilo.core.ui.UiIntent
import com.fiax.kilo.core.ui.UiState

data class HistoryUiState(
    val isLoading: Boolean = false,
    val historyItems: List<String> = emptyList()
) : UiState

sealed interface HistoryUiIntent : UiIntent {
    data object LoadHistory : HistoryUiIntent
}

sealed interface HistoryUiEffect : UiEffect
