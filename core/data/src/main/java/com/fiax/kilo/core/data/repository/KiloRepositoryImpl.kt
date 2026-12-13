package com.fiax.kilo.core.data.repository

import com.fiax.kilo.core.database.LocalDataSource
import com.fiax.kilo.core.domain.repository.KiloRepository
import com.fiax.kilo.core.model.KiloTarget
import com.fiax.kilo.core.model.LogEntry
import com.fiax.kilo.core.model.ScanResult
import com.fiax.kilo.core.network.NetworkDataSource
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class KiloRepositoryImpl @Inject constructor(
    private val localDataSource: LocalDataSource,
    private val networkDataSource: NetworkDataSource
) : KiloRepository {

    override suspend fun getTargets(): List<KiloTarget> {
        return localDataSource.getLocalTargets()
    }

    override suspend fun getLogEntries(): List<LogEntry> {
        return localDataSource.getLocalLogEntries()
    }

    override suspend fun scanBarcode(barcode: String): ScanResult {
        return networkDataSource.fetchBarcodeDetails(barcode)
    }
}
