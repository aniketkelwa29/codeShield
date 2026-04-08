# CodeShield - System Architecture Diagram

## 🏗️ Complete System Architecture

```
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃                          CODESHIELD APP                                 ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛

                              USER INTERACTION
                                    ↕️
        ┌─────────────────────────────────────────────────────────┐
        │               PRESENTATION LAYER (UI)                   │
        │                 Activities & Layouts                     │
        ├─────────────────────────────────────────────────────────┤
        │                                                           │
        │  MainActivity                                             │
        │  ├─ Displays: Home screen, status, history              │
        │  ├─ Layout: activity_main.xml                           │
        │  ├─ Shows: Protection status, call history              │
        │  └─ Handles: Enable/Disable button                      │
        │                                                           │
        │  CallDetectionActivity                                   │
        │  ├─ Displays: Incoming call popup                       │
        │  ├─ Layout: activity_call_detection.xml                 │
        │  ├─ Shows: "Enable protection for this call?"           │
        │  └─ Handles: YES/NO button clicks                       │
        │                                                           │
        │  CallMonitoringActivity                                  │
        │  ├─ Displays: Live transcription screen                 │
        │  ├─ Layout: activity_call_monitoring.xml                │
        │  ├─ Shows: Real-time call transcription                 │
        │  └─ Handles: End Call button                            │
        │                                                           │
        │  ScamAlertActivity                                       │
        │  ├─ Displays: Full-screen red alert                     │
        │  ├─ Layout: activity_scam_alert.xml                     │
        │  ├─ Shows: "SCAM ALERT - DO NOT SHARE OTP"             │
        │  └─ Handles: End Call / Ignore buttons                  │
        │                                                           │
        └─────────────────────────────────────────────────────────┘
                                    ↕️
            Stores Data             Reads Data
        ┌────────────────────────────────────────┐
        │     PREFERENCE LAYER (Data Storage)    │
        ├────────────────────────────────────────┤
        │                                        │
        │  SharedPreferences                     │
        │  ├─ Protection enabled/disabled        │
        │  ├─ User preferences                   │
        │  └─ Persists across app restarts       │
        │                                        │
        │  Call History Items                    │
        │  ├─ Phone numbers                      │
        │  ├─ Timestamps                         │
        │  ├─ Status (Safe/Warning/Blocked)     │
        │  └─ Detected keywords                  │
        │                                        │
        └────────────────────────────────────────┘
                                    ↕️
        ┌─────────────────────────────────────────────────────────┐
        │             BUSINESS LOGIC LAYER                        │
        │         (Core App Processing & Intelligence)            │
        ├─────────────────────────────────────────────────────────┤
        │                                                           │
        │  SERVICES (Background Work)                              │
        │  ┌──────────────────────────────────────────────────┐   │
        │  │ CallDetectionService                             │   │
        │  │ ├─ Detects incoming calls                        │   │
        │  │ ├─ Registers for PHONE_STATE changes            │   │
        │  │ ├─ Triggers CallDetectionActivity               │   │
        │  │ └─ Runs even when app is closed                 │   │
        │  └──────────────────────────────────────────────────┘   │
        │                                                           │
        │  ┌──────────────────────────────────────────────────┐   │
        │  │ TranscriptionService                             │   │
        │  │ ├─ Records call audio                            │   │
        │  │ ├─ Converts audio to text (STT)                 │   │
        │  │ ├─ Sends text to UI (CallMonitoringActivity)    │   │
        │  │ └─ Integrates with transcription API            │   │
        │  └──────────────────────────────────────────────────┘   │
        │                                                           │
        │  ENGINES (Analysis & Detection)                          │
        │  ┌──────────────────────────────────────────────────┐   │
        │  │ ScamDetectionEngine                              │   │
        │  │ ├─ Analyzes transcribed text                     │   │
        │  │ ├─ Searches for dangerous keywords:              │   │
        │  │ │  • OTP                                         │   │
        │  │ │  • PIN                                         │   │
        │  │ │  • CVV                                         │   │
        │  │ │  • Bank Details                                │   │
        │  │ │  • Password                                    │   │
        │  │ ├─ Calculates risk level                         │   │
        │  │ ├─ Triggers alerts if dangerous                 │   │
        │  │ └─ Returns risk status                           │   │
        │  └──────────────────────────────────────────────────┘   │
        │                                                           │
        │  MANAGERS (Helper Functions)                             │
        │  ┌──────────────────────────────────────────────────┐   │
        │  │ AlertManager                                     │   │
        │  │ ├─ Triggers vibration                            │   │
        │  │ ├─ Plays alarm sound                             │   │
        │  │ └─ Multi-sensory alerts                          │   │
        │  └──────────────────────────────────────────────────┘   │
        │                                                           │
        │  ┌──────────────────────────────────────────────────┐   │
        │  │ PreferencesManager                               │   │
        │  │ ├─ Saves/loads preferences                       │   │
        │  │ ├─ Manages user settings                         │   │
        │  │ └─ Handles SharedPreferences access              │   │
        │  └──────────────────────────────────────────────────┘   │
        │                                                           │
        │  ┌──────────────────────────────────────────────────┐   │
        │  │ TextFormatting                                   │   │
        │  │ ├─ Formats transcription text                    │   │
        │  │ ├─ Highlights dangerous keywords                 │   │
        │  │ └─ Cleans up text for display                    │   │
        │  └──────────────────────────────────────────────────┘   │
        │                                                           │
        │  DATA MODELS                                             │
        │  ┌──────────────────────────────────────────────────┐   │
        │  │ CallHistoryItem                                  │   │
        │  │ ├─ phoneNumber: String                           │   │
        │  │ ├─ callerName: String?                           │   │
        │  │ ├─ timestamp: LocalDateTime                      │   │
        │  │ ├─ status: CallStatus (SAFE/WARNING/BLOCKED)    │   │
        │  │ └─ detectedKeywords: List<String>               │   │
        │  └──────────────────────────────────────────────────┘   │
        │                                                           │
        │  ┌──────────────────────────────────────────────────┐   │
        │  │ Logger                                           │   │
        │  │ ├─ Logs app events                               │   │
        │  │ ├─ Helps with debugging                          │   │
        │  │ └─ Tracks system behavior                        │   │
        │  └──────────────────────────────────────────────────┘   │
        │                                                           │
        └─────────────────────────────────────────────────────────┘
                                    ↕️
        ┌─────────────────────────────────────────────────────────┐
        │           RESOURCE LAYER (UI Components)                │
        ├─────────────────────────────────────────────────────────┤
        │                                                           │
        │  COLORS (colors.xml)                                     │
        │  ├─ primary_blue: #0066FF (buttons, headers)            │
        │  ├─ alert_red: #FF0000 (warnings, danger)               │
        │  ├─ green_success: #4CAF50 (safe, ok)                   │
        │  └─ ... more colors for UI                              │
        │                                                           │
        │  STRINGS (strings.xml)                                   │
        │  ├─ Button labels                                        │
        │  ├─ Descriptions                                         │
        │  ├─ Keywords                                             │
        │  └─ ... localization strings                             │
        │                                                           │
        │  DRAWABLES (PNGs, XMLs)                                  │
        │  ├─ btn_protection_toggle.xml (blue button)             │
        │  ├─ btn_protection_disable.xml (red button)             │
        │  ├─ history_item_safe.xml (green background)            │
        │  ├─ history_item_suspicious.xml (red background)        │
        │  ├─ history_item_blocked.xml (dark red)                 │
        │  └─ ... more drawable resources                          │
        │                                                           │
        │  LAYOUTS (XMLs)                                          │
        │  ├─ activity_main.xml (home screen)                     │
        │  ├─ activity_call_detection.xml (popup)                 │
        │  ├─ activity_call_monitoring.xml (transcription)        │
        │  └─ activity_scam_alert.xml (alert screen)              │
        │                                                           │
        └─────────────────────────────────────────────────────────┘
                                    ↕️
        ┌─────────────────────────────────────────────────────────┐
        │         SYSTEM LAYER (Android Framework)                │
        ├─────────────────────────────────────────────────────────┤
        │                                                           │
        │  Android System Components                               │
        │  ├─ TelephonyManager (detects calls)                    │
        │  ├─ AudioRecorder (records audio)                       │
        │  ├─ Vibrator (vibration alerts)                         │
        │  ├─ MediaPlayer (sound alerts)                          │
        │  ├─ SharedPreferences (data storage)                    │
        │  ├─ Intent System (app communication)                   │
        │  └─ PermissionManager (handles permissions)             │
        │                                                           │
        │  External APIs (Optional)                                │
        │  ├─ Google Speech-to-Text API (transcription)          │
        │  ├─ Cloud Services (optional backup)                   │
        │  └─ Analytics Services (optional tracking)              │
        │                                                           │
        └─────────────────────────────────────────────────────────┘
                                    ↕️
                          MOBILE DEVICE
              (Phone hardware, sensors, network)
```

