package com.fiax.kilo.feature.log

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fiax.kilo.core.designsystem.component.KiloCard
import com.fiax.kilo.core.ui.LoadingState

@Composable
fun LogRoute(
    modifier: Modifier = Modifier,
    viewModel: LogViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    LogScreen(state = state, modifier = modifier)
}

@Composable
fun LogScreen(
    state: LogUiState,
    modifier: Modifier = Modifier
) {
    if (state.isLoading) {
        LoadingState(modifier = modifier)
    } else {
        Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "Food Log",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            LazyColumn {
                items(state.entries) { entry ->
                    KiloCard {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = entry.foodName, style = MaterialTheme.typography.titleMedium)
                            Text(text = "${entry.calories} kcal", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
