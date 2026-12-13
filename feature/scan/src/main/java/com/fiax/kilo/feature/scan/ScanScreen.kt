package com.fiax.kilo.feature.scan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
fun ScanRoute(
    modifier: Modifier = Modifier,
    viewModel: ScanViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    ScanScreen(
        state = state,
        onScanClicked = { viewModel.sendIntent(ScanUiIntent.PerformScan("123456789")) },
        modifier = modifier
    )
}

@Composable
fun ScanScreen(
    state: ScanUiState,
    onScanClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (state.isScanning) {
        LoadingState(modifier = modifier)
    } else {
        Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "Barcode Scanner",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Button(onClick = onScanClicked, modifier = Modifier.padding(bottom = 16.dp)) {
                Text("Simulate Barcode Scan")
            }
            state.result?.let { result ->
                KiloCard {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Product: ${result.productName}", style = MaterialTheme.typography.titleMedium)
                        Text(text = "Barcode: ${result.barcode}", style = MaterialTheme.typography.bodyMedium)
                        Text(text = "${result.caloriesPer100g} kcal / 100g", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
