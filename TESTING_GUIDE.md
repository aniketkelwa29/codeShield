# CodeShield - Testing Guide

## Testing Architecture

CodeShield uses a multi-layered testing approach:

1. **Unit Tests** - Individual component testing
2. **Integration Tests** - Activity and service interaction
3. **UI Tests** - User flow and layout verification
4. **Manual Tests** - Real-world scenarios

## Unit Tests

### Setting Up Unit Tests

Create unit tests in `app/src/test/java/com/codeshield/`

#### Example: ScamDetectionEngine Test

Create file: `app/src/test/java/com/codeshield/engine/ScamDetectionEngineTest.kt`

```kotlin
import org.junit.Test
import org.junit.Assert.*
import com.codeshield.engine.ScamDetectionEngine

class ScamDetectionEngineTest {

    private val engine = ScamDetectionEngine()

    @Test
    fun testOTPDetection() {
        val result = engine.detectSuspiciousContent("Can you provide your OTP?")
        assertNotNull(result)
        assertTrue(result!!.detected)
        assertEquals(ScamDetectionEngine.SuspiciousSeverity.CRITICAL, result.severity)
    }

    @Test
    fun testPINDetection() {
        val result = engine.detectSuspiciousContent("Enter your PIN number")
        assertNotNull(result)
        assertTrue(result!!.detected)
    }

    @Test
    fun testNormalConversation() {
        val result = engine.detectSuspiciousContent("Would you like to schedule a meeting?")
        assertNull(result)
    }

    @Test
    fun testMultipleSuspiciousKeywords() {
        val result = engine.detectSuspiciousContent(
            "Please send money urgently and don't tell anyone"
        )
        assertNotNull(result)
        assertEquals(ScamDetectionEngine.SuspiciousSeverity.HIGH, result!!.severity)
        assertTrue(result.keywords.size >= 2)
    }
}
```

### Running Unit Tests

```bash
# Run all unit tests
./gradlew test

# Run specific test
./gradlew test --tests "com.codeshield.engine.ScamDetectionEngineTest"

# Run with logging
./gradlew test --info
```

### Test Coverage

To generate code coverage report:

```bash
./gradlew testDebugUnitTestCoverage
```

Report location: `app/build/reports/jacoco/testDebugUnitTestCoverage/html/index.html`

## Integration Tests

Create integration tests in `app/src/androidTest/java/com/codeshield/`

### Example: MainActivity Integration Test

Create file: `app/src/androidTest/java/com/codeshield/MainActivityTest.kt`

```kotlin
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.rule.ActivityTestRule
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import com.codeshield.MainActivity
import com.codeshield.R

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityTestRule(MainActivity::class.java)

    @Test
    fun testToggleProtectionButton() {
        // Check initial state
        onView(withId(R.id.status_text))
            .check(matches(withText(R.string.protection_disabled)))
        
        // Click toggle button
        onView(withId(R.id.toggle_protection_btn))
            .perform(click())
        
        // Verify protection is enabled
        onView(withId(R.id.status_text))
            .check(matches(withText(R.string.protection_enabled)))
    }

    @Test
    fun testButtonVisibility() {
        onView(withId(R.id.toggle_protection_btn))
            .check(matches(isDisplayed()))
    }
}
```

### Running Integration Tests

```bash
# Requires connected device or emulator
./gradlew connectedAndroidTest

# Run specific test
./gradlew connectedAndroidTest --tests "com.codeshield.MainActivityTest"
```

## UI Tests (Espresso)

### Common Espresso Patterns

#### Finding Views
```kotlin
onView(withId(R.id.status_text))
onView(withText("Enable Protection"))
onView(withContentDescription("Toggle Button"))
```

#### Performing Actions
```kotlin
.perform(click())
.perform(typeText("text"))
.perform(longClick())
.perform(scroll())
```

#### Verifying State
```kotlin
.check(matches(isDisplayed()))
.check(matches(withText("Expected Text")))
.check(matches(isEnabled()))
.check(matches(withTextColor(Color.RED)))
```

## Manual Testing Scenarios

### Test Case 1: App Launch & Permissions
**Objective**: Verify app launches and requests permissions correctly

**Steps**:
1. Uninstall app: `adb uninstall com.codeshield`
2. Install and launch app
3. Accept/deny permission prompts
4. Verify app state after each decision

**Expected Result**: App loads home screen regardless of permission choices

---

### Test Case 2: Protection Toggle
**Objective**: Verify protection can be enabled/disabled

**Steps**:
1. Launch app
2. Tap "Enable Protection" button
3. Verify UI updates (button text, status color change)
4. Verify `CallDetectionService` starts (check: `adb shell ps | grep codeshield`)
5. Tap "Disable Protection"
6. Verify service stops

**Expected Result**: 
- Button text changes between "Enable" and "Disable"
- Status text color changes between red and green
- Service lifecycle matches toggle state

---

### Test Case 3: Simulated Incoming Call
**Objective**: Verify call detection overlay appears

**Prerequisites**: Protection is ENABLED

**Steps**:
1. Call the device from another phone
2. Observe CallDetectionActivity overlay appears
3. Verify YES/NO buttons are visible
4. Tap NO - verify overlay dismisses
5. Call again, tap YES - verify proceeds to monitoring

**Expected Result**: 
- Overlay appears for every incoming call
- Buttons are large and easily clickable
- Navigation works as expected

---

### Test Case 4: Transcription & Keyword Detection
**Objective**: Verify keywords are highlighted correctly

**Prerequisites**: 
- CallMonitoringActivity is open
- User accepted protection for call

