# Code Architecture Overview

## 🏗️ Architecture Pattern: MVVM

This app follows the **Model-View-ViewModel (MVVM)** architecture pattern with Jetpack Compose.

```
┌─────────────────────────────────────────────────────────────┐
│                        MainActivity                          │
│                    (Single Activity)                         │
└───────────────────────────┬─────────────────────────────────┘
                            │
                            │ launches
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                       ChatScreen.kt                          │
│                      (Compose UI / View)                     │
│                                                              │
│  Components:                                                 │
│  • ChatScreen() - Main container                            │
│  • ChatMessageItem() - Message bubble                       │
│  • ChatInputBar() - Input field + send button               │
│  • LoadingIndicator() - "AI is typing..."                   │
│  • EmptyState() - Initial state                             │
└───────────────────────────┬─────────────────────────────────┘
                            │
                            │ observes
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                    ChatViewModel.kt                          │
│                      (ViewModel / Logic)                     │
│                                                              │
│  State:                                                      │
│  • messages: StateFlow<List<ChatMessage>>                   │
│  • isLoading: StateFlow<Boolean>                            │
│  • error: StateFlow<String?>                                │
│  • sessionId: String (persistent)                           │
│                                                              │
│  Actions:                                                    │
│  • sendMessage(text: String)                                │
│  • clearError()                                             │
└───────────────────────────┬─────────────────────────────────┘
                            │
                            │ uses
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                      ApiService.kt                           │
│                   (Network / Repository)                     │
│                                                              │
│  Interface:                                                  │
│  • sendMessage(apiKey, request): ChatResponse               │
│                                                              │
│  Components:                                                 │
│  • Retrofit client                                          │
│  • OkHttp client                                            │
│  • Logging interceptor                                      │
│  • Gson converter                                           │
└───────────────────────────┬─────────────────────────────────┘
                            │
                            │ serializes
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                     ChatMessage.kt                           │
│                     (Data Model)                             │
│                                                              │
│  Properties:                                                 │
│  • id: String                                               │
│  • text: String                                             │
│  • isFromUser: Boolean                                      │
│  • timestamp: Long                                          │
└─────────────────────────────────────────────────────────────┘
```

## 📊 Data Flow

### Sending a Message

```
User types message
       │
       ▼
ChatScreen captures text
       │
       ▼
Calls viewModel.sendMessage(text)
       │
       ▼
ViewModel adds user message to state
       │
       ▼
ViewModel calls ApiService.sendMessage()
       │
       ▼
ApiService makes HTTP POST request
       │
       ▼
Backend processes and returns response
       │
       ▼
ViewModel receives response
       │
       ▼
ViewModel adds AI message to state
       │
       ▼
ChatScreen observes state change
       │
       ▼
UI updates with new message
```

### State Management

```
StateFlow (Hot Stream)
       │
       ├─► messages: List<ChatMessage>
       │         └─► Displayed in LazyColumn
       │
       ├─► isLoading: Boolean
       │         └─► Shows/hides loading indicator
       │
       └─► error: String?
                 └─► Displays error messages
```

## 🔄 Component Relationships

### MainActivity
- **Role**: Entry point, hosts Compose content
- **Dependencies**: ChatSwipiesAiTheme, ChatViewModel, ChatScreen
- **Lifecycle**: Survives configuration changes via ViewModel

### ChatScreen (View)
- **Role**: Renders UI, captures user input
- **Dependencies**: ChatViewModel
- **State**: Observes StateFlows using `collectAsState()`
- **Events**: Calls ViewModel methods on user actions

### ChatViewModel (ViewModel)
- **Role**: Business logic, state management
- **Dependencies**: ApiService
- **Scope**: viewModelScope (lifecycle-aware)
- **State**: Manages messages, loading, and error states
- **Thread**: Launches coroutines for async operations

### ApiService (Repository)
- **Role**: Network communication
- **Dependencies**: Retrofit, OkHttp, BuildConfig
- **Pattern**: Singleton (created once)
- **Error Handling**: Throws exceptions caught by ViewModel

### ChatMessage (Model)
- **Role**: Data representation
- **Dependencies**: None
- **Type**: Immutable data class
- **Usage**: Passed between layers

## 🌊 Async Flow

```kotlin
// User action
viewModel.sendMessage("Hello")
   │
   │ (Immediate: Main Thread)
   ▼
Add user message to _messages.value
   │
   │ (Launch coroutine: viewModelScope)
   ▼
viewModelScope.launch {
   │
   │ (Background: IO Thread)
   ▼
   val response = apiService.sendMessage(...)
   │
   │ (Switch back: Main Thread)
   ▼
   _messages.value += aiMessage
}
```

## 💾 Data Storage

**Current Implementation:**
- **In-Memory Only**: Messages stored in ViewModel's StateFlow
- **Session Lifetime**: Data cleared when app is killed
- **Session ID**: Generated once per app launch

**Future Enhancements (Not Implemented):**
- Room Database for persistent chat history
- SharedPreferences for settings
- DataStore for session management

## 🔐 Configuration

```
BuildConfig (Compile-time constants)
       │
       ├─► API_BASE_URL: String
       │         └─► Used by Retrofit
       │
       └─► API_KEY: String
                 └─► Sent in Authorization header
```

## 🎨 UI Layer

```
Material 3 Theme
       │
       ├─► Dark/Light color schemes
       ├─► Typography
       └─► Shapes
              │
              ▼
       Compose Components
              │
              ├─► TopAppBar
              ├─► LazyColumn (Message list)
              ├─► Surface (Message bubbles)
              ├─► OutlinedTextField (Input)
              └─► IconButton (Send)
```

## 🧪 Testing Points

**Unit Tests (Recommended):**
- ChatViewModel logic
- Message formatting
- Error handling

**Integration Tests (Recommended):**
- ApiService network calls
- Request/Response serialization

**UI Tests (Recommended):**
- Message sending flow
- Loading states
- Error display

## 📦 Dependency Graph

```
MainActivity
    └── ChatSwipiesAiTheme
    └── ChatViewModel
            └── ApiService
                    └── Retrofit
                    └── OkHttp
                    └── Gson
    └── ChatScreen
            └── Material3 Components
            └── Compose Runtime
```

## 🚀 Performance Considerations

**Efficient:**
- ✅ StateFlow for reactive updates
- ✅ LazyColumn for message list (virtualization)
- ✅ Coroutines for non-blocking network calls
- ✅ Single Activity (no Activity transitions)

**Potential Improvements:**
- Add message pagination for long conversations
- Implement message caching
- Add retry mechanism for failed requests
- Optimize recomposition with `remember` and `derivedStateOf`

## 📝 Code Style

**Patterns Used:**
- Dependency Injection (manual)
- Reactive State Management (StateFlow)
- Repository Pattern (ApiService)
- Single Responsibility Principle
- Separation of Concerns (MVVM)

**Kotlin Features:**
- Data classes
- Coroutines
- Extension functions
- Default parameters
- Nullable types
