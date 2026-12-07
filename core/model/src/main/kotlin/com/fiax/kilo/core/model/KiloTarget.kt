package com.fiax.kilo.core.model

data class KiloTarget(
    val id: String,
    val name: String,
    val targetCalories: Int,
    val proteinGrams: Int,
    val carbsGrams: Int,
    val fatGrams: Int
)
