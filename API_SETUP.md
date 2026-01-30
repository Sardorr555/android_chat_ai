# API Configuration Guide

## Quick Setup

To connect your app to the Swipies AI backend:

### Step 1: Locate the build.gradle.kts file

Navigate to: `app/build.gradle.kts`

### Step 2: Update API Configuration

Find the `defaultConfig` section and update these two lines:

```kotlin
buildConfigField("String", "API_BASE_URL", "\"https://api.swipies.ai\"")
buildConfigField("String", "API_KEY", "\"your_api_key_here\"")
```

Replace:
- `https://api.swipies.ai` with your actual Swipies AI backend URL
- `your_api_key_here` with your actual API key

### Step 3: Sync Project

In Android Studio:
1. Click "Sync Now" when prompted
2. Or go to File → Sync Project with Gradle Files

### Step 4: Build and Run

1. Connect your Android device or start an emulator
2. Click the Run button (green triangle) in Android Studio

## API Requirements

Your backend must implement the following endpoint:

### POST /api/chat

**Request Headers:**
```
Authorization: Bearer {API_KEY}
Content-Type: application/json
```

**Request Body:**
```json
{
  "session_id": "string",
  "message": "string"
}
```

**Response Body:**
```json
{
  "reply": "string",
  "session_id": "string"
}
```

**Response Status:**
- `200 OK` - Successful response
- `4xx` - Client error (bad request, unauthorized, etc.)
- `5xx` - Server error

## Testing

You can test the API connection by:

1. Running the app
2. Sending a test message like "Hello"
3. Checking logcat for network requests (filter by "OkHttp")

## Security Notes

⚠️ **Important:**

- Never commit your actual API key to version control
- For production apps, consider storing API keys more securely
- The current implementation stores the key in BuildConfig (compiled into the app)

## Troubleshooting

### "Network Error" messages:
- Verify your device/emulator has internet access
- Check that the API_BASE_URL is correct and accessible
- Ensure the URL uses `https://` (not `http://`)

### "Server Error" messages:
- Verify your API_KEY is correct
- Check backend logs for detailed error information
- Ensure the API endpoint accepts the request format shown above

### Build errors after changing configuration:
- Clean the project: Build → Clean Project
- Rebuild: Build → Rebuild Project
- Invalidate caches: File → Invalidate Caches / Restart

## Development vs Production

For different environments, you can create build variants:

```kotlin
buildTypes {
    debug {
        buildConfigField("String", "API_BASE_URL", "\"https://dev.swipies.ai\"")
        buildConfigField("String", "API_KEY", "\"dev_key_here\"")
    }
    release {
        buildConfigField("String", "API_BASE_URL", "\"https://api.swipies.ai\"")
        buildConfigField("String", "API_KEY", "\"prod_key_here\"")
    }
}
```

This allows automatic switching between development and production APIs.
