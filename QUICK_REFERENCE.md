# CodeShield - Quick Reference Guide

## 📚 File Categories & Their Purposes (Simplified)

### 🖥️ FRONTEND FILES (What User Sees)

#### Activities (Screens)
| File | Shows | What Happens |
|------|-------|--------------|
| `MainActivity.kt` | Home screen | Shows status, history, enables protection |
| `CallDetectionActivity.kt` | Popup | "Enable protection for this call?" popup |
| `CallMonitoringActivity.kt` | Transcription | Shows real-time call conversation |
| `ScamAlertActivity.kt` | Red alert | "SCAM ALERT - DO NOT SHARE OTP!" |

#### Layouts (Screen Designs)
| File | Designs |
|------|---------|
| `activity_main.xml` | Home screen layout |
| `activity_call_detection.xml` | Popup layout |
| `activity_call_monitoring.xml` | Live transcription layout |
| `activity_scam_alert.xml` | Alert screen layout |

#### Resources
| File | Contains |
|------|----------|
| `colors.xml` | All colors used in app |
| `strings.xml` | All text/labels used in app |
| Drawable files | Buttons, backgrounds, shapes |

---

### ⚙️ BACKEND FILES (How It Works)

#### Services (Background Workers)
| File | Job |
|------|-----|
| `CallDetectionService.kt` | Listens for incoming calls 24/7 |
| `TranscriptionService.kt` | Records audio and converts to text |

#### Engines (Smart Brains)
| File | Does |
|------|------|
| `ScamDetectionEngine.kt` | Analyzes text and finds dangerous keywords |

#### Managers (Helpers)
| File | Handles |
|------|---------|
| `AlertManager.kt` | Vibration and sound alerts |
| `PreferencesManager.kt` | Saves user settings |
| `TextFormatting.kt` | Formats text for display |
| `Logger.kt` | Logs debug information |

#### Data Models
| File | Holds |
|------|-------|
| `CallHistoryItem.kt` | Information about one call |

---

### 📋 CONFIGURATION FILES

| File | What It Does |
|------|--------------|
| `AndroidManifest.xml` | Tells Android what the app needs |
| `build.gradle` | Build configuration |
| `settings.gradle` | Project settings |

---

## 🎯 Quick Understanding: The 3 Main Layers

```
┌──────────────────────────────────────────┐
│ LAYER 1: USER INTERFACE (Frontend)       │
│ What the user sees and touches            │
│                                            │
│ MainActivity, Activities, Layouts         │
│ Colors, Strings, Drawables               │
│                                            │
│ Files: *.kt (Activities)                 │
│        *.xml (Layouts)                   │
│        *.xml (Resources)                 │
└──────────────────────────────────────────┘
           Created by: Frontend Developers
           Tools: Android Studio Designer
           Language: Kotlin + XML


┌──────────────────────────────────────────┐
│ LAYER 2: LOGIC & PROCESSING (Backend)    │
│ How the app works behind the scenes       │
│                                            │
│ Services, Engines, Managers              │
│ Data flow, Decision making               │
│                                            │
│ Files: *Service.kt                       │
│        *Engine.kt                        │
│        *Manager.kt                       │
└──────────────────────────────────────────┘
        Created by: Backend Developers
        Tools: Text Editor, Terminal
        Language: Kotlin


┌──────────────────────────────────────────┐
│ LAYER 3: ANDROID SYSTEM (Framework)      │
│ Core Android features we use              │
│                                            │
│ Call Detection, Audio Recording          │
│ Permissions, Storage                     │
│ Vibration, Sound                         │
│                                            │
│ Built into Android OS                    │
└──────────────────────────────────────────┘
        Provided by: Android OS
        Can't modify: These are system APIs
        Language: Java (Android Framework)
```

---

## 📖 File Reading Guide

### To Understand What Each Screen Does:
```
1. Open MainActivity.kt
   ├─ Look at onCreate() method
   ├─ See what views it initializes
   └─ Understand the flow

2. Open activity_main.xml
   ├─ See the visual structure
   ├─ Understand positioning
   └─ See what elements exist

3. Look at related resources:
   ├─ colors.xml (what colors are used)
   ├─ strings.xml (what text is used)
   └─ drawable files (what shapes/buttons)
```

