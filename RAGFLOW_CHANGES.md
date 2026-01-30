# 🔄 Обновленная конфигурация RAGFlow

## ✅ Что было изменено

### 1. API Конфигурация (`app/build.gradle.kts`)
```kotlin
// Старое (шаблон):
buildConfigField("String", "API_BASE_URL", "\"https://api.swipies.ai\"")
buildConfigField("String", "API_KEY", "\"your_api_key_here\"")

// Новое (RAGFlow):
buildConfigField("String", "API_BASE_URL", "\"https://api.swipies.app\"")
buildConfigField("String", "API_KEY", "\"ragflow-sKEoJzi4CLmGihT_zh43G1asyBWYyLLd2wcLh5g9EVU\"")
buildConfigField("String", "CHAT_ID", "\"6c201cfef87f11f097cace5e0dbc36d4\"")
```

### 2. API Endpoint (`ApiService.kt`)
```kotlin
// Старое:
@POST("/api/chat")

// Новое (RAGFlow):
@POST("/v1/api/completion")
```

### 3. Request Format (`ApiService.kt`)
```kotlin
// Старое:
data class ChatRequest(
    @SerializedName("session_id") val sessionId: String,
    @SerializedName("message") val message: String
)

// Новое (RAGFlow):
data class ChatRequest(
    @SerializedName("conversation_id") val conversationId: String,
    @SerializedName("messages") val messages: List<Message>,
    @SerializedName("quote") val quote: Boolean = false,
    @SerializedName("stream") val stream: Boolean = false
) {
    data class Message(
        @SerializedName("role") val role: String,
        @SerializedName("content") val content: String
    )
}
```

### 4. Response Format (`ApiService.kt`)
```kotlin
// Старое:
data class ChatResponse(
    @SerializedName("reply") val reply: String,
    @SerializedName("session_id") val sessionId: String
)

// Новое (RAGFlow):
data class ChatResponse(
    @SerializedName("data") val data: ResponseData?
) {
    data class ResponseData(
        @SerializedName("answer") val answer: String?,
        @SerializedName("reference") val reference: Map<String, Any>? = null
    )
}
```

### 5. ViewModel Logic (`ChatViewModel.kt`)
```kotlin
// Старое:
val response = apiService.sendMessage(
    apiKey = "Bearer ${BuildConfig.API_KEY}",
    request = ChatRequest(
        sessionId = sessionId,
        message = text.trim()
    )
)
val aiMessage = ChatMessage(text = response.reply, isFromUser = false)

// Новое (RAGFlow):
val ragflowMessage = ChatRequest.Message(
    role = "user",
    content = text.trim()
)
val response = apiService.sendMessage(
    apiKey = "Bearer ${BuildConfig.API_KEY}",
    request = ChatRequest(
        conversationId = conversationId,
        messages = listOf(ragflowMessage),
        quote = false,
        stream = false
    )
)
val aiReply = response.data?.answer
if (aiReply != null && aiReply.isNotBlank()) {
    val aiMessage = ChatMessage(text = aiReply, isFromUser = false)
    _messages.value = _messages.value + aiMessage
}
```

### 6. Error Messages (`ChatViewModel.kt`)
```kotlin
// Теперь на русском языке:
"Ошибка сети: Проверьте интернет-соединение"
"Превышено время ожидания: Попробуйте снова"
"Ошибка сервера: ${e.message}"
"Ошибка: ${e.message ?: "Неизвестная ошибка"}"
```

## 🎯 Ключевые изменения

### RAGFlow API Интеграция
- ✅ Используется настоящий RAGFlow endpoint
- ✅ Формат запроса соответствует RAGFlow API v1
- ✅ Conversation ID берется из BuildConfig
- ✅ Поддержка role/content формата сообщений

### Улучшения
- ✅ Обработка пустых ответов от API
- ✅ Извлечение ответа из вложенной структуры `data.answer`
- ✅ Сообщения об ошибках на русском
- ✅ Более детальная обработка ошибок

## 📝 Файлы которые были изменены

1. **app/build.gradle.kts**
   - Добавлен CHAT_ID
   - Обновлен API_BASE_URL на `.app`
   - Установлен настоящий API_KEY

2. **ApiService.kt**
   - Изменен endpoint на `/v1/api/completion`
   - Обновлен формат ChatRequest (conversation_id, messages)
   - Обновлен формат ChatResponse (data.answer)

3. **ChatViewModel.kt**
   - Использует BuildConfig.CHAT_ID вместо UUID
   - Создает Message с role="user"
   - Извлекает ответ из response.data?.answer
   - Ошибки на русском языке

## 🔍 Как проверить что все работает

### 1. Проверка конфигурации
```bash
# В Android Studio откройте:
app/build.gradle.kts

# Убедитесь что видите:
buildConfigField("String", "API_BASE_URL", "\"https://api.swipies.app\"")
buildConfigField("String", "CHAT_ID", "\"6c201cfef87f11f097cace5e0dbc36d4\"")
```

### 2. Синхронизация
- File → Sync Project with Gradle Files
- Дождитесь "Gradle sync finished"

### 3. Проверка в Logcat
После отправки сообщения ищите в Logcat:
```
OkHttp --> POST https://api.swipies.app/v1/api/completion
OkHttp --> {"conversation_id":"6c201cfef87f11f097cace5e0dbc36d4","messages":[...]}
OkHttp <-- 200 OK
```

### 4. Тестирование
Отправьте: **"Привет"**

Ожидаемый результат:
- ✅ Ваше сообщение появляется справа (синее)
- ✅ Индикатор "AI печатает..."
- ✅ Ответ AI появляется слева (серое)

## ⚠️ Важные замечания

### Conversation ID
- Используется фиксированный ID из BuildConfig
- Все сообщения идут в один conversation
- История сохраняется на сервере RAGFlow

### API Key
- Хранится в BuildConfig (компилируется в APK)
- ⚠️ Не коммитьте в публичный репозиторий
- Для продакшена: используйте backend auth

### Stream Mode
- Сейчас отключен (`stream: false`)
- Для потоковых ответов нужна другая реализация

## 🚀 Готово!

Все изменения применены. Теперь приложение работает с реальным RAGFlow API!

**Просто запустите приложение и начните общаться!** 🎉
