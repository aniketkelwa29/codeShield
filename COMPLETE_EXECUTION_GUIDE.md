# CodeShield - Complete Architecture & Execution Guide

## 📚 File Structure & What Each File Does

### 1. **Activity Files** (Frontend/UI Layer)

#### `MainActivity.kt` - Home Screen
**What it does:**
- Displays the main home screen with protection status
- Shows call history and alerts
- Handles Enable/Disable protection button
- Starts/stops the CallDetectionService

**How it works:**
```
User opens app
    ↓
MainActivity loads (onCreate)
    ↓
Checks if protection is enabled (from SharedPreferences)
    ↓
Updates UI (Status card color, button text, status indicator)
    ↓
Loads sample call history (4 demo items)
    ↓
Displays everything on screen
    ↓
User taps buttons
    ↓
Service is started/stopped based on button
```

**Key Methods:**
- `onCreate()` - Initializes app, loads data
- `updateUI()` - Updates status indicators and button colors
- `loadCallHistory()` - Loads sample call data
- `displayCallHistory()` - Shows history in UI

---

#### `CallDetectionActivity.kt` - Incoming Call Popup
**What it does:**
- Shows popup when incoming call detected
- Asks user "Enable protection for this call?"
- Has YES/NO buttons

**How it works:**
```
Incoming call arrives
    ↓
CallDetectionService detects call (in background)
    ↓
Triggers CallDetectionActivity (overlay)
    ↓
Shows popup on screen
    ↓
User clicks YES → Start monitoring
        OR clicks NO → Dismiss
```

---

#### `CallMonitoringActivity.kt` - Call Monitoring Screen
**What it does:**
- Shows during active call
- Displays real-time transcription
- Shows listening animation
- Has End Call button

**How it works:**
```
User clicked YES in CallDetectionActivity
    ↓
CallMonitoringActivity starts
    ↓
TranscriptionService starts recording
    ↓
Audio is converted to text in real-time
    ↓
Text displays on screen
    ↓
Keywords are highlighted in red
    ↓
User can see full conversation
    ↓
If dangerous keywords detected → ScamAlertActivity shows
```

---

#### `ScamAlertActivity.kt` - Scam Alert Screen
**What it does:**
- Shows full-screen red alert when scam detected
- Displays detected keywords
- Has End Call and Ignore buttons
- Plays vibration and sound

**How it works:**
```
Dangerous keywords detected in transcription
    (like OTP, PIN, CVV, Bank Details)
    ↓
ScamDetectionEngine calculates risk
    ↓
If risk HIGH → ScamAlertActivity triggered
    ↓
Full screen red alert shows
    ↓
Vibration starts
    ↓
Alert sound plays
    ↓
"SCAM ALERT - DO NOT SHARE OTP OR BANK DETAILS"
    ↓
User can End Call or Ignore
```

---

### 2. **Service Files** (Background Work Layer)

#### `CallDetectionService.kt` - Monitors Incoming Calls
**What it does:**
- Runs in background (even when app closed)
- Listens for incoming calls
- Triggers CallDetectionActivity when call detected

**How it works:**
```
App starts
    ↓
CallDetectionService starts (if protection enabled)
    ↓
Service registers for call state changes
    ↓
Android system notifies when:
  - Call incoming
  - Call active
  - Call disconnected
    ↓
When call detected → CallDetectionActivity opens
    ↓
Service continues running until disabled
```

**Key Responsibility:**
- First point of contact for incoming calls
- Triggers the protection workflow

---

#### `TranscriptionService.kt` - Records & Converts Speech to Text
**What it does:**
- Records audio during call
- Converts audio to text in real-time
- Sends transcription to UI

**How it works:**
```
Call is active
    ↓
TranscriptionService requests RECORD_AUDIO permission
    ↓
Starts recording phone call audio
    ↓
Audio data is sent to transcription API/engine
    ↓
Converts speech → text
    ↓
Real-time text appears on CallMonitoringActivity screen
    ↓
Text is also sent to ScamDetectionEngine
    ↓
Call ends → Recording stops
```

**Example:**
```
Audio spoken: "Can you share your OTP?"
    ↓
Real-time transcription converts to text
    ↓
Text displays on screen: "Can you share your OTP?"
    ↓
ScamDetectionEngine sees "OTP" keyword
    ↓
Triggers alert!
```

