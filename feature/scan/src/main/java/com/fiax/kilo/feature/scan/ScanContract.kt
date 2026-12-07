package com.fiax.kilo.feature.scan

import com.fiax.kilo.core.model.ScanResult
import com.fiax.kilo.core.ui.UiEffect
import com.fiax.kilo.core.ui.UiIntent
import com.fiax.kilo.core.ui.UiState

data class ScanUiState(
    val isScanning: Boolean = false,
    val result: ScanResult? = null
) : UiState

sealed interface ScanUiIntent : UiIntent {
    data class PerformScan(val barcode: String) : ScanUiIntent
}

sealed interface ScanUiEffect : UiEffect
