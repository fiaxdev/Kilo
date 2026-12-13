package com.fiax.kilo.feature.log

import com.fiax.kilo.core.model.LogEntry
import com.fiax.kilo.core.ui.MviViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LogViewModel @Inject constructor() : MviViewModel<LogUiState, LogUiIntent, LogUiEffect>(LogUiState()) {

    init {
        sendIntent(LogUiIntent.LoadLog)
    }

    override suspend fun handleIntent(intent: LogUiIntent) {
        when (intent) {
            LogUiIntent.LoadLog -> {
                updateState { copy(isLoading = true) }
                val dummyEntries = listOf(
                    LogEntry("1", "Oatmeal with berries", 350, System.currentTimeMillis()),
                    LogEntry("2", "Grilled Chicken Salad", 450, System.currentTimeMillis())
                )
                updateState { copy(isLoading = false, entries = dummyEntries) }
            }
        }
    }
}
