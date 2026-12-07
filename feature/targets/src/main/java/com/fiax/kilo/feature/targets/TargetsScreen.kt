package com.fiax.kilo.feature.targets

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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fiax.kilo.core.designsystem.component.KiloCard
import com.fiax.kilo.core.ui.LoadingState

@Composable
fun TargetsRoute(
    modifier: Modifier = Modifier,
    viewModel: TargetsViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    TargetsScreen(state = state, modifier = modifier)
}

@Composable
fun TargetsScreen(
    state: TargetsUiState,
    modifier: Modifier = Modifier
) {
    if (state.isLoading) {
        LoadingState(modifier = modifier)
    } else {
        Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "Nutrition Targets",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            LazyColumn {
                items(state.targets) { target ->
                    KiloCard {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = target.name, style = MaterialTheme.typography.titleMedium)
                            Text(text = "Calories: ${target.targetCalories} kcal", style = MaterialTheme.typography.bodyMedium)
                            Text(
                                text = "P: ${target.proteinGrams}g | C: ${target.carbsGrams}g | F: ${target.fatGrams}g",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}
