package com.example.chatswipiesai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel managing chat state and business logic
 */
class ChatViewModel : ViewModel() {

    private val apiService = ApiService.create()
    
    // Use CHAT_ID as the OpenAI model/path parameter
    private val conversationId: String = BuildConfig.CHAT_ID

    // Chat messages state
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    // Loading state
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // Error state
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    /**
     * Send a message to the RAGFlow AI backend
     */
    fun sendMessage(text: String) {
        if (text.isBlank()) return

        // Clear previous errors
        _error.value = null

        // Add user message to chat
        val userMessage = ChatMessage(
            text = text.trim(),
            isFromUser = true
        )
        _messages.value = _messages.value + userMessage

        // Set loading state
        _isLoading.value = true

        // Call API
        viewModelScope.launch {
            try {
                // Create OpenAI message format
                val openAiMessage = ChatRequest.Message(
                    role = "user",
                    content = text.trim()
                )

                val response = apiService.sendMessage(
                    chatId = conversationId,
                    apiKey = "Bearer ${BuildConfig.API_KEY}",
                    request = ChatRequest(
                        model = conversationId, // Usually redundant but safer
                        messages = listOf(openAiMessage),
                        stream = false
                    )
                )

                // Extract answer from OpenAI response
                val aiReply = response.choices?.firstOrNull()?.message?.content
                
                if (aiReply != null && aiReply.isNotBlank()) {
                    // Add AI response to chat
                    val aiMessage = ChatMessage(
                        text = aiReply,
                        isFromUser = false
                    )
                    _messages.value = _messages.value + aiMessage
                } else {
                    // Handle empty response
                    _error.value = "Получен пустой ответ от AI"
                    val errorMessage = ChatMessage(
                        text = "⚠️ Не удалось получить ответ",
                        isFromUser = false
                    )
                    _messages.value = _messages.value + errorMessage
                }

            } catch (e: Exception) {
                // Handle errors gracefully
                val errorMessage = when {
                    e is java.net.UnknownHostException -> "Ошибка сети: Проверьте интернет-соединение"
                    e is java.net.SocketTimeoutException -> "Превышено время ожидания: Попробуйте снова"
                    e.message?.contains("HTTP") == true -> "Ошибка сервера: ${e.message}"
                    else -> "Ошибка: ${e.message ?: "Неизвестная ошибка"}"
                }
                _error.value = errorMessage

                // Add error message to chat
                val errorChatMessage = ChatMessage(
                    text = "⚠️ $errorMessage",
                    isFromUser = false
                )
                _messages.value = _messages.value + errorChatMessage

            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Clear error state
     */
    fun clearError() {
        _error.value = null
    }
}
