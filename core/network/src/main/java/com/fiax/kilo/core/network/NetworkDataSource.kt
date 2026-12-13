package com.fiax.kilo.core.network

import com.fiax.kilo.core.model.ScanResult
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NetworkDataSource @Inject constructor() {
    fun fetchBarcodeDetails(barcode: String): ScanResult {
        return ScanResult(barcode, "Sample Product ($barcode)", 250)
    }
}
