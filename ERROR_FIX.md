# 🔄 Переход на OpenAI формат для Swipies/RAGFlow

В логах была ошибка **404 Not Found** для эндпоинта `/v1/conversation/.../completion`. Это значит, что сервер использует другую структуру.

По документации RAGFlow, для интеграции чат-ботов с `chat_id` лучше всего использовать **OpenAI-compatible endpoint**:
`/api/v1/chats_openai/{chat_id}/chat/completions`

## ✅ Что было изменено

### 1. ApiService.kt
- Изменен endpoint путь на: `/api/v1/chats_openai/{chat_id}/chat/completions`
- Обновлена структура запроса на OpenAI формат (`model`, `messages`)
- Обновлена структура ответа на OpenAI формат (`choices[0].message.content`)

### 2. ChatViewModel.kt
- Обновлена логика вызова API
- Теперь ответ считывается из `response.choices` вместо `response.data`

## 🚀 ЧТО ДЕЛАТЬ (Пошагово)

### 1. Sync & Rebuild (ОБЯЗАТЕЛЬНО)
Так как код API сильно изменился, нужно пересобрать проект начисто:

1. `File → Sync Project with Gradle Files`
2. `Build → Clean Project` (важно!)
3. `Build → Rebuild Project`
4. Дождитесь "BUILD SUCCESSFUL"

### 2. Запуск
1. Нажмите **▶️ Run**
2. Дождитесь установки

### 3. Тест
1. Напишите: **"Привет"**
2. Отправьте сообщение
3. Смотрите Logcat

## 🔍 Что ожидать в Logcat

Теперь запрос должен выглядеть как OpenAI запрос:

```
--> POST https://api.swipies.app/api/v1/chats_openai/6c201cfef87f11f097cace5e0dbc36d4/chat/completions
--> {"messages":[{"role":"user","content":"Привет"}],"model":"6c20...","stream":false}
<-- 200 OK
<-- {"choices":[{"message":{"role":"assistant","content":"Ответ AI"}}]}
```

Если опять будет **404**, значит у `api.swipies.app` совсем другая структура, и нам придется искать еще варианты (но этот вариант самый надежный для RAGFlow).

**Попробуйте!** 🤞