---

## 🔄 Data Flow Diagram

```
INCOMING CALL SCENARIO
══════════════════════

[Phone rings]
     ↓
[Android detects call]
     ↓
[CallDetectionService notified]
     ↓
[Service checks if protection enabled]
     ├─ YES → Create CallDetectionActivity
     └─ NO  → Let call through normally
     ↓
[CallDetectionActivity popup shown]
     ↓
[User taps YES]
     ↓
[CallMonitoringActivity starts]
     ↓
[TranscriptionService starts recording]
     ↓
[Audio streamed to transcription API]
     ↓
[Transcription received in real-time]
     ↓
     ├─ Send to CallMonitoringActivity (display)
     ├─ Send to ScamDetectionEngine (analysis)
     └─ Store in CallHistoryItem
     ↓
[ScamDetectionEngine analyzes text]
     ↓
     ├─ Search for keywords
     ├─ Count keywords found
     ├─ Calculate risk level
     └─ Return status (SAFE/WARNING/HIGH_RISK)
     ↓
     ├─ If SAFE → Continue monitoring normally
     ├─ If WARNING → Highlight keywords in UI
     └─ If HIGH_RISK → Trigger ScamAlertActivity
     ↓
[ScamAlertActivity opens]
     ↓
[AlertManager triggers]
     ├─ Screen turns RED
     ├─ Phone vibrates
     └─ Alarm sound plays
     ↓
[User sees: "SCAM ALERT - DO NOT SHARE OTP"]
     ↓
[User taps END CALL]
     ↓
     ├─ CallMonitoringActivity closes
     ├─ TranscriptionService stops
     └─ Call is ended
     ↓
[CallHistoryItem saved]
     ├─ Phone number
     ├─ Timestamp
     ├─ Status (BLOCKED_HIGH_RISK)
     └─ Detected keywords
     ↓
[MainActivity updated]
     ↓
[New history item shown in home screen]
     ↓
[User sees: "🚫 Unknown    Today 2:45 PM
             Call blocked - High risk"]
```

