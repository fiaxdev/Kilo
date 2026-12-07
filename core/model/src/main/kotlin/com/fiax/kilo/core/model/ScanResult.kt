package com.fiax.kilo.core.model

data class ScanResult(
    val barcode: String,
    val productName: String,
    val caloriesPer100g: Int
)
