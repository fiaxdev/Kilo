package com.fiax.kilo.core.database

import com.fiax.kilo.core.model.KiloTarget
import com.fiax.kilo.core.model.LogEntry
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalDataSource @Inject constructor() {
    fun getLocalTargets(): List<KiloTarget> = listOf(
        KiloTarget("1", "Daily Goal", 2000, 150, 200, 65)
    )

    fun getLocalLogEntries(): List<LogEntry> = listOf(
        LogEntry("1", "Oatmeal", 350, System.currentTimeMillis())
    )
}