---

## 📊 Component Interaction Matrix

```
                 Who calls Who
                 
MainActivity
├─ calls → CallDetectionService (start/stop)
├─ calls → PreferencesManager (save/load)
├─ calls → CallHistoryItem (display data)
└─ displays → activity_main.xml

CallDetectionService
├─ calls → CallDetectionActivity (show popup)
└─ calls → TranscriptionService (start)

CallDetectionActivity
├─ calls → CallMonitoringActivity (if YES clicked)
└─ returns → CallDetectionService

CallMonitoringActivity
├─ calls → ScamDetectionEngine (analyze)
├─ calls → ScamAlertActivity (if danger detected)
├─ displays → TranscriptionService output
└─ displays → activity_call_monitoring.xml

TranscriptionService
├─ calls → ScamDetectionEngine (send text)
└─ notifies → CallMonitoringActivity (update UI)

ScamDetectionEngine
└─ returns → Risk level (SAFE/WARNING/HIGH_RISK)

AlertManager
├─ triggers → Vibrator (vibration)
├─ triggers → MediaPlayer (sound)
└─ calls → ScamAlertActivity (show alert)

ScamAlertActivity
├─ calls → AlertManager (start alerts)
└─ displays → activity_scam_alert.xml
```

---

## 🎯 File Dependencies

