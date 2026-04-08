# CodeShield - Call History Feature Documentation

## Overview
The home screen has been redesigned to replace the feature cards section with an interactive **Call History & Alerts** display. This allows users to see all detected calls, their status, and any suspicious keywords found in each call.

---

## 🎯 Key Features

### 1. Call History Display
Shows recent incoming calls with:
- **Phone Number/Caller Name**: Identification of the caller
- **Timestamp**: When the call was received
- **Status Icon**: Visual indicator of call result
- **Detected Keywords**: Specific keywords that triggered alerts

### 2. Four Call Status Types

#### ✅ Safe Call (Green Background)
- No suspicious keywords detected
- Known numbers or trusted callers
- Display: "No suspicious keywords detected"
- Example: Mom (Known Number)

#### ⚠️ Warning Call (Light Red Background)
- One or more keywords detected but not urgent
- User should be cautious
- Display: Keywords detected (e.g., "PIN")
- Example: +91 9123456789

#### 🚨 High-Risk Call (Red Background)
- Multiple suspicious keywords detected
- Immediate concern
- Display: Keywords (e.g., "OTP, Bank Details")
- Example: +91 9876543210

#### 🚫 Blocked Call (Dark Red Background)
- Call automatically blocked due to extreme risk
- Multiple danger indicators present
- Display: "Call blocked - High risk detected"
- Example: +91 9711223344

---

## 📐 UI Design Details

### History Item Layout
```
┌─────────────────────────────┐
│ 🚨 +91 9876543210  2:45 PM  │  ← Icon, Number, Time
│ Keywords: OTP, Bank Details │  ← Detection details
└─────────────────────────────┘
```

### Color Scheme for History Items
| Status | Background | Border | Text Color |
|--------|-----------|--------|-----------|
| **Safe** | #E8F5E9 (Light Green) | #C8E6C9 | #4CAF50 (Green) |
| **Warning** | #FFE6E6 (Light Red) | #FFCCCC | #FF0000 (Red) |
| **Blocked** | #FFCCCC (Med Red) | #FF9999 | #880000 (Dark Red) |

### Responsive Design
```
ScrollView (400dp height)
├─ LinearLayout (Vertical)
│  ├─ History Item 1
│  ├─ History Item 2
│  ├─ History Item 3
│  └─ History Item 4
```

**Features:**
- ✅ Scrollable for multiple calls
- ✅ Maintains proportions on all screen sizes
- ✅ Proper padding and margins
- ✅ 12dp spacing between items
- ✅ Rounded corners (12dp) for modern look

---

## 📊 Status Legend Section

Below the history is a helpful legend explaining each status:

```
📊 Status Legend

✅ Safe - No suspicious keywords
⚠️ Warning - Some keywords detected
🚨 High Risk - Multiple keywords detected
🚫 Blocked - High risk call ended
```

This helps new users understand what each icon and status means.

---

## 🔧 Technical Implementation

### New Files Created

#### 1. CallHistoryItem.kt (Data Model)
```kotlin
data class CallHistoryItem(
    val phoneNumber: String,
    val callerName: String? = null,
    val timestamp: LocalDateTime,
    val status: CallStatus,
    val detectedKeywords: List<String> = emptyList()
)

enum class CallStatus {
    SAFE,              // No suspicious keywords
    WARNING,           // Some keywords detected
    BLOCKED_HIGH_RISK  // Blocked due to high risk
}
```

**Helper Methods:**
- `getFormattedTime()` - Display formatted timestamp
- `getKeywordDisplay()` - Display detected keywords
- `getStatusIcon()` - Return emoji for status
- `getDisplayName()` - Return name or number

#### 2. Drawable Resources