### To Understand How Call Detection Works:
```
1. Start with CallDetectionService.kt
   ├─ See how it listens for calls
   └─ See what it does when call detected

2. Then look at CallDetectionActivity.kt
   ├─ See what popup it shows
   └─ See how user input is handled

3. Check AndroidManifest.xml
   └─ See what permissions are needed
```

### To Understand How Scam Detection Works:
```
1. Start with TranscriptionService.kt
   ├─ See how audio is recorded
   └─ See how text is generated

2. Look at ScamDetectionEngine.kt
   ├─ See what keywords are detected
   ├─ See how risk is calculated
   └─ See what result is returned

3. Check ScamAlertActivity.kt
   └─ See how alert is displayed
```

---

## 🔍 How to Find Things

### "Where is the home screen code?"
```
→ MainActivity.kt (handles logic)
→ activity_main.xml (handles layout)
→ colors.xml (handles colors)
→ strings.xml (handles text)
→ drawable files (handle shapes/buttons)
```

### "Where is the protection enabled/disabled logic?"
```
→ MainActivity.kt, updateUI() method
→ MainActivity.kt, toggleButton click listener
→ PreferencesManager.kt (saves the preference)
→ activity_main.xml (shows ON/OFF status)
```

### "Where is the call detection logic?"
```
→ CallDetectionService.kt (detects calls)
→ CallDetectionActivity.kt (shows popup)
→ AndroidManifest.xml (declares permissions)
```

### "Where is the transcription logic?"
```
→ TranscriptionService.kt (records and converts)
→ CallMonitoringActivity.kt (displays text)
→ activity_call_monitoring.xml (layout)
```

### "Where is the keyword detection logic?"
```
→ ScamDetectionEngine.kt (analyzes text)
→ TextFormatting.kt (highlights keywords)
→ strings.xml (defines keywords list)
→ ScamAlertActivity.kt (shows alert)
```

### "Where is the vibration and sound?"
```
→ AlertManager.kt (triggers alerts)
→ ScamAlertActivity.kt (calls AlertManager)
→ AndroidManifest.xml (vibrate permission)
```

---

## 🏃 How to Execute (Step by Step)

### Step 1: Prepare Environment
```
✓ Install Android Studio
✓ Install Android SDK
✓ Connect phone OR start emulator
```

### Step 2: Open Project
```
1. Open Android Studio
2. File → Open
3. Select /Users/aniketkelwa/Documents/GitHub/codeShield
4. Wait for Gradle sync
```

### Step 3: Build App
```
1. Build → Make Project (or Ctrl+F9)
2. Watch for any errors
3. Should show "Build Successful"
```

### Step 4: Run App
```
1. Select device/emulator (top toolbar)
2. Click green Run button (or Shift+F10)
3. App installs and launches
```

### Step 5: Test Features
```
✓ See home screen with call history
✓ Tap "ENABLE PROTECTION" button
✓ See status change to ON
✓ Button changes to red
✓ Scroll down to see status legend
✓ Observe all 4 history items displayed
```

---

## 🧪 How to Test Each Feature

### Test 1: Home Screen Display
```
1. Open app
2. See: CodeShield title, status card, history
3. Verify: All text readable, colors correct
```

### Test 2: Enable/Disable Protection
```
1. Tap "ENABLE PROTECTION" button
2. Verify: Status changes to "ON" (green)
3. Verify: Button changes to "DISABLE PROTECTION" (red)
4. Tap again
5. Verify: Status changes to "OFF" (red)
6. Verify: Button changes to "ENABLE PROTECTION" (blue)
```

### Test 3: Call History Display
```
1. Scroll down on home screen
2. See: "Call History & Alerts" section
3. Verify: 4 sample history items visible
4. Check colors:
   ✅ Green for safe call
   ⚠️ Light red for warning
   🚨 Red for high risk
   🚫 Dark red for blocked
```