```
MainActivity.kt
├─ Depends on: CallDetectionService
├─ Depends on: CallHistoryItem
├─ Depends on: PreferencesManager
├─ Displays: activity_main.xml
└─ Uses colors: colors.xml, strings.xml

CallDetectionActivity.kt
├─ Depends on: CallDetectionService
├─ Triggers: CallMonitoringActivity
├─ Displays: activity_call_detection.xml
└─ Uses: strings.xml

CallMonitoringActivity.kt
├─ Depends on: TranscriptionService
├─ Depends on: ScamDetectionEngine
├─ Triggers: ScamAlertActivity
├─ Displays: activity_call_monitoring.xml
└─ Uses: colors.xml, strings.xml

ScamAlertActivity.kt
├─ Depends on: AlertManager
├─ Displays: activity_scam_alert.xml
└─ Uses: colors.xml, strings.xml

CallDetectionService.kt
├─ Triggers: CallDetectionActivity
├─ Starts: TranscriptionService
└─ Uses: AndroidManifest.xml (permissions)

TranscriptionService.kt
├─ Sends to: ScamDetectionEngine
├─ Notifies: CallMonitoringActivity
└─ Uses: android.media.AudioRecord

ScamDetectionEngine.kt
├─ Analyzes text
├─ Returns risk level
└─ Uses: keyword list (from strings.xml)

AlertManager.kt
├─ Uses: Vibrator
├─ Uses: MediaPlayer
└─ Uses: raw/alarm_sound.mp3

PreferencesManager.kt
└─ Uses: SharedPreferences

TextFormatting.kt
└─ Formats: Transcription text

CallHistoryItem.kt
└─ Data model for history display

Logger.kt
└─ Logs: Debug information
```

---

## 🌐 Permission Flow

```
AndroidManifest.xml declares permissions:
    ↓
┌─ READ_PHONE_STATE
│  └─ Used by: CallDetectionService
│     Purpose: Detect incoming calls
│
├─ READ_CALL_LOG
│  └─ Used by: CallDetectionService
│     Purpose: Access call history
│
├─ RECORD_AUDIO
│  └─ Used by: TranscriptionService
│     Purpose: Record call audio
│
├─ VIBRATE
│  └─ Used by: AlertManager
│     Purpose: Vibrate for alerts
│
└─ INTERNET
   └─ Used by: TranscriptionService
      Purpose: Send audio to transcription API

MainActivity requests permissions at runtime
    ↓
User grants/denies permissions
    ↓
App checks permission status
    ↓
Services proceed based on permissions
```

---

## 💾 Data Storage Flow

```
User Action
    ↓
    ├─ Button Clicked → MainActivity
    │  └─ Save: PreferencesManager
    │     ↓ Stored in: SharedPreferences
    │
    ├─ Call Detected → CallDetectionService
    │  └─ Create: CallHistoryItem
    │     ↓ Store in: Memory (future: Database)
    │
    └─ Text Analyzed → ScamDetectionEngine
       └─ Create: Alert with metadata
          ↓ Display in: ScamAlertActivity

Data Retrieval
    ↓
    ├─ App opens → MainActivity
    │  └─ Load: PreferencesManager
    │     ↓ From: SharedPreferences
    │
    ├─ Display status → MainActivity
    │  └─ Load: Saved preference
    │     ↓ Display: Status card
    │
    └─ Show history → MainActivity
       └─ Load: CallHistoryItems
          ↓ Display: History list
```

---

## 🔐 Security & Permissions

```
AndroidManifest.xml
└─ Declares what app needs

Runtime Permissions (Android 6.0+)
├─ MainActivity requests in onCreate()
├─ User sees permission dialog
├─ User grants or denies
└─ App checks each permission before use

Permission Checks
├─ READ_PHONE_STATE → Can detect calls?
├─ RECORD_AUDIO → Can record?
├─ READ_CALL_LOG → Can access history?
├─ VIBRATE → Can vibrate?
└─ INTERNET → Can connect?

Secure Storage
├─ SharedPreferences → Protected by Android
├─ No sensitive data in logs
├─ Call recordings deleted after analysis
└─ User controls all data
```

---

## 📈 Scalability Architecture

```
Current Implementation (Demo):
├─ Sample data in memory
├─ 4 sample history items
└─ Suitable for testing/demo

Future Enhancement (Production):
├─ Database (Room/SQLite)
│  ├─ Store call history
│  ├─ Store user settings
│  └─ Query historical data
│
├─ Cloud Sync (optional)
│  ├─ Backup to cloud
│  ├─ Multi-device sync
│  └─ Analytics
│
├─ ML/AI Integration
│  ├─ Improve detection accuracy
│  ├─ Add pattern recognition
│  └─ Learn from false positives
│
└─ RecyclerView (UI)
   ├─ Replace LinearLayout
   ├─ Better performance
   └─ Smooth scrolling
```

---

**This architecture shows how CodeShield is organized, how data flows through the system, and how all components work together!**
