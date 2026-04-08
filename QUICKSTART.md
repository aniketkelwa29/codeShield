# CodeShield - Quick Start Guide

## For First-Time Users (Elderly Users)

### Step 1: Install CodeShield
1. Download from Play Store or accept APK file
2. Tap "Install"
3. Open the app

### Step 2: Enable Protection
1. Read "CodeShield" title
2. Tap the large **BLUE BUTTON** that says "Enable Protection"
3. Wait for it to change color
4. The status above will change to **"Protection is ON"** (shown in GREEN)

### Step 3: Receive a Call
When someone calls you:
1. A new screen appears asking: "Enable protection for this call?"
2. Tap **[YES]** to protect this call (blue button)
3. Tap **[NO]** to skip (gray button)

### Step 4: During the Call
1. You see "Listening..." on screen
2. The app shows what's being said
3. Important words like "OTP" or "Bank Details" appear in **RED**
4. Just keep talking normally

### Step 5: If a Warning Appears
If you see a **RED SCREEN** with **"SCAM ALERT"**:
1. **DO NOT** share any passwords, bank details, or OTP codes
2. Tap the **WHITE BUTTON** labeled "End Call" to hang up immediately
3. Or tap **"Ignore"** to continue (use only if you're sure it's safe)

### That's It!
The app works automatically. You don't need to do anything else.

---

## For Developers (Technical Setup)

### Prerequisites
- Android Studio 2023.1+
- JDK 11 or higher
- Android SDK 24+ (API Level 24)
- Minimum 2GB RAM available

### Quick Setup (5 minutes)

```bash
# 1. Clone repository
cd /Users/aniketkelwa/Documents/GitHub/codeShield

# 2. Open in Android Studio
# File → Open → select this folder

# 3. Sync Gradle (automatic)
# Wait for "Gradle sync completed"

# 4. Create virtual device (if needed)
# Tools → Device Manager → + Create Virtual Device
# Select Pixel 5, API 34

# 5. Run app
# Click green Run button or press Shift+F10
```

### Build Commands

```bash
# Build debug APK
./gradlew assembleDebug

# Run tests
./gradlew test

# Build release APK
./gradlew assembleRelease

# Clean build
./gradlew clean build

# Check for issues
./gradlew lint
```

---

## Project Structure at a Glance

```
Source Code:
├── MainActivity.kt ..................... Home screen
├── engine/
│   └── ScamDetectionEngine.kt .......... Keyword detection
├── service/
│   ├── CallDetectionService.kt ........ Call monitoring
│   └── TranscriptionService.kt ........ Speech-to-text
├── ui/
│   ├── CallDetectionActivity.kt ....... Call popup
│   ├── CallMonitoringActivity.kt ...... Listening screen
│   └── ScamAlertActivity.kt ........... Red alert screen
└── util/
    ├── PreferencesManager.kt .......... Settings storage
    ├── Logger.kt ....................... Debug logging
    └── TextFormatting.kt ............... Text styling

Resources:
├── layout/ ............................ XML UI layouts
└── values/
    ├── colors.xml ..................... Color definitions
    ├── strings.xml .................... Text strings
    └── styles.xml ..................... Style themes
```

---

## Key Files to Know

| File | Purpose | When to Edit |
|------|---------|--------------|
| MainActivity.kt | Home screen | Change main UI |
| ScamDetectionEngine.kt | Keyword detection | Add scam keywords |
| colors.xml | App colors | Change button/alert colors |
| strings.xml | App text | Change button labels |
| AndroidManifest.xml | Permissions | Add app features |
| activity_scam_alert.xml | Alert layout | Change warning screen |

---

## Common Development Tasks

### Add a New Scam Keyword
1. Open: `ScamDetectionEngine.kt`
2. Find: `private val suspiciousKeywords = listOf(`
3. Add: `"your_keyword",`
4. Save and rebuild

### Change Button Color
1. Open: `colors.xml`
2. Find: `<color name="primary_blue">#0066FF</color>`
3. Change hex code to new color
4. Save and rebuild

### Increase Font Size (for accessibility)
1. Open: `activity_main.xml` (or relevant layout file)
2. Find: `android:textSize="28sp"`
3. Change to larger size: `android:textSize="36sp"`
4. Repeat for other layouts
5. Save and rebuild

### Add Debug Output
1. Open: Any Activity or Service
2. Add: `Logger.d("Your message here")`
3. Run app and check logcat
4. View in: Android Studio → Logcat tab

---

## Debugging

### View App Logs
```bash
# Show all app logs
adb logcat | grep CodeShield

# Show with timestamps
adb logcat -v time | grep CodeShield

# Save to file
adb logcat > app.log
```

### Set Breakpoints
1. Click line number in code editor
2. Red circle appears
3. Run app in debug mode (Shift+F9)
4. App pauses at breakpoint
5. Inspect variables in Variables pane

### Check Device State
```bash
# List running processes
adb shell ps | grep codeshield

# Check SharedPreferences
adb shell
run-as com.codeshield
cat /data/data/com.codeshield/shared_prefs/CodeShield.xml
exit
```

---

## Testing Checklist

### Before Publishing
- [ ] App launches without crashes
- [ ] Button taps work (all buttons)
- [ ] Colors display correctly
- [ ] Text is readable
- [ ] No permission dialogs on startup
- [ ] Protection toggle works
- [ ] Call detection popup appears
- [ ] Monitoring screen shows text
- [ ] Alert screen triggers correctly
- [ ] Vibration feels like pattern
- [ ] End Call button works
- [ ] Restart device - protection still enabled
- [ ] Tested with 20+ scam keywords
- [ ] Tested on Android 7, 10, 12, 14

### With Real Users
- [ ] Test with elderly people (age 60+)
- [ ] Verify they can find all buttons
- [ ] Ensure they understand warnings
- [ ] Check text is large enough
- [ ] Monitor for any confusion

---

## Troubleshooting Quick Ref

| Problem | Cause | Fix |
|---------|-------|-----|
| App crashes on start | Missing permissions | Accept all permission prompts |
| Buttons not working | Touch issue | Increase button size in XML |
| Text too small | Font size low | Change android:textSize to higher value |
| No call detection | Service not running | Enable protection again |
| No alert sound | Silent mode | Check device volume settings |
| Gradle sync fails | Network issue | Check internet, delete .gradle folder |

---

## Resources

- [Android Developer Guide](https://developer.android.com/)
- [Kotlin Docs](https://kotlinlang.org/docs/)
- [Material Design](https://material.io/design/)
- [Accessibility Guide](https://developer.android.com/guide/accessibility)

---

## Next Steps

1. ✅ **Install & Run**: Get app running on emulator
2. 📝 **Read SETUP_GUIDE.md**: Full setup instructions
3. 🏗️ **Read ARCHITECTURE.md**: Understand code structure
4. ✏️ **Make changes**: Start with color or text customizations
5. 🧪 **Test**: Follow TESTING_GUIDE.md
6. 🚀 **Deploy**: Follow release checklist

---

## Quick Links

- **Main Documentation**: [README.md](README.md)
- **Setup Instructions**: [SETUP_GUIDE.md](SETUP_GUIDE.md)
- **Architecture Details**: [ARCHITECTURE.md](ARCHITECTURE.md)
- **Testing Guide**: [TESTING_GUIDE.md](TESTING_GUIDE.md)
- **Source Code**: `app/src/main/java/com/codeshield/`

---

**No prior app development experience needed!** Start with small changes and gradually explore the codebase.

Questions? Check SETUP_GUIDE.md or ARCHITECTURE.md for detailed explanations.
