package com.fiax.kilo.feature.scan

import com.fiax.kilo.core.model.ScanResult
import com.fiax.kilo.core.ui.MviViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ScanViewModel @Inject constructor() : MviViewModel<ScanUiState, ScanUiIntent, ScanUiEffect>(ScanUiState()) {

    override suspend fun handleIntent(intent: ScanUiIntent) {
        when (intent) {
            is ScanUiIntent.PerformScan -> {
                updateState { copy(isScanning = true) }
                val scanResult = ScanResult(intent.barcode, "Scanned Item", 220)
                updateState { copy(isScanning = false, result = scanResult) }
            }
        }
    }
}
