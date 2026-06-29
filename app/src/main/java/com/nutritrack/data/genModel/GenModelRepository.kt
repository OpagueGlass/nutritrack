package com.nutritrack.data.genModel

import com.nutritrack.BuildConfig
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.GenerateContentResponse
import com.google.ai.client.generativeai.type.content

class GenModelRepository {
    private val genModel =
        GenerativeModel(modelName = "gemini-2.5-flash", apiKey = BuildConfig.apiKey)

    suspend fun generateText(prompt: String): GenerateContentResponse {
        return genModel.generateContent(content { text(prompt) })
    }
}