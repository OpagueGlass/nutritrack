package com.nutritrack.data.fruit

data class FruitInfo(
    val family: String,
    val nutritions: Nutrition
)

data class Nutrition(
    val calories: Float,
    val fat: Float,
    val sugar: Float,
    val carbohydrates: Float,
    val protein: Float
)