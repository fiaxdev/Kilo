package com.fiax.kilo.feature.history

import com.fiax.kilo.core.ui.MviViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor() : MviViewModel<HistoryUiState, HistoryUiIntent, HistoryUiEffect>(HistoryUiState()) {

    init {
        sendIntent(HistoryUiIntent.LoadHistory)
    }

    override suspend fun handleIntent(intent: HistoryUiIntent) {
        when (intent) {
            HistoryUiIntent.LoadHistory -> {
                updateState { copy(isLoading = true) }
                val items = listOf("Yesterday - 1,950 kcal", "2 days ago - 2,100 kcal", "3 days ago - 1,880 kcal")
                updateState { copy(isLoading = false, historyItems = items) }
            }
        }
    }
}
