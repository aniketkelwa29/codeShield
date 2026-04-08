# CodeShield - Call History UI Visual Reference

## 📱 New Home Screen Layout

```
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃ 8:07                              5G  ┃ (Status Bar)
┣━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┫
┃                                       ┃
┃ CodeShield              🛡️           ┃ (Header)
┃                                       ┃
┃ ┌─────────────────────────────────┐  ┃
┃ │ Status                          │  ┃ (Status Card)
┃ │ ● Protection is OFF             │  ┃
┃ └─────────────────────────────────┘  ┃
┃                                       ┃
┃ ┌─────────────────────────────────┐  ┃
┃ │ ENABLE PROTECTION               │  ┃ (Action Button)
┃ │ (Blue Button, 100dp)            │  ┃
┃ └─────────────────────────────────┘  ┃
┃                                       ┃
┃ Call History & Alerts               ┃ (Section Header)
┃                                       ┃
┃ ┌─────────────────────────────────┐  ┃
┃ │ Scrollable History Section▼     │  ┃ (400dp height)
┃ │                                 │  ┃ (Contains Items 1-4)
┃ │ 🚨 +91 9876543210... 2:45 PM   │  ┃
┃ │ Keywords: OTP, Bank Details    │  ┃ (Red Background)
┃ │                                 │  ┃
┃ │ ⚠️  +91 9123456789... 1:30 PM   │  ┃
┃ │ Keywords: PIN                  │  ┃ (Light Red)
┃ │                                 │  ┃
┃ │ ✅ Mom (Known Number) 9:15 AM   │  ┃
┃ │ No suspicious keywords         │  ┃ (Green)
┃ │                                 │  ┃
┃ │ 🚫 +91 9711223344... Yesterday  │  ┃
┃ │ Call blocked - High risk        │  ┃ (Dark Red)
┃ └─────────────────────────────────┘  ┃
┃                                       ┃
┃ 📊 Status Legend                     ┃ (Information)
┃ ✅ Safe - No keywords                ┃
┃ ⚠️ Warning - Some keywords           ┃
┃ 🚨 High Risk - Multiple keywords     ┃
┃ 🚫 Blocked - High risk call          ┃
┃                                       ┃
┃ Your safety is our priority...       ┃ (Footer)
┃                                       ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
```

---

## 🎨 Color-Coded History Items

### Item 1: High-Risk Suspicious Call
```
┌────────────────────────────────────────┐
│ 🚨 +91 9876543210        Today 2:45 PM │ ← Red icon, Black time
│ Keywords: OTP, Bank Details            │ ← Red text, Bold
└────────────────────────────────────────┘
Background: #FFE6E6 (Light Red)
Border: #FFCCCC (Red)
```

### Item 2: Single Keyword Warning
```
┌────────────────────────────────────────┐
│ ⚠️  +91 9123456789        Today 1:30 PM │ ← Orange icon
│ Keywords: PIN                          │ ← Orange text, Bold
└────────────────────────────────────────┘
Background: #FFE6E6 (Light Red)
Border: #FFCCCC (Red)
```

### Item 3: Safe Known Caller
```
┌────────────────────────────────────────┐
│ ✅ Mom (Known Number)    Today 9:15 AM  │ ← Green check, Black time
│ No suspicious keywords detected        │ ← Green text, Bold
└────────────────────────────────────────┘
Background: #E8F5E9 (Light Green)
Border: #C8E6C9 (Green)
```

### Item 4: Blocked High-Risk Call
```
┌────────────────────────────────────────┐
│ 🚫 +91 9711223344             Yesterday │ ← Blocked icon
│ Call blocked - High risk detected     │ ← Dark Red text, Bold
└────────────────────────────────────────┘
Background: #FFCCCC (Medium Red)
Border: #FF9999 (Darker Red)
```

---

## 📐 Layout Structure

```
ScrollView with Activity_Main
├── LinearLayout (Vertical, Centered)
│
├─ Header Section
│  └─ CodeShield Title + Shield Emoji
│
├─ Status Card
│  ├─ Status Label ("Status")
│  ├─ Visual Indicator (Red/Green Circle)
│  └─ Status Text ("Protection is OFF/ON")
│
├─ Action Button
│  └─ Enable/Disable Protection Button (100dp)
│
├─ History Section Header
│  └─ "Call History & Alerts" Text
│
├─ ScrollView (400dp height)
│  └─ LinearLayout (Vertical)
│     ├─ History Item 1
│     ├─ History Item 2
│     ├─ History Item 3
│     └─ History Item 4
│
├─ Legend Section
│  ├─ "📊 Status Legend" Header
│  ├─ ✅ Safe Explanation
│  ├─ ⚠️ Warning Explanation
│  ├─ 🚨 High Risk Explanation
│  └─ 🚫 Blocked Explanation
│
└─ Footer
   └─ Safety Message
```

---

## 🔍 Detailed Item Structure

Each history item contains:

```
Linear Layout (Horizontal)
├─ Color Background (Rounded, 12dp)
├─ Elevation (4dp shadow)
├─ Padding (15dp)
│
└─ Inner LinearLayout (Vertical, Weight=1)
   │
   ├─ Header Row (Horizontal)
   │  ├─ Icon (Emoji, 18sp)
   │  ├─ Phone Number (15sp, Bold)
   │  └─ Time (12sp, Gray)
   │
   └─ Details Row
      └─ Keywords or Status (12sp, Bold, Color-Coded)
```

