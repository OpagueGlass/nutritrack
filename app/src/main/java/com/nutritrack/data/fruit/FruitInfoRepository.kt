package com.nutritrack.data.fruit

class FruitInfoRepository {
    private val apiService = FruityAPIService.create()

    suspend fun getFruitInfo(fruit: String): FruitInfo? {
        return apiService.getFruitInfo(fruit).body()
    }
}