package com.fiax.kilo.core.domain.repository

import com.fiax.kilo.core.model.KiloTarget
import com.fiax.kilo.core.model.LogEntry
import com.fiax.kilo.core.model.ScanResult

interface KiloRepository {
    suspend fun getTargets(): List<KiloTarget>
    suspend fun getLogEntries(): List<LogEntry>
    suspend fun scanBarcode(barcode: String): ScanResult?
}
