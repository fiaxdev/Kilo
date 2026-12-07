package com.fiax.kilo.core.network

import com.fiax.kilo.core.model.ScanResult

class NetworkDataSource {
    fun fetchBarcodeDetails(barcode: String): ScanResult {
        return ScanResult(barcode, "Sample Product ($barcode)", 250)
    }
}
