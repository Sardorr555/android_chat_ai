package com.example.chatswipiesai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.chatswipiesai.ui.theme.ChatSwipiesAiTheme

/**
 * Main and only Activity - hosts the chat screen
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChatSwipiesAiTheme {
                val viewModel: ChatViewModel = viewModel()
                ChatScreen(viewModel = viewModel)
            }
        }
    }
}