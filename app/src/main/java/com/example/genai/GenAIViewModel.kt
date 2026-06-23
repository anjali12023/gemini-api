package com.example.genai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.genai.BuildConfig
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content


class GenAIViewModel : ViewModel() {

    /**
     * Mutable state flow to hold the current UI state
     * Initially set to 'UiState.Initial'
     */
    private val _uiState: MutableStateFlow<UiState> =
        MutableStateFlow(UiState.Initial)

    /**
     * Publicly exposed immutable state flow for observing the UI state
     */
    val uiState: StateFlow<UiState> =
        _uiState.asStateFlow()


    /**
     * Instance of the Generative Model used to generate content
     * model is initialised with a specific model name and API key
     */
    private val generativeModel = GenerativeModel(

        modelName = "gemini-3-flash-preview",
        apiKey = BuildConfig.apiKey
    )


    /**
     * Sends a prompt to the generateive AI model and updates the UI state
     * based on the response
     *
     * @param prompt The input te prompt to be sent to the gen model
     */
    fun sendPrompt(
        prompt: String
    ) {
        _uiState.value = UiState.Loading

        //launch a coroutine in the IO dispatcher to perform the API call
        viewModelScope.launch(Dispatchers.IO) {


            try {
                // Generate content using gen model
                val response = generativeModel.generateContent(
                    content {
                        text(prompt) // set input text for model
                    }
                )

                // Update the UI state with the generated content if successful
                response.text?.let { outputContent ->
                    _uiState.value = UiState.Success(outputContent)
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "")
            }
    }

}}

