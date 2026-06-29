package com.nutritrack.data.fruit

import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface FruityAPIService {
    @GET("api/fruit/{fruit}")
    suspend fun getFruitInfo(@Path("fruit") fruit: String): Response<FruitInfo>

    companion object {
        private const val BASE_URL = "https://www.fruityvice.com/"
        fun create(): FruityAPIService {
            val retrofit =
                Retrofit.Builder()
                    .addConverterFactory(GsonConverterFactory.create())
                    .baseUrl(BASE_URL).build()
            return retrofit.create(FruityAPIService::class.java)
        }
    }
}