---

### 3. **Engine Files** (Logic/Intelligence Layer)

#### `ScamDetectionEngine.kt` - Keyword Detection & Risk Analysis
**What it does:**
- Analyzes transcribed text
- Detects dangerous keywords (OTP, PIN, CVV, etc.)
- Calculates risk level
- Decides if call is scam or safe

**How it works:**
```
Transcription text arrives
    ↓
ScamDetectionEngine analyzes it
    ↓
Searches for dangerous keywords:
  ✓ OTP
  ✓ PIN
  ✓ CVV
  ✓ Password
  ✓ Bank Details
    ↓
Counts how many keywords found
    ↓
Calculates risk level:
  1-2 keywords → ⚠️ WARNING
  3+ keywords → 🚨 HIGH RISK
    ↓
If high risk → ScamAlertActivity triggered
```

**Keywords it detects:**
```
Financial: OTP, PIN, CVV, IFSC, Account Number
Sensitive: Password, Secret, Verify, Transfer
Banking: Bank Details, Account, Card Number
Auth: Authentication, Verification Code
```

---

#### `AlertManager.kt` - Handles Alerts (Vibration & Sound)
**What it does:**
- Plays vibration alerts
- Plays alarm sound
- Creates multi-sensory warning

**How it works:**
```
Scam detected
    ↓
AlertManager.triggerAlert() called
    ↓
Phone vibrates 📳
    ↓
Alarm sound plays 🔊
    ↓
Continues for several seconds
    ↓
Gets user's attention immediately
```

**Purpose:**
- Elderly users might miss visual alert
- Vibration + sound = hard to ignore
- Immediate, unmistakable warning

---

### 4. **Manager Files** (Data Management)

#### `PreferencesManager.kt` - Saves User Settings
**What it does:**
- Saves protection ON/OFF state
- Saves user preferences
- Persists data between app restarts

**How it works:**
```
User enables protection
    ↓
PreferencesManager saves: "protection_enabled = true"
    ↓
Data stored in SharedPreferences
    ↓
(Survives even if app closes)
    ↓
App restarts
    ↓
PreferencesManager reads saved data
    ↓
Protection is still enabled!
```

**Example:**
```kotlin
// Save
PreferencesManager.setProtectionEnabled(true)

// Load
val isEnabled = PreferencesManager.isProtectionEnabled()
// Returns: true (persisted from before)
```

---

#### `TextFormatting.kt` - Text Processing Utilities
**What it does:**
- Formats text for display
- Highlights keywords in red
- Cleans up transcription

**How it works:**
```
Transcription: "Can you share your OTP 12345?"
    ↓
TextFormatting processes it
    ↓
Finds "OTP" in text
    ↓
Marks it as "DANGEROUS_KEYWORD"
    ↓
Displays on screen with RED color highlight
```

---

#### `CallHistoryItem.kt` - Data Model for History
**What it does:**
- Holds data for each call in history
- Stores: phone number, timestamp, status, keywords
- Provides helper methods

**How it works:**
```kotlin
// Creating a history item
val item = CallHistoryItem(
    phoneNumber = "+91 9876543210",
    timestamp = LocalDateTime.now(),
    status = CallStatus.WARNING,
    detectedKeywords = listOf("OTP", "Bank Details")
)

// Using it
item.getStatusIcon()        // Returns "🚨"
item.getFormattedTime()     // Returns "Apr 08, 02:45 PM"
item.getKeywordDisplay()    // Returns "Keywords: OTP, Bank Details"
```

---

#### `Logger.kt` - Debug Logging
**What it does:**
- Logs events for debugging
- Helps track app behavior

**How it works:**
```
App event happens
    ↓
Logger.log("Call detected: +91 9876543210")
    ↓
Logged to debug console
    ↓
Developers can see what's happening
```

---

### 5. **Layout Files** (XML - Frontend Design)

#### `activity_main.xml` - Home Screen Layout
**What it does:**
- Defines UI structure for home screen
- Positions all visual elements
- Contains: title, status card, button, history list