### Test 4: Status Legend
```
1. Scroll to bottom
2. See: "📊 Status Legend"
3. Verify: 4 items with explanations
4. Check all icons displayed correctly
```

### Test 5: Screen Responsiveness
```
1. Rotate phone (portrait to landscape)
2. Verify: Layout adjusts properly
3. Verify: No overlapping elements
4. Verify: All text still readable
5. Verify: All buttons still accessible
```

---

## 🐛 Debugging Help

### App Crashes on Startup?
```
Check:
1. AndroidManifest.xml for errors
2. build.gradle for dependency issues
3. MainActivity.kt for null pointer exceptions
4. XML layout files for syntax errors
```

### Call Detection Not Working?
```
Check:
1. Permissions declared in AndroidManifest.xml
2. Permissions granted in app settings
3. CallDetectionService.kt logic
4. Phone has incoming call capability
```

### Transcription Not Showing?
```
Check:
1. RECORD_AUDIO permission granted
2. TranscriptionService.kt implementation
3. CallMonitoringActivity.kt display logic
4. Audio input not blocked
```

### History Not Displaying?
```
Check:
1. CallHistoryItem.kt data structure
2. MainActivity.kt loadCallHistory() method
3. activity_main.xml layout structure
4. history_container view exists
```

---

## 📝 Common File Patterns

### Activity Pattern
```kotlin
class MyActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my)  // Link to XML
        
        // Initialize views
        val myButton = findViewById(R.id.my_button)
        
        // Set click listeners
        myButton.setOnClickListener {
            // Handle click
        }
    }
}
```

### Service Pattern
```kotlin
class MyService : Service() {
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY  // Keep running in background
    }
    
    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}
```

### Engine Pattern
```kotlin
class MyEngine {
    fun analyze(input: String): Result {
        // Process input
        // Return result
        return Result(...)
    }
}
```

### Manager Pattern
```kotlin
object MyManager {
    fun doSomething() {
        // Helper functionality
    }
}
```

---

## 🎓 Learning Path

### Day 1: Frontend
```
1. Read: MainActivity.kt
2. Read: activity_main.xml
3. Study: How UI elements are positioned
4. Practice: Make small UI changes
```

### Day 2: Backend Services
```
1. Read: CallDetectionService.kt
2. Read: TranscriptionService.kt
3. Study: How background work happens
4. Practice: Add logging to services
```

### Day 3: Logic & Processing
```
1. Read: ScamDetectionEngine.kt
2. Read: AlertManager.kt
3. Study: How decisions are made
4. Practice: Modify keyword list
```

### Day 4: Data Management
```
1. Read: CallHistoryItem.kt
2. Read: PreferencesManager.kt
3. Study: How data is stored
4. Practice: Add new data field
```

### Day 5: Integration
```
1. Study: How all files work together
2. Trace: Complete call detection flow
3. Practice: Make end-to-end changes
4. Test: Everything still works
```

---

## ✅ Pre-Execution Checklist

Before building and running:

- [ ] Java installed and available
- [ ] Android Studio installed
- [ ] Project cloned/opened successfully
- [ ] Gradle sync completed
- [ ] No IDE errors shown
- [ ] SDK tools installed
- [ ] Device/emulator ready
- [ ] USB debugging enabled (if physical device)

---

## 🚀 Ready to Execute!

### To get the app running right now:

```bash
# Step 1: Navigate to project
cd /Users/aniketkelwa/Documents/GitHub/codeShield

# Step 2: Build
./gradlew build

# Step 3: See result
# If successful:
#   ✓ BUILD SUCCESSFUL message
# If failed:
#   ✓ Check error messages
#   ✓ Fix issues
#   ✓ Try building again

# Step 4: Run in Android Studio
# 1. Open Android Studio
# 2. Click the Run button
# 3. Wait for app to install and launch
```

That's it! The app will show the home screen with:
- 📊 Protection status card
- 🔘 Enable/Disable button
- 📞 Call history with 4 sample items
- 📋 Status legend

**Everything is ready. Just build and run!**
