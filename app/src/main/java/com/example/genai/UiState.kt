package com.example.genai

/**
 * defines four distinct states that represent the complete lifecycle of text generation
 *
 * allows for separation between state definitions in the file
 *
 */
sealed interface UiState {

    /**
     * Empty state when the screen is first shown
     * initial for the app's starting state
     */
    object Initial: UiState

    /**
     * Loading during content generation
     */
    object Loading: UiState

    /**
     * Success containing the generated output text
     */
    data class Success(val outputText: String):UiState

    /**
     * Error with appropriate error messages when generation fails
     */
    data class Error(val errorMessage: String):UiState
}