**Structure:**
```
ScrollView (contains everything)
├── Header (CodeShield title)
├── Status Card (ON/OFF indicator)
├── Action Button (Enable/Disable)
├── History Section Header
├── Scrollable History List
│   ├── Item 1 (suspicious call)
│   ├── Item 2 (warning call)
│   ├── Item 3 (safe call)
│   └── Item 4 (blocked call)
├── Status Legend (explanation)
└── Footer (safety message)
```

---

#### `activity_call_detection.xml` - Incoming Call Popup Layout
**Elements:**
- Phone icon (emoji)
- "Incoming Call" title
- Question text
- YES button (blue)
- NO button (gray)

---

#### `activity_call_monitoring.xml` - Call Monitoring Screen Layout
**Elements:**
- Status indicator
- "Listening..." with animated dots
- Transcription text area (scrollable)
- End Call button (red)

---

#### `activity_scam_alert.xml` - Scam Alert Screen Layout
**Elements:**
- Warning emoji (⚠️)
- "SCAM ALERT" title (large, bold)
- Warning message
- Detected keywords box
- End Call button
- Ignore button

---

### 6. **Drawable Files** (Visual Resources)

#### Buttons & Cards
- `btn_protection_toggle.xml` - Blue button shape
- `btn_protection_disable.xml` - Red button shape
- `card_background.xml` - White card with rounded corners
- `status_indicator_on.xml` - Green circle (protection ON)
- `status_indicator_off.xml` - Red circle (protection OFF)

#### History Items
- `history_item_safe.xml` - Green background
- `history_item_suspicious.xml` - Light red background
- `history_item_blocked.xml` - Dark red background

---

### 7. **Resource Files** (Colors & Strings)

#### `colors.xml` - Defines all colors
```
primary_blue: #0066FF (buttons, headers)
alert_red: #FF0000 (danger, attention)
green_success: #4CAF50 (safe, ok)
orange_warning: #FF9800 (caution)
dark_gray: #333333 (text)
```

#### `strings.xml` - All text strings
- Button labels
- Descriptions
- Keywords for detection
- Alert messages

---

### 8. **Manifest File** (AndroidManifest.xml)

**What it does:**
- Tells Android about all components
- Declares permissions needed
- Sets app entry point

**Key declarations:**
```xml
<activity android:name=".MainActivity" />
<activity android:name=".CallDetectionActivity" />
<activity android:name=".CallMonitoringActivity" />
<activity android:name=".ScamAlertActivity" />
<service android:name=".service.CallDetectionService" />
<service android:name=".service.TranscriptionService" />

<uses-permission android:name="android.permission.READ_PHONE_STATE" />
<uses-permission android:name="android.permission.RECORD_AUDIO" />
<uses-permission android:name="android.permission.READ_CALL_LOG" />
<uses-permission android:name="android.permission.VIBRATE" />
```

---

## 🔄 Complete Data Flow - How Everything Works Together

### Scenario: Incoming Scam Call

```
STEP 1: Call Arrives
═══════════════════
Phone rings
    ↓
Android system detects incoming call
    ↓
CallDetectionService (running in background) gets notified

STEP 2: Popup Appears
═════════════════════
CallDetectionActivity is triggered
    ↓
Overlay popup appears on screen:
"Incoming Call
Enable protection for this call?"
    ↓
User sees YES/NO buttons

STEP 3: User Chooses YES
═════════════════════════
User taps YES button
    ↓
CallMonitoringActivity starts
    ↓
TranscriptionService starts recording

STEP 4: Call is Monitored
═════════════════════════
Audio is being recorded
    ↓
TranscriptionService converts audio to text:
"Caller: Can you share your OTP?"
    ↓
Text displays on screen:
"Listening…
Can you share your OTP?"
    ↓
ScamDetectionEngine analyzes the text

STEP 5: Dangerous Keyword Detected
═══════════════════════════════════
ScamDetectionEngine finds "OTP"
    ↓
Calculates risk level: ⚠️ WARNING
    ↓
"OTP" highlighted in RED on screen:
"Can you share your [OTP highlighted in red]?"

STEP 6: High Risk Detected
═════════════════════════════
Caller says: "Share your bank details and OTP for verification"
    ↓
Transcription: "Share your bank details and OTP for verification"
    ↓
ScamDetectionEngine finds TWO keywords:
✓ Bank Details
✓ OTP
    ↓
Risk level: 🚨 HIGH RISK
    ↓
Triggers alert!

STEP 7: Full Screen Alert
═════════════════════════
ScamAlertActivity opens
    ↓
FULL SCREEN TURNS RED
    ↓
AlertManager triggers:
- Phone vibrates 📳
- Alarm sound plays 🔊
    ↓
Text appears:
╔═════════════════════════════════════╗
║    🚨 SCAM ALERT 🚨                ║
║                                     ║
║  DO NOT SHARE OTP OR BANK DETAILS! ║
║                                     ║
║  Detected Keywords:                 ║
║  • OTP                              ║
║  • Bank Details                     ║
║                                     ║
║        [END CALL]                   ║
║        [IGNORE]                     ║
╚═════════════════════════════════════╝

STEP 8: User Takes Action
═════════════════════════════
User taps END CALL
    ↓
CallMonitoringActivity closes
    ↓
Call is ended
    ↓
CallHistoryItem created:
{
  phoneNumber: "Unknown",
  timestamp: "Apr 08, 02:45 PM",
  status: BLOCKED_HIGH_RISK,
  keywords: ["OTP", "Bank Details"]
}

STEP 9: History Updated
═══════════════════════════
History item added to MainActivity
    ↓
Home screen now shows:
"🚫 Unknown Number    Today 2:45 PM
Call blocked - High risk detected"
    ↓
User sees proof of protection!
```

