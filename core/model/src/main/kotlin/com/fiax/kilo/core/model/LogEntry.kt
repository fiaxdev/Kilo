package com.fiax.kilo.core.model

data class LogEntry(
    val id: String,
    val foodName: String,
    val calories: Int,
    val timestamp: Long
)
