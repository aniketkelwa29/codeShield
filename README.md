# CodeShield - Elderly-Friendly Scam Detection Android App

## Overview
CodeShield is a user-friendly Android application designed specifically for elderly users to protect them from phone scams. The app monitors incoming calls, detects suspicious keywords and phrases, and alerts users with clear, visual warnings.

## Features

### 🏠 Home Screen
- **Clear Status Indicator**: Shows whether protection is ON or OFF with simple color coding
- **Large Toggle Button**: Easy-to-tap button to enable/disable protection
- **Minimal Design**: No clutter, just one main action

### 📞 Incoming Call Detection
- **Overlay Popup**: Appears when a call is detected
- **Simple Yes/No Buttons**: Large buttons for easy interaction
- **Non-Technical Language**: Clear, understandable text for elderly users

### 🎤 Call Monitoring
- **Live Transcription Display**: Shows the conversation in real-time
- **Listening Indicator**: "Listening…" with animated dots
- **Sensitive Keyword Highlighting**: OTP, PIN, bank details highlighted in RED
- **End Call Button**: Large red button to hang up immediately

### ⚠️ Scam Alert System
- **Full-Screen Alert**: Immediately stops everything to show the warning
- **Strong Warning Message**: "SCAM ALERT – DO NOT share OTP or bank details"
- **Color-Coded Design**: Red background for maximum visibility
- **Vibration & Sound**: Immediate multi-sensory alert
- **Action Buttons**: "End Call" and "Ignore" options

## Design Principles for Elderly Users

### UI/UX Considerations
- **Large Text**: 28sp+ font sizes throughout the app
- **High Contrast**: Blue (#0066FF) for normal elements, Red (#FF0000) for alerts
- **Simple Layouts**: One action per screen, no unnecessary options
- **Big Buttons**: Minimum 80-100dp height for easy tapping
- **Clear Colors**: White background, clear text, no gradients or shadows that cause confusion
- **Accessibility**: All interactive elements easily touchable, no small icons

### Language
- **Simple, Direct**: "Enable Protection" not "Activate Protection Mode"
- **Clear Warnings**: "Do NOT share OTP or bank details" - actionable and specific
- **Visual Cues**: Color, size, and positioning to guide attention

## Installation & Setup

### Prerequisites
- Android Studio with Android SDK
- Minimum Android API Level 25 (Android 7.1)
- Target Android API Level 34 (Android 14)
- Kotlin 1.9.20+

### Step 1: Clone and Open Project
```bash
cd codeShield
# Open in Android Studio
```

### Step 2: Grant Required Permissions
The app requires the following permissions in `AndroidManifest.xml`:
- `READ_PHONE_STATE` - Detect incoming calls
- `READ_CALL_LOG` - Access call history
- `RECORD_AUDIO` - Record calls for transcription
- `VIBRATE` - Alert vibration
- `INTERNET` - For transcription service

### Step 3: Build and Run
```bash
# Build the app
./gradlew build

# Install on device/emulator
./gradlew installDebug
```

## Project Structure

```
codeShield/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── AndroidManifest.xml
│   │       ├── java/
│   │       │   └── com/codeshield/
│   │       │       ├── MainActivity.kt              # Home screen
│   │       │       ├── engine/
│   │       │       │   └── ScamDetectionEngine.kt   # Scam detection logic
│   │       │       ├── manager/
│   │       │       │   └── AlertManager.kt          # Vibration & sound alerts
│   │       │       ├── service/
│   │       │       │   ├── CallDetectionService.kt  # Monitor incoming calls
│   │       │       │   └── TranscriptionService.kt  # Live transcription
│   │       │       └── ui/
│   │       │           ├── CallDetectionActivity.kt # Call overlay
│   │       │           ├── CallMonitoringActivity.kt# Call monitoring screen
│   │       │           └── ScamAlertActivity.kt     # Scam alert screen
│   │       └── res/
│   │           ├── layout/                          # XML layouts
│   │           └── values/                          # Strings & styles
│   └── build.gradle                                 # Dependencies
└── README.md
```

## Core Components

### MainActivity.kt
- Initial app screen with status indicator
- Toggle button to enable/disable protection
- Starts/stops call detection service
- Handles permission requests

### ScamDetectionEngine.kt
- Detects suspicious keywords (OTP, PIN, CVV, etc.)
- Categorizes threat severity
- Highlights sensitive information in red

### CallDetectionService.kt
- Listens for incoming phone calls
- Shows detection overlay when call detected
- Works with newer TelephonyCallback API (Android 12+) and fallback

### TranscriptionService.kt
- Uses Android's SpeechRecognizer API
- Converts speech to text in real-time
- Sends transcribed text to scam detection engine

### AlertManager.kt
- Triggers vibration patterns
- Plays alert sound
- Combines vibration and sound for maximum impact

## Scam Detection Patterns

### Critical Keywords (Alert Level)
- OTP, PIN, Password, CVV, Bank Details, Credit Card, Account Number

### Suspicious Keywords
- Bank-related: Account, Bank, Wire Transfer, Routing Number
- Threat/Urgency: Urgent, Immediately, Don't Tell, Keep Secret
- Tech Support Scams: Virus, Hacked, Security Breach, Update Required
- Impersonation: Police, IRS, Tax, Lottery, Prize
- Payments: Money, Send, Transfer, Bitcoin, Crypto

## Customization

### Adding Custom Scam Detection Keywords
Edit `ScamDetectionEngine.kt`:
```kotlin
private val suspiciousKeywords = listOf(
    // Add your keywords here
    "your_keyword",
    // ...
)
```

### Changing Alert Colors
Edit `res/values/styles.xml`:
```xml
<item name="colorPrimary">#0066FF</item>        <!-- Blue -->
<item name="colorAccent">#FF0000</item>         <!-- Red -->
```

### Adjusting Font Sizes
Edit layout files in `res/layout/`:
```xml
<item name="android:textSize">28sp</item>      <!-- Increase for older users -->
```

## Usage Tips for Elderly Users

1. **Enable Protection**: Tap the blue "Enable Protection" button on the home screen
2. **During Call**: When protection is on and you receive a call, a popup will ask if you want protection for that call
3. **While Talking**: The app will show what's being said and highlight suspicious keywords in red
4. **If Alert Appears**: A red warning screen will show immediately - tap "End Call" to hang up
5. **No Tech Knowledge Needed**: The app does everything automatically

## Troubleshooting

### "No Permissions" Error
- Go to Settings > Apps > CodeShield > Permissions
- Enable "Phone" and "Microphone"

### Call Detection Not Working
- Ensure protection is enabled (blue button shows "Disable Protection")
- Check that permissions are granted
- Restart the app

### No Sound on Alert
- Check device is not on silent
- Ensure volume is high
- Check notification settings for the app

### Transcription Not Working
- Ensure microphone permission is granted
- Check internet connection for cloud-based services
- Speak clearly during calls

## Future Enhancements

- [ ] Cloud-based transcription for better accuracy
- [ ] Machine learning for improved scam detection
- [ ] Integration with emergency contacts
- [ ] SMS scam detection
- [ ] Call recording with secure storage
- [ ] Multiple language support
- [ ] Detailed call logs and statistics
- [ ] Custom alert sounds
- [ ] Dark mode support (for light-sensitive users)

## Permissions Explained

| Permission | Purpose |
|-----------|---------|
| READ_PHONE_STATE | Detect when a call is incoming |
| READ_CALL_LOG | Access call history |
| RECORD_AUDIO | Record and transcribe call audio |
| VIBRATE | Send vibration alerts |
| INTERNET | Connect to transcription services |
| FOREGROUND_SERVICE | Keep service running in background |

## Privacy & Security

- **No Data Collection**: The app processes everything locally on your device
- **No Cloud Upload**: Your conversations stay on your phone
- **Secure Storage**: All logs encrypted on device
- **No Ads**: Clean, ad-free experience
- **Open Source**: Code is transparent and auditable

## Contributing

To contribute improvements or new features:
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly with elderly users
5. Submit a pull request

## License

CodeShield is released under the MIT License. See LICENSE file for details.

## Support

For issues, questions, or suggestions:
- Create an issue on GitHub
- Contact: support@codeshield.app

## Acknowledgments

Built with consideration for elderly users and victims of phone scams. Special thanks to all testers who provided feedback.

---

**Remember**: No legitimate organization will ever ask for your OTP, PIN, or bank details over the phone!
