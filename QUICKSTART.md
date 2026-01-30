# ⚡ Quick Start Guide

## 🎯 Get Your App Running in 3 Steps

### Step 1: Configure API (2 minutes)

1. Open **`app/build.gradle.kts`**
2. Find the `defaultConfig` section (around line 12)
3. Update these two lines:

```kotlin
buildConfigField("String", "API_BASE_URL", "\"https://api.swipies.ai\"")
buildConfigField("String", "API_KEY", "\"your_api_key_here\"")
```

Replace with your actual Swipies AI backend URL and API key.

**Example:**
```kotlin
buildConfigField("String", "API_BASE_URL", "\"https://backend.swipies.ai\"")
buildConfigField("String", "API_KEY", "\"sk_live_abc123xyz789\"")
```

### Step 2: Sync Gradle (1 minute)

1. In Android Studio, you'll see a notification: **"Gradle files have changed"**
2. Click **"Sync Now"**
3. Wait for the sync to complete (progress bar at bottom)

### Step 3: Run the App (30 seconds)

1. Connect your Android device **OR** start an Android emulator
2. Click the green **▶️ Run** button in Android Studio
3. Wait for the app to build and install

**That's it!** Your app should now be running! 🎉

---

## 📱 What You Should See

### On Launch
- Dark-themed screen
- "Swipies AI Chat" title at top
- Empty state with chat icon 💬
- Message: "Start a conversation"
- Text input field at bottom
- Send button (paper plane icon)

### After Sending a Message
1. Type something in the input field
2. Click the send button
3. Your message appears on the right (blue bubble)
4. Loading indicator shows: "AI is typing..."
5. AI response appears on the left (gray bubble)

---

## 🔧 Troubleshooting

### Build Failed?
```
Solution:
1. Build → Clean Project
2. Build → Rebuild Project
```

### Network Error?
```
Checklist:
- Is your device/emulator connected to internet?
- Is the API_BASE_URL correct?
- Is the API_KEY valid?
- Does the URL use https:// (not http://)?
```

### App Crashes on Launch?
```
Checklist:
- Did you sync Gradle after updating build.gradle.kts?
- Is your minimum SDK API 24 or higher?
- Check logcat for error messages
```

---

## 🎯 Quick Test

Send these test messages to verify everything works:

1. **"Hello"** - Should get a greeting
2. **"What can you do?"** - Should get capabilities
3. **"Test message"** - Should get any AI response

If all three work, you're good to go! ✅

---

## 📚 Learn More

- **Complete documentation**: See `README.md`
- **Architecture details**: See `ARCHITECTURE.md`
- **Full setup guide**: See `SETUP_CHECKLIST.md`
- **API configuration**: See `API_SETUP.md`

---

## 🚀 You're All Set!

Your Swipies AI Chat app is ready to use!

Start chatting and enjoy! 💬✨
