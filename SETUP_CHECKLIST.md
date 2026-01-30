# Project Setup Checklist

Use this checklist to ensure your Swipies AI Chat app is properly configured:

## ✅ Pre-Flight Checklist

### 1. Project Files
- [x] MainActivity.kt - Created ✓
- [x] ChatScreen.kt - Created ✓
- [x] ChatViewModel.kt - Created ✓
- [x] ApiService.kt - Created ✓
- [x] ChatMessage.kt - Created ✓
- [x] build.gradle.kts - Updated with dependencies ✓
- [x] AndroidManifest.xml - Added INTERNET permission ✓

### 2. Required Configuration (ACTION NEEDED)

- [ ] **Update API_BASE_URL** in `app/build.gradle.kts`
  - Location: Line 21
  - Current: `"https://api.swipies.ai"`
  - Change to: Your actual Swipies AI backend URL

- [ ] **Update API_KEY** in `app/build.gradle.kts`
  - Location: Line 22
  - Current: `"your_api_key_here"`
  - Change to: Your actual API key

### 3. Gradle Sync

- [ ] Open Android Studio
- [ ] Wait for indexing to complete
- [ ] Click "Sync Now" when prompted
- [ ] Wait for sync to complete successfully
- [ ] Verify no sync errors in Build tab

### 4. Testing

- [ ] Connect Android device OR start emulator
- [ ] Click Run (green triangle) in Android Studio
- [ ] Wait for app to install and launch
- [ ] Verify app opens with dark theme
- [ ] See "Start a conversation" empty state
- [ ] Try sending a test message

### 5. Troubleshooting (If Needed)

If you encounter errors:

**Build errors:**
- [ ] Clean Project: `Build → Clean Project`
- [ ] Rebuild: `Build → Rebuild Project`
- [ ] Invalidate caches: `File → Invalidate Caches / Restart`

**Network errors:**
- [ ] Check device internet connection
- [ ] Verify API URL is correct and accessible
- [ ] Check API key is valid
- [ ] Review logcat for detailed errors (filter: "OkHttp")

**UI issues:**
- [ ] Ensure minimum SDK is API 24+
- [ ] Check that Material 3 is properly imported
- [ ] Verify Compose is enabled in build.gradle.kts

## 📱 Expected Behavior

When properly configured, the app should:

1. ✅ Open with dark theme automatically
2. ✅ Show empty state with chat icon and instructions
3. ✅ Allow typing in the bottom text field
4. ✅ Enable send button when text is entered
5. ✅ Show "AI is typing..." indicator while loading
6. ✅ Display user messages on the right (blue)
7. ✅ Display AI messages on the left (gray)
8. ✅ Auto-scroll to latest messages
9. ✅ Handle errors gracefully with user-friendly messages

## 🔍 Quick Verification

Run this mental checklist after launching:

- [ ] App launches without crashes
- [ ] Dark theme is active
- [ ] Bottom input bar is visible
- [ ] Send button is visible
- [ ] Can type in the input field
- [ ] Send button enables when typing
- [ ] (After API setup) Messages send and receive responses

## 📝 Next Steps

After completing this checklist:

1. Configure your API credentials (see `API_SETUP.md`)
2. Test the chat functionality
3. Customize colors/theme if desired (see `ui/theme/Color.kt`)
4. Review the code architecture (see `README.md`)

## 🎯 All Done?

If all checkboxes are marked and the app works as expected:
- Congratulations! Your Swipies AI Chat app is ready to use! 🎉
- Consider adding additional features like:
  - Message timestamps
  - Copy message functionality
  - Clear chat history button
  - Settings screen
  - Message persistence with Room database

## 📞 Need Help?

- Check `README.md` for architecture overview
- Check `API_SETUP.md` for API configuration details
- Review Android Studio's logcat for detailed error messages
- Ensure your backend API matches the expected format