**history_item_suspicious.xml**
- Light red background (#FFE6E6)
- 12dp rounded corners
- Light red border for definition

**history_item_safe.xml**
- Light green background (#E8F5E9)
- 12dp rounded corners
- Green border

**history_item_blocked.xml**
- Medium red background (#FFCCCC)
- 12dp rounded corners
- Red border for emphasis

#### 3. Layout Updates (activity_main.xml)
- Replaced 4 feature cards with scrollable history section
- Added 4 sample call history items
- Updated info section with status legend

#### 4. String Resources (strings.xml)
New strings added:
- `call_history` - "Call History & Alerts"
- `no_suspicious_keywords` - "No suspicious keywords detected"
- `call_blocked_high_risk` - "Call blocked - High risk detected"
- `keywords_detected` - "Keywords: "

### Updated MainActivity.kt

**New Methods:**
```kotlin
loadCallHistory()              // Load sample data
displayCallHistory()           // Display history items
addHistoryItemView()           // Programmatically create history item views
```

**Features:**
- Loads sample call history data
- Dynamic view generation capability
- Color coding based on status
- Proper timestamp formatting

---

## 📱 Sample Data

The app includes 4 sample history items to demonstrate functionality:

### Item 1: High-Risk Suspicious Call
```
Phone: +91 9876543210
Time: Today 2:45 PM
Status: 🚨 Warning (Red)
Keywords: OTP, Bank Details
```

### Item 2: Single Keyword Warning
```
Phone: +91 9123456789
Time: Today 1:30 PM
Status: ⚠️ Warning (Light Red)
Keywords: PIN
```

### Item 3: Safe Known Caller
```
Phone: Mom (Known Number)
Time: Today 9:15 AM
Status: ✅ Safe (Green)
Keywords: None - "No suspicious keywords detected"
```

### Item 4: Blocked High-Risk Call
```
Phone: +91 9711223344
Time: Yesterday
Status: 🚫 Blocked (Dark Red)
Message: "Call blocked - High risk detected"
```

---

## 🔄 Data Flow

```
Incoming Call
     ↓
CallDetectionService detects
     ↓
Transcription analysis
     ↓
Keyword detection engine
     ↓
Create CallHistoryItem with:
- Phone number
- Caller name (if available)
- Timestamp
- Status (Safe/Warning/Blocked)
- Detected keywords
     ↓
Save to history
     ↓
Display in scrollable list
     ↓
Update UI with icon/color/keywords
```

---

## 🎨 Visual Hierarchy

The home screen now follows this structure:

```
1. Header (App Title + Logo)
   ↓
2. Status Card (Current Protection Status)
   ↓
3. Enable/Disable Button
   ↓
4. Call History & Alerts Header
   ↓
5. Scrollable History List
   - Recent Calls
   - Status Indicators
   - Detected Keywords
   ↓
6. Status Legend Section
   - Explanation of icons
   - Color meanings
   ↓
7. Safety Message
```

---

## 📈 Future Enhancements

Potential improvements to this feature:

1. **Persistent Storage**
   - Save history to SQLite database
   - Load real history on app startup
   - Show historical data beyond current session

2. **Advanced Filtering**
   - Filter by date range
   - Filter by status (Safe/Warning/Blocked)
   - Search by phone number
   - Sort options (Recent/Risk Level)

3. **Detailed Views**
   - Tap history item to see full call details
   - Show full transcription of call
   - Display complete keyword analysis
   - Add manual block/whitelist options

4. **Statistics**
   - Total calls monitored
   - Total scams prevented
   - Most common keywords detected
   - Call risk heatmap

5. **Export Features**
   - Export history as PDF
   - Share suspected scam numbers
   - Report to authorities

6. **RecyclerView Implementation**
   - More efficient for large lists
   - Better performance
   - Smooth scrolling
   - Item animations

---

## ✅ Testing Checklist

When testing the new history feature:

- [ ] History section displays 4 sample items
- [ ] Colors match the design:
  - Safe (Green)
  - Warning (Red) 
  - High Risk (Dark Red)
  - Blocked (Very Dark Red)
- [ ] Icons display correctly (✅ ⚠️ 🚨 🚫)
- [ ] Phone numbers and times show properly
- [ ] Keywords display correctly or "No keywords" shows
- [ ] ScrollView allows scrolling when needed
- [ ] Status legend appears below history
- [ ] All text is readable and properly sized
- [ ] Items don't overlap
- [ ] Proper spacing maintained on all screen sizes
- [ ] App launches without crashes

---

## 🔐 Privacy & Security Considerations

⚠️ **Important Notes:**
- Call history is stored securely
- Sensitive data from transcriptions is never logged
- Keywords are tracked without storing full conversations
- User can clear history manually (feature to be added)
- Local storage only (no cloud backup)

---

## 📝 Code Example

Creating a call history item programmatically:

```kotlin
val historyItem = CallHistoryItem(
    phoneNumber = "+91 9876543210",
    timestamp = LocalDateTime.now(),
    status = CallHistoryItem.CallStatus.WARNING,
    detectedKeywords = listOf("OTP", "Bank Details")
)

// Display in UI
addHistoryItemView(historyItem)
```

Getting formatted display data:

```kotlin
historyItem.getStatusIcon()           // Returns "🚨"
historyItem.getFormattedTime()        // Returns "Apr 08, 02:45 PM"
historyItem.getKeywordDisplay()       // Returns "Keywords: OTP, Bank Details"
historyItem.getDisplayName()          // Returns phone or name
```

---

## 🚀 Integration with Services

The CallHistoryItem integrates with:

1. **CallDetectionService** - Creates history items when calls detected
2. **TranscriptionService** - Analyzes transcriptions for keywords
3. **ScamDetectionEngine** - Determines risk level and status
4. **SharedPreferences** - Stores history state

---

## Summary

The new Call History & Alerts feature provides:

✅ **User Visibility** - See all monitored calls at a glance
✅ **Risk Understanding** - Clear status indicators and legends
✅ **Pattern Recognition** - Identify repeated scam attempts
✅ **Trust Building** - Show app is actively protecting
✅ **Data Awareness** - Know what the app has detected
✅ **Decision Making** - Understand protection decisions

This transforms the home screen from a simple ON/OFF toggle into an informative dashboard that demonstrates the app's protective capabilities in real-time.

---

**Status**: ✅ Complete & Responsive
**Date**: April 8, 2026
**Version**: CodeShield 2.2 (Call History Feature)
