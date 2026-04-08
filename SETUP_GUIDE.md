# CodeShield - Complete Setup & Implementation Guide

## Quick Start

### 1. Prerequisites
Before developing CodeShield, ensure you have:
- **Android Studio** (latest version): Download from [developer.android.com](https://developer.android.com/studio)
- **Android SDK 34** (target version) and SDK 25 (minimum version)
- **Kotlin 1.9.20+** (included with Android Studio)
- **Gradle 8.0+** (included with Android Studio)
- **A virtual device or physical Android device** (API 25+)

### 2. Project Setup in Android Studio

#### Step A: Import Project
1. Open Android Studio
2. Click **File → Open**
3. Navigate to `/Users/aniketkelwa/Documents/GitHub/codeShield`
4. Android Studio will auto-detect and configure the project

#### Step B: Sync Gradle
1. Android Studio will prompt to sync Gradle files
2. Click **Sync Now**
3. Wait for dependencies to download (first time may take 2-3 minutes)

#### Step C: Create Virtual Device (Optional)
1. **Tools → Device Manager**
2. Click **+ Create Virtual Device**
3. Select **Pixel 5** or similar phone
4. Choose **API 34** system image
5. Finish and launch the device

### 3. Build & Run

#### Debug Build
```bash
cd /Users/aniketkelwa/Documents/GitHub/codeShield
./gradlew build
```

#### Run on Emulator/Device
```bash
# Build and run
./gradlew installDebug

# Or via Android Studio: Run → Run 'app'
```

## Architecture Overview

### Package Structure
```
com.codeshield/
├── MainActivity.kt                    # Entry point, home screen
├── engine/
│   └── ScamDetectionEngine.kt         # Scam pattern detection
├── manager/
│   └── AlertManager.kt                # Vibration & sound alerts
├── service/
│   ├── CallDetectionService.kt        # Phone call monitoring
│   └── TranscriptionService.kt        # Speech-to-text
├── ui/
│   ├── CallDetectionActivity.kt       # Incoming call popup
│   ├── CallMonitoringActivity.kt      # Live call monitoring
│   └── ScamAlertActivity.kt           # Scam alert screen
└── util/
    ├── PreferencesManager.kt          # SharedPreferences helper
    ├── Logger.kt                       # Logging utility
    └── TextFormatting.kt              # Text styling helpers
```

### Activity Flow Diagram

```
MainActivity (Home)
    ↓ (User taps Enable)
CallDetectionService starts
    ↓ (Incoming call detected)
CallDetectionActivity (Overlay: Yes/No?)
    ↓ (User taps Yes)
CallMonitoringActivity (Listening... + Transcription)
    ↓ (Suspicious keyword detected)
ScamAlertActivity (Red Alert Screen)
```

## Implementation Details

### 1. Permissions System

#### AndroidManifest.xml Permissions
```xml
<uses-permission android:name="android.permission.READ_PHONE_STATE" />
<uses-permission android:name="android.permission.READ_CALL_LOG" />
<uses-permission android:name="android.permission.RECORD_AUDIO" />
<uses-permission android:name="android.permission.VIBRATE" />
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
```

#### Runtime Permissions (Android 6+)
Implemented in `MainActivity.requestRequiredPermissions()`:
- Requests user permission at runtime
- Handles permission denial gracefully
- Works across Android 6.0 to 14

### 2. Call Detection System

#### CallDetectionService.kt
- Uses `TelephonyManager` to monitor call state
- Dual implementation:
  - **Android 12+**: Uses `TelephonyCallback` API
  - **Android 6-11**: Uses deprecated `PhoneStateListener`
- Starts `CallDetectionActivity` overlay on incoming call

#### Phone States Monitored
- `CALL_STATE_RINGING`: Incoming call - show overlay
- `CALL_STATE_OFFHOOK`: Call in progress - continue monitoring
- `CALL_STATE_IDLE`: Call ended - clean up

### 3. Transcription & Detection

#### TranscriptionService.kt
- Uses Android's `SpeechRecognizer` class
- Only processes audio locally (no cloud required)
- Sends transcribed text to `ScamDetectionEngine`
- Broadcasts suspicious content via Intent

#### ScamDetectionEngine.kt
- Three severity levels:
  - **CRITICAL**: OTP, PIN, Password mentioned
  - **HIGH**: Multiple suspicious keywords
  - **MEDIUM**: Single suspicious keyword
- Returns `SuspiciousContent` data class with details

### 4. Alert System

#### AlertManager.kt
Three alert methods:
1. **Vibration**: Pattern-based vibration (500ms pulses)
2. **Sound**: Audio alert using system notification sound
3. **Combined**: Both vibration and sound simultaneously

#### Vibration Patterns
```kotlin
// Pattern: [delay, vibrate, delay, vibrate, ...]
longArrayOf(0, 500, 200, 500, 200, 500)
```

### 5. UI/UX Implementation

#### Design System
- **Primary Color**: `#0066FF` (Blue) - for normal interactive elements
- **Alert Color**: `#FF0000` (Red) - for warnings and dangerous actions
- **Font Sizes**: 28sp+ for main text, 20sp+ for secondary text
- **Button Heights**: 80-100dp minimum for easy tapping

#### Accessibility Features
- High contrast colors for visibility
- Large touch targets for motor accessibility
- Simple language for cognitive accessibility
- Color + text for indicators (not just color)

### 6. State Management

#### SharedPreferences
Located in `MainActivity` and `PreferencesManager`:
```kotlin
sharedPreferences = getSharedPreferences("CodeShield", MODE_PRIVATE)
```

Key values stored:
- `protection_enabled`: Boolean - Whether protection is active
- `last_alert_time`: Long - Timestamp of last alert (debouncing)
- `font_size_multiplier`: Float - Accessibility setting
- `alert_sound_enabled`: Boolean - User preference
- `vibration_enabled`: Boolean - User preference

## Common Tasks

### Task 1: Add New Suspicious Keyword
**File**: [ScamDetectionEngine.kt](app/src/main/java/com/codeshield/engine/ScamDetectionEngine.kt)

```kotlin
private val suspiciousKeywords = listOf(
    // ... existing keywords ...
    "your_new_keyword",  // Add here
)
```

### Task 2: Customize Alert Sound
**File**: [AlertManager.kt](app/src/main/java/com/codeshield/manager/AlertManager.kt)

```kotlin
fun triggerAlertSound() {
    try {
        val soundUri = android.net.Uri.parse("your_custom_sound_uri")
        // ... rest of implementation
    }
}
```

### Task 3: Change Alert Colors
**File**: [colors.xml](app/src/main/res/values/colors.xml)

```xml
<color name="alert_red">#FF0000</color>  <!-- Change hex code -->
```

**File**: [styles.xml](app/src/main/res/values/styles.xml)

```xml
<item name="colorAccent">#FF0000</item>  <!-- Change hex code -->
```

### Task 4: Increase Font Sizes for Elderly Users
**File**: [activity_main.xml](app/src/main/res/layout/activity_main.xml)

```xml
<TextView
    android:textSize="48sp"  <!-- Increase from 28sp to 48sp -->
    ... />
```

### Task 5: Add New Activity
1. Create new Activity class in `ui/` package
2. Create corresponding layout in `res/layout/`
3. Register in `AndroidManifest.xml`
4. Add navigation intent from the Activity that precedes it

## Testing Guide

### Unit Testing
```bash
./gradlew test
```

Test cases for:
- `ScamDetectionEngine.detectSuspiciousContent()`
- `TextFormatting.highlightKeywords()`
- `PreferencesManager` get/set operations

### Integration Testing
```bash
./gradlew connectedAndroidTest
```

Test flows:
- Permission request and grant
- Call detection popup display
- Navigation between activities

### Manual Testing Scenarios

#### Scenario 1: Basic Protection Toggle
1. Launch app
2. Tap "Enable Protection" button
3. Verify status changes to "Protection is ON" (green)
4. Tap "Disable Protection"
5. Verify status changes to "Protection is OFF" (red)

#### Scenario 2: Call Detection
1. Ensure protection is enabled
2. Make an incoming call (use second device or call yourself)
3. Verify overlay popup appears with Yes/No buttons
4. Tap Yes to proceed to monitoring screen

#### Scenario 3: Scam Detection
1. Proceed to monitoring screen (or open manually)
2. Simulate conversation with keywords like "OTP" or "bank details"
3. Verify keywords are highlighted in red
4. Verify alert screen appears with red background
5. Verify alert sound and vibration trigger

#### Scenario 4: End Call
1. On alert screen or monitoring screen
2. Tap "End Call" button
3. Verify app returns to home screen

## Troubleshooting

### Issue: "Gradle sync failed"
**Solution**:
1. Check internet connection
2. File → Invalidate Caches → Restart
3. Delete `.gradle` folder and retry

### Issue: "Permission not granted"
**Solution**:
1. Device Settings → Apps → CodeShield → Permissions
2. Enable all required permissions manually
3. Restart app

### Issue: "Call detection not working"
**Solution**:
1. Verify protection is enabled
2. Check phone's Do Not Disturb isn't blocking calls
3. Restart the service: disable → enable protection
4. Check device logs: `adb logcat | grep CodeShield`

### Issue: "No alert sound"
**Solution**:
1. Check device volume is not muted
2. Check notification volume in system settings
3. Verify alert sound file exists at path in `AlertManager.kt`
4. Test with: `adb shell pm grant com.codeshield android.permission.MODIFY_AUDIO_SETTINGS`

## Performance Optimization

### Memory Management
- Release `MediaPlayer` resources properly in `AlertManager.onDestroy()`
- Use weak references for context in listeners
- Clean up listeners in `onDestroy()` methods

### Battery Optimization
- Use `LISTEN_CALL_STATE` only, not all telephony events
- Stop transcription when not needed
- Avoid continuous audio recording

### UI Responsiveness
- Run heavy operations on background thread
- Use Handler for delayed UI updates
- Avoid blocking the main thread

## Security Considerations

### Privacy
- All processing happens locally on device
- No data sent to cloud (except optional transcription service)
- Call audio not stored permanently

### Permissions
- Request only necessary permissions
- Gracefully handle permission denials
- Show rationale to user before requesting

## Code Style Guidelines

### Naming Conventions
- **Classes**: PascalCase (`MainActivity`, `ScamDetectionEngine`)
- **Functions**: camelCase (`detectSuspiciousContent()`)
- **Constants**: UPPER_SNAKE_CASE (`PERMISSION_REQUEST_CODE`)
- **Variables**: camelCase (`isProtectionEnabled`)

### Documentation
- Add KDoc comments for public classes/functions
- Brief comments for complex logic
- Reference issue/PR numbers where relevant

```kotlin
/**
 * Detects suspicious keywords in transcribed text
 * @param text The text to analyze
 * @return SuspiciousContent object with detection results
 */
fun detectSuspiciousContent(text: String): SuspiciousContent?
```

## Deployment

### Building Release APK
```bash
./gradlew assembleRelease
```

Output: `app/build/outputs/apk/release/app-release.apk`

### Signing APK
Create `keystore.properties` in project root:
```properties
storeFile=/path/to/keystore.jks
storePassword=your_password
keyAlias=your_key_alias
keyPassword=your_key_password
```

Then:
```bash
./gradlew assembleRelease -P keystore
```

### Distribution
- Google Play Store
- F-Droid (open source)
- Direct APK download
- Internal enterprise distribution

## Resources & Documentation

- [Android Developer Guide](https://developer.android.com/guide)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [Material Design for Accessibility](https://material.io/design/platform-guidance/android-accessibility.html)
- [Android Accessibility Guide](https://developer.android.com/guide/topics/ui/accessibility)

## Support & Contribution

For issues, feature requests, or contributions:
1. Check existing GitHub issues
2. Create detailed bug report with reproduction steps
3. Follow code style guidelines for PRs
4. Test thoroughly with elderly users

---

Last Updated: 2024 | CodeShield Team
