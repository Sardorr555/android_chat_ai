package com.example.chatswipiesai

/**
 * Represents a single chat message
 * @param id Unique identifier for the message
 * @param text Content of the message
 * @param isFromUser True if message is from user, false if from AI
 * @param timestamp Time when message was created
 */
data class ChatMessage(
    val id: String = java.util.UUID.randomUUID().toString(),
    val text: String,
    val isFromUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
