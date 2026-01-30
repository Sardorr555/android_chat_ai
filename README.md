# Swipies AI Chat - Android App

A simple and lightweight Android chat application for interacting with Swipies AI.

## 📱 Features

- Clean, minimal chat interface with dark theme
- Real-time AI responses from Swipies AI backend
- Message history stored in memory
- Loading indicators and error handling
- Material 3 design with dynamic colors
- Single Activity architecture

## 🧩 Architecture

### Project Structure

```
app/src/main/java/com/example/chatswipiesai/
├── MainActivity.kt         - Single Activity hosting the chat screen
├── ChatScreen.kt          - Chat UI with Jetpack Compose
├── ChatViewModel.kt       - ViewModel managing chat state and logic
├── ApiService.kt          - Retrofit API service for backend
├── ChatMessage.kt         - Data model for chat messages
└── ui/theme/              - Theme configuration
```

### Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with ViewModel
- **Networking**: Retrofit + OkHttp
- **Async**: Kotlin Coroutines + StateFlow
- **Design**: Material 3

## ⚙️ Configuration

### 1. Update API Credentials

Open `app/build.gradle.kts` and update these values:

```kotlin
buildConfigField("String", "API_BASE_URL", "\"https://your-api-url.com\"")
buildConfigField("String", "API_KEY", "\"your_actual_api_key_here\"")
```

### 2. Sync Gradle

After updating the configuration, sync your Gradle files in Android Studio.

## 🔧 API Specification

The app expects the backend API to follow this format:

### Endpoint: POST /api/chat

**Request:**
```json
{
  "session_id": "unique-session-id",
  "message": "user message"
}
```

**Response:**
```json
{
  "reply": "AI response message",
  "session_id": "same-session-id"
}
```

**Headers:**
```
Authorization: Bearer your_api_key
Content-Type: application/json
```

## 🚀 Running the App

1. Open the project in Android Studio
2. Configure API credentials (see Configuration section)
3. Sync Gradle files
4. Run on emulator or physical device (requires API 24+)

## 📦 Dependencies

Key dependencies used:

- `androidx.compose.material3` - Material 3 UI components
- `androidx.lifecycle:lifecycle-viewmodel-compose` - ViewModel integration
- `com.squareup.retrofit2:retrofit` - REST API client
- `com.squareup.okhttp3:okhttp` - HTTP client
- `org.jetbrains.kotlinx:kotlinx-coroutines-android` - Async operations

## 🎨 Design

- **Theme**: Dark theme by default with dynamic color support (Android 12+)
- **Layout**: User messages on right (blue), AI messages on left (gray)
- **Input**: Bottom text field with send button
- **States**: Loading indicator, empty state, error messages

## 🔒 Permissions

- `INTERNET` - Required for API communication

## 📝 Notes

- Session ID is generated once per app launch and persists across the session
- Chat history is stored in memory only (cleared on app restart)
- Network errors are handled gracefully with user-friendly messages
- API responses are displayed as-is without modification

## 🛠️ Troubleshooting

**Build errors:**
- Ensure you're using Kotlin 1.9+ and Gradle 8+
- Sync Gradle files after updating dependencies

**Network errors:**
- Check internet connection
- Verify API_BASE_URL is correct
- Ensure API_KEY is valid
- Check logcat for detailed error messages

**UI not showing:**
- Make sure you've enabled dark theme support
- Check Android version (minimum API 24)

## 📄 License

This project is a custom implementation for Swipies AI platform.