---

## 🎨 Color Palette for History

| Element | Color | Hex |
|---------|-------|-----|
| **Safe Background** | Light Green | #E8F5E9 |
| **Safe Text** | Green | #4CAF50 |
| **Safe Border** | Medium Green | #C8E6C9 |
| **Warning Background** | Light Red | #FFE6E6 |
| **Warning Text** | Red | #FF0000 |
| **Warning Border** | Darker Red | #FFCCCC |
| **Blocked Background** | Medium Red | #FFCCCC |
| **Blocked Text** | Dark Red | #880000 |
| **Blocked Border** | Dark Red | #FF9999 |

---

## 📊 Typography for History Items

| Element | Size | Style | Color |
|---------|------|-------|-------|
| **Section Header** | 20sp | Bold | #333333 |
| **Phone Number** | 15sp | Bold | Status-Colored |
| **Time** | 12sp | Regular | #666666 |
| **Keywords/Status** | 12sp | Bold | Status-Colored |
| **Legend Header** | 16sp | Bold | #333333 |
| **Legend Text** | 13sp | Regular | #666666 |

---

## 📱 Responsive Behavior

### Extra Small Phone (4.5" - 5")
```
- History section height: 400dp (scrolls)
- Padding: 20dp horizontal
- Text sizes reduced slightly
- Items fully visible with scrolling
```

### Regular Phone (5" - 6")
```
- History section height: 400dp (scrolls)
- Padding: 20dp horizontal
- All text sizes normal
- About 2-3 items visible
```

### Large Phone (6"+ - 7")
```
- History section height: 400dp (scrolls)
- Padding: 20dp horizontal
- All items with proper spacing
- About 3-4 items visible
```

### Tablet (5"+ - 10"+)
```
- Full layout with proper scaling
- Good use of screen space
- Readable on all sizes
- Could show more if needed
```

---

## 🔄 Item Spacing

```
Header Section
    ↓ (30dp margin)
Status Card (25dp padding)
    ↓ (35dp margin)
Action Button (100dp height)
    ↓ (25dp margin)
History Header
    ↓ (15dp margin)
History ScrollView
├─ Item 1
├─ 12dp spacing
├─ Item 2
├─ 12dp spacing
├─ Item 3
├─ 12dp spacing
└─ Item 4
    ↓ (20dp margin)
Legend Section (20dp padding)
    ↓ (20dp margin)
Footer Text
```

---

## 📋 History Item Details

### Safe Call Item
```
Icon: ✅
Number Color: Green (#4CAF50)
Background: #E8F5E9
Text: "No suspicious keywords detected"
Format: Green text, Bold
Timestamp: Gray text
```

### Warning Call Item
```
Icon: ⚠️  (one keyword) or 🚨 (multiple)
Number Color: Red (#FF0000)
Background: #FFE6E6
Text: "Keywords: PIN" or "Keywords: OTP, Bank"
Format: Red text, Bold
Timestamp: Gray text
```

### Blocked Call Item
```
Icon: 🚫
Number Color: Dark Red (#880000)
Background: #FFCCCC
Text: "Call blocked - High risk detected"
Format: Dark Red text, Bold
Timestamp: Gray text
```

---

## 📐 KeyDimensions

```
Overall Padding: 20dp horizontal
Item Padding: 15dp
Card Corner Radius: 12dp
Icon Size: 18sp emoji
Phone Number Size: 15sp, Bold
Time Size: 12sp Regular
Keywords Size: 12sp Bold
Elevation: 4dp on items
History Height: 400dp (scrollable)
Item Spacing: 12dp between items
Status Indicator: 20dp circle
Button Height: 100dp
```

---

## 🎯 Information Architecture

```
SECTION 1: PROTECTION STATUS
↓
Section 2: QUICK ACTION
↓
SECTION 3: CALL HISTORY (Main Content)
├─ Item showing high-risk call
├─ Item showing warning call
├─ Item showing safe call
└─ Item showing blocked call
↓
SECTION 4: LEGEND (Explanation)
↓
SECTION 5: FOOTER (Call to Action)
```

---

## ✨ Visual Polish

**Shadows & Elevation:**
- Cards: 2-4dp elevation
- Buttons: 6dp elevation
- History items: 4dp elevation

**Rounded Corners:**
- All cards: 12dp
- All items: 12dp
- Maintains modern appearance

**Text Hierarchy:**
- Size variation (20sp → 12sp)
- Weight variation (Bold → Regular)
- Color variation (Dark → Light Gray)

**Spacing Consistency:**
- Horizontal: 20dp margins
- Vertical: 12-35dp margins
- Internal: 15dp padding

---

## 🚀 Scrolling Behavior

```
Total Content Height: User's visible area + ScrollView (400dp)

Minimum Visible Items: 2-3 items
Maximum Visible Items: ~4 items

If More Items:
├─ ScrollView handles overflow
├─ Smooth scrolling enabled
├─ Maintains padding
└─ Shows scroll indicator
```

---

## 🎬 User Interaction

**Visual Feedback:**
- Item background colors provide status clarity
- Icons are immediately recognizable
- Text colors match icon colors
- Time is clearly visible
- Keywords stand out

**Responsive Layout:**
- Adapts to screen size
- Maintains proportion
- Never overlaps
- Always readable
- Touch-friendly spacing

---

**Design Version**: 2.2
**Status**: ✅ Complete & Responsive
**Date**: April 8, 2026
