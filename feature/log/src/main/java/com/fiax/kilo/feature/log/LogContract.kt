package com.fiax.kilo.feature.log

import com.fiax.kilo.core.model.LogEntry
import com.fiax.kilo.core.ui.UiEffect
import com.fiax.kilo.core.ui.UiIntent
import com.fiax.kilo.core.ui.UiState

data class LogUiState(
    val isLoading: Boolean = false,
    val entries: List<LogEntry> = emptyList()
) : UiState

sealed interface LogUiIntent : UiIntent {
    data object LoadLog : LogUiIntent
}

sealed interface LogUiEffect : UiEffect