**Steps**:
1. Simulate conversation with keywords:
   - "Can you share your OTP?"
   - "What is your bank account number?"
   - "Please enter your PIN"
2. Observe transcription text appearing
3. Verify keywords highlighted in RED
4. Verify non-sensitive text remains BLACK

**Expected Result**: 
- Only sensitive keywords (OTP, PIN, bank details) appear in red
- Rest of text remains normal color
- Transcription updates in real-time

---

### Test Case 5: Scam Alert Triggering
**Objective**: Verify alert screen appears with correct behavior

**Prerequisites**: 
- Monitoring a call
- Conversation contains critical keywords

**Steps**:
1. During call monitoring, speak/type with keywords:
   - "OTP" or "PIN" or "CVV"
2. Observe full-screen red alert appears
3. Verify alert details:
   - Red background color (#FF0000)
   - White large text
   - Two large buttons ("End Call" and "Ignore")
4. Verify multi-sensory alert:
   - Device vibrates
   - Alert sound plays (if sound enabled)
5. Tap "End Call" - verify app returns to home
6. Trigger alert again, tap "Ignore" - verify continues monitoring

**Expected Result**: 
- Alert screen immediately becomes active
- All visual, haptic, and audio alerts trigger
- Buttons respond immediately to taps
- Appropriate action taken based on button selection

---

### Test Case 6: Color & Contrast
**Objective**: Verify app is readable by elderly users

**Steps**:
1. Test in bright lighting conditions
2. Test in dark lighting conditions
3. Check all text is readable
4. Check all buttons are clearly distinguished
5. Use color blindness simulator if possible

**Expected Result**: 
- Text is readable in all lighting conditions
- Colors have sufficient contrast (WCAG AA standard)
- High contrast blue and red are easily distinguishable

---

### Test Case 7: Button Accessibility
**Objective**: Verify buttons are easy to tap

**Steps**:
1. Measure button sizes (should be 80-100dp minimum)
2. Test tapping with:
   - Fingertip
   - Knuckle
   - Stylus
3. Verify all buttons in different activities respond

**Expected Result**: 
- All buttons respond to light taps
- No accidental double-taps needed
- Consistent button sizing across app

---

### Test Case 8: Permissions Handling
**Objective**: Verify app handles missing permissions gracefully

**Prerequisites**: Device running Android 6.0+

**Steps**:
1. Settings → Apps → CodeShield → Permissions
2. Revoke specific permissions one by one:
   - Phone
   - Microphone
   - Calendar (not required)
3. Try to use affected features
4. Note any crashes or error messages

**Expected Result**: 
- No crashes when permissions are revoked
- Clear user messaging about what's disabled
- Option to request permission again

---

### Test Case 9: State Persistence
**Objective**: Verify app state survives app restart

**Steps**:
1. Enable protection
2. Go to home screen
3. Close app (kill process): `adb shell am force-stop com.codeshield`
4. Reopen app
5. Verify protection is still enabled

**Expected Result**: 
- Protection state is saved
- Status indicator shows correct state on app restart

---

### Test Case 10: Performance Under Load
**Objective**: Verify app doesn't lag during use

**Steps**:
1. Enable protection
2. Generate 10 consecutive simulated calls
3. Monitor performance:
   - Check response time between events
   - Monitor for jank/stuttering
   - Check memory usage: `adb shell dumpsys meminfo com.codeshield`
4. Continuous 10-minute simulation
5. Check battery drain

**Expected Result**: 
- No lag or stuttering
- Memory usage stays under 50MB
- Battery usage is reasonable (< 2% per hour when idle)

---

## Accessibility Testing

### Screen Reader Testing
```bash
# Enable TalkBack (for blind users)
1. Settings → Accessibility → TalkBack
2. Enable TalkBack
3. Navigate app using gestures
4. Verify all elements are readable
```

### Large Text Testing
```bash
# Enable large text
1. Settings → Display → Font size → Large
2. Verify app adapts to font size change
3. Check no text is cut off
```

### High Contrast Testing
```kotlin
// Simulate high contrast mode
1. Settings → Accessibility → High contrast (if available on device)
2. Verify colors remain distinguishable
```

## Performance Testing

### CPU Profiling
```bash
./gradlew profileRelease
```

Check: `app/build/outputs/profiling/release/`

### Memory Testing
```bash
./gradlew instrumentedTest --profiling
```

### Battery Drain
Use Android Studio's Battery Profiler:
1. Run → Profile
2. Select target
3. Monitor Battery tab

## Debugging Tips

### View Logs
```bash
# All CodeShield logs
adb logcat | grep CodeShield

# Verbose output
adb logcat *:V | grep CodeShield

# Save to file
adb logcat > logs.txt
```

### Debug Database
```bash
# Access SharedPreferences
adb shell
run-as com.codeshield
cat /data/data/com.codeshield/shared_prefs/CodeShield.xml
exit
```

### Android Studio Debugger
1. Set breakpoint in code (click line number)
2. Run app in debug mode: **Run → Debug 'app'**
3. Execution pauses at breakpoint
4. Inspect variables in Variables pane

## Continuous Integration (CI)

### GitHub Actions Example

Create `.github/workflows/tests.yml`:

```yaml
name: Android Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK
        uses: actions/setup-java@v2
        with:
          java-version: '11'
      - name: Run tests
        run: ./gradlew test
      - name: Upload coverage
        uses: codecov/codecov-action@v2
```

## Test Status Dashboard

Track test results with:
- **Firebase Test Lab** (Google's cloud testing)
- **BrowserStack** (Real device testing)
- **Sauce Labs** (CI/CD integration)

---

**Testing is crucial for elderly users!** Thoroughly test all flows and edge cases.
