package com.example.chatswipiesai

import com.google.gson.annotations.SerializedName
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import java.util.concurrent.TimeUnit

/**
 * Request payload for OpenAI-compatible API
 */
data class ChatRequest(
    @SerializedName("model")
    val model: String = "default", // Usually ignored in this path but correct format
    @SerializedName("messages")
    val messages: List<Message>,
    @SerializedName("stream")
    val stream: Boolean = false
) {
    data class Message(
        @SerializedName("role")
        val role: String,
        @SerializedName("content")
        val content: String
    )
}

/**
 * Response payload for OpenAI-compatible API
 */
data class ChatResponse(
    @SerializedName("choices")
    val choices: List<Choice>?
) {
    data class Choice(
        @SerializedName("message")
        val message: ChatRequest.Message?
    )
}

/**
 * Retrofit API interface for Swipies AI (RAGFlow) backend
 */
interface ApiService {
    // RAGFlow OpenAI-compatible endpoint
    @POST("/api/v1/chats_openai/{chat_id}/chat/completions")
    suspend fun sendMessage(
        @Path("chat_id") chatId: String,
        @Header("Authorization") apiKey: String,
        @Body request: ChatRequest
    ): ChatResponse

    companion object {
        fun create(): ApiService {
            val loggingInterceptor = HttpLoggingInterceptor().apply {
                level = if (BuildConfig.DEBUG) {
                    HttpLoggingInterceptor.Level.BODY
                } else {
                    HttpLoggingInterceptor.Level.NONE
                }
            }

            val okHttpClient = OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build()

            val retrofit = Retrofit.Builder()
                .baseUrl(BuildConfig.API_BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            return retrofit.create(ApiService::class.java)
        }
    }
}
