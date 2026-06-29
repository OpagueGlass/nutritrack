package com.nutritrack.data.genModel

interface UIState {
    object Initial: UIState
    object Loading: UIState
    data class Success(val outputText: String): UIState
    data class Error(val errorMessage: String): UIState
}