---

## 🚀 How to Execute the App

### Method 1: Using Android Studio (Recommended)

**Step 1: Open Project**
```
1. Open Android Studio
2. File → Open
3. Navigate to /Users/aniketkelwa/Documents/GitHub/codeShield
4. Click Open
5. Wait for Gradle sync to complete
```

**Step 2: Select Device**
```
1. Click the device selector dropdown (top toolbar)
2. Choose:
   Option A: Emulator (virtual device)
   Option B: Physical Android phone (connected via USB)
```

**Step 3: Run App**
```
1. Click green Play button (or Shift + F10)
2. Wait for build to complete
3. App launches on device/emulator
```

**Step 4: Test the App**
```
Home Screen:
- See status card with protection OFF
- See call history with 4 sample items
- Tap "ENABLE PROTECTION" button
- Status changes to ON
- Button changes to red "DISABLE PROTECTION"
```

---

### Method 2: Using Terminal Commands

**Build the app:**
```bash
cd /Users/aniketkelwa/Documents/GitHub/codeShield
./gradlew build
```

**Install on device:**
```bash
./gradlew installDebug
```

**Run on device:**
```bash
adb shell am start -n com.codeshield/.MainActivity
```

---

### Method 3: Create APK for Distribution

**Build APK:**
```bash
cd /Users/aniketkelwa/Documents/GitHub/codeShield
./gradlew assembleDebug
```

**Output location:**
```
app/build/outputs/apk/debug/app-debug.apk
```

**Install APK on phone:**
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

---

## 🧪 How to Test Each Feature

### Test 1: Protection Toggle
```
1. Open app
2. Tap "ENABLE PROTECTION" button
3. Observe:
   - Status text changes to green "Protection is ON"
   - Circle indicator changes to green
   - Button changes to red "DISABLE PROTECTION"
4. Tap again to disable
5. Changes should reverse
```

### Test 2: Call History Display
```
1. Open app
2. Scroll down to "Call History & Alerts"
3. See 4 sample items:
   ✅ Safe (green)
   🚨 High risk (red)
   ⚠️ Warning (light red)
   🚫 Blocked (dark red)
4. Confirm colors match
```

### Test 3: Status Legend
```
1. Scroll to bottom
2. See legend explaining:
   ✅ Safe - No suspicious keywords
   ⚠️ Warning - Some keywords detected
   🚨 High Risk - Multiple keywords detected
   🚫 Blocked - High risk call ended
```

### Test 4: Screen Responsiveness
```
1. Rotate phone (portrait ↔ landscape)
2. Everything should reposition properly
3. No overlapping text
4. All buttons accessible
```

---

## 📱 Step-by-Step: What Happens When You Use the App

### Scenario 1: Normal Safe Call

```
Real incoming call from Mom
    ↓
Popup appears (if protection enabled)
    ↓
User taps YES
    ↓
Monitoring screen shows
    ↓
Transcription: "Hi beta, how are you?"
    ↓
No dangerous keywords detected
    ↓
Screen stays normal (not red)
    ↓
No alert
    ↓
Call ends normally
    ↓
History shows: ✅ Mom (Safe)
```

### Scenario 2: Scam Call Detected

```
Incoming call from unknown number
    ↓
Popup appears
    ↓
User taps YES
    ↓
Monitoring screen shows
    ↓
Transcription: "Verify your bank account"
    ↓
Detects: "bank account" keyword
    ↓
Screen turns light pink (⚠️ warning)
    ↓
No full alert yet
    ↓
Caller continues: "Enter your OTP now"
    ↓
Now TWO keywords: "bank account" + "OTP"
    ↓
🚨 FULL SCREEN RED ALERT
    ↓
Vibration + Sound
    ↓
"DO NOT SHARE OTP OR BANK DETAILS!"
    ↓
User taps END CALL immediately
    ↓
History shows: 🚫 Unknown (Blocked - High Risk)
```

---

## 🔐 Permissions & What They're Used For

| Permission | Why Needed | Used By |
|------------|-----------|---------|
| `READ_PHONE_STATE` | Detect incoming calls | CallDetectionService |
| `RECORD_AUDIO` | Record call audio | TranscriptionService |
| `READ_CALL_LOG` | Access call history | CallDetectionService |
| `VIBRATE` | Vibrate as alert | AlertManager |
| `INTERNET` | Send to transcription API | TranscriptionService |

---

## 🎓 Understanding the Flow

### Frontend (What User Sees)
```
MainActivity (Home)
    ↓
Status display
Call history list
Enable/Disable button
    ↓
When call detected:
CallDetectionActivity (popup)
    ↓
If YES clicked:
CallMonitoringActivity (live transcription)
    ↓
If keywords detected:
ScamAlertActivity (full alert)
```

### Backend (Core Logic)
```
CallDetectionService (listens for calls)
    ↓
TranscriptionService (records & converts audio)
    ↓
ScamDetectionEngine (analyzes text)
    ↓
AlertManager (vibration/sound)
    ↓
PreferencesManager (saves data)
```

### Data Flow
```
Call arrives → Service detects
    ↓
Audio recorded → Converted to text
    ↓
Text analyzed → Keywords found
    ↓
Risk calculated → Alert triggered
    ↓
Alert displayed → User notified
    ↓
Call ended → History updated
```

---

## 💡 Key Concepts to Understand

### 1. **Services** (Run in background)
- Don't need user interaction
- Continue even if app minimized
- Monitor for incoming calls
- Record audio

### 2. **Activities** (Show on screen)
- Require user interaction
- Visible UI
- Handle user input
- Update display

### 3. **Data Models** (Hold information)
- `CallHistoryItem` - stores call details
- Passed between activities
- Displayed in UI

### 4. **Engines** (Process logic)
- `ScamDetectionEngine` - analyzes text
- Doesn't show on screen
- Works behind scenes
- Makes decisions

### 5. **Managers** (Handle specific tasks)
- `AlertManager` - alerts
- `PreferencesManager` - save data
- `TextFormatting` - format text

---

## ✅ Verification Checklist

After building and running:

- [ ] App opens without crashing
- [ ] Home screen shows all elements
- [ ] Status indicator visible (red circle)
- [ ] Protection status shows "OFF"
- [ ] Enable button is blue
- [ ] Call history section visible
- [ ] 4 sample history items show
- [ ] Colors are correct (green/red)
- [ ] Status legend displays at bottom
- [ ] Tapping enable button works
- [ ] Status updates to "ON"
- [ ] Indicator changes to green
- [ ] Button changes to red
- [ ] All text readable
- [ ] No overlapping elements
- [ ] Scrolling works where needed

---

## 📚 Summary

**Frontend** = What user sees (Screens, buttons, text)
**Backend** = How it works (Services, logic, decisions)

**When app runs:**
1. **User** interacts with frontend (taps buttons)
2. **Frontend** calls backend (starts services)
3. **Backend** processes (listens, records, analyzes)
4. **Backend** notifies frontend (updates display)
5. **Frontend** shows results (history, alerts)

The entire system works together seamlessly to protect elderly users from scam calls!

---

**Ready to execute? Build and run the app using Android Studio!**
