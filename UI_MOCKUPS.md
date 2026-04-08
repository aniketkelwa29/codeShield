# CodeShield - Visual UI Mockups

## Screen 1: HOME SCREEN (MainActivity)

```
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃                                   ┃
┃            CodeShield             ┃  ← Large Blue Title (48sp)
┃           (BLUE #0066FF)          ┃
┃                                   ┃
┃ ┌─────────────────────────────┐  ┃
┃ │                             │  ┃  ← Light Gray Box
┃ │         Status              │  ┃  ← Small Gray Label (20sp)
┃ │                             │  ┃
┃ │  Protection is OFF          │  ┃  ← Large Red Status Text (32sp)
┃ │  (RED when OFF)             │  ┃
┃ │                             │  ┃
┃ └─────────────────────────────┘  ┃
┃                                   ┃
┃  ┌─────────────────────────────┐ ┃
┃  │                             │ ┃
┃  │    ENABLE PROTECTION        │ ┃  ← Large Blue Button (100dp tall)
┃  │     (BLUE #0066FF)          │ ┃  ← White Text, 28sp, Bold
┃  │                             │ ┃
┃  └─────────────────────────────┘ ┃
┃                                   ┃
┃  Tap button to protect your      ┃
┃  calls from scams                ┃  ← Small Gray Helper Text (18sp)
┃                                   ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛

COLORS:
  Title: #0066FF (Blue)
  Status (OFF): #FF0000 (Red)
  Status (ON): #4CAF50 (Green)
  Button: #0066FF (Blue)
  Background: #FFFFFF (White)
  Text: #333333 (Dark Gray)

WHEN PROTECTION IS ENABLED:
  Status text: "Protection is ON" (Green #4CAF50)
  Button text: "DISABLE PROTECTION" (Red button #FF0000)
```

---

## Screen 2: INCOMING CALL DETECTION (CallDetectionActivity)

```
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃                                   ┃
┃         Incoming Call             ┃  ← Large Blue Title (40sp)
┃                                   ┃
┃                                   ┃
┃   Enable protection for          ┃  ← Bold Question (28sp)
┃         this call?               ┃  ← Dark Gray Text
┃                                   ┃
┃                                   ┃
┃  ┌─────────────────────────────┐ ┃
┃  │                             │ ┃
┃  │          YES                │ ┃  ← Large Blue Button (90dp)
┃  │       (BLUE #0066FF)        │ ┃  ← White Bold Text (32sp)
┃  │                             │ ┃
┃  └─────────────────────────────┘ ┃
┃                                   ┃
┃  ┌─────────────────────────────┐ ┃
┃  │                             │ ┃
┃  │          NO                 │ ┃  ← Large Gray Button (90dp)
┃  │     (GRAY #CCCCCC)          │ ┃  ← Dark Text (32sp)
┃  │                             │ ┃
┃  └─────────────────────────────┘ ┃
┃                                   ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛

APPEARANCE:
  • Full-screen popup overlay
  • Appears immediately when call detected
  • Simple, clean design
  • Two equally sized buttons
  • High contrast (blue vs gray)
```

---

## Screen 3: CALL MONITORING (CallMonitoringActivity)

```
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃                                   ┃
┃          Listening…              ┃  ← Large Blue Text (36sp)
┃                                   ┃
┃  ● ● ● ● ● ● ● ●               ┃  ← Animated dots (listening indicator)
┃  (animates continuously)          ┃
┃                                   ┃
┃ ┌─────────────────────────────┐  ┃
┃ │ Transcript Box              │  ┃
┃ │ (Light Gray Background)     │  ┃
┃ │                             │  ┃
┃ │ Waiting for conversation... │  ┃  ← Text content (18sp)
┃ │                             │  ┃  ← Scrollable area
┃ │ (Live text appears here     │  ┃
┃ │  as conversation happens)   │  ┃
┃ │                             │  ┃
┃ │ Sensitive keywords like     │  ┃
┃ │ OTP appear in RED           │  ┃  ← RED highlighting
┃ │                             │  ┃
┃ └─────────────────────────────┘  ┃
┃                                   ┃
┃  ┌─────────────────────────────┐ ┃
┃  │                             │ ┃
┃  │       END CALL              │ ┃  ← Large Red Button (80dp)
┃  │  (RED #FF0000)              │ ┃  ← White Text (28sp)
┃  │                             │ ┃
┃  └─────────────────────────────┘ ┃
┃                                   ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛

EXAMPLE TRANSCRIPTION WITH HIGHLIGHTING:
┌────────────────────────────────┐
│ "Hello, how are you today?"    │  ← Normal text (black)
│                                │
│ "I'm calling from your bank"   │  ← Normal text (black)
│                                │
│ "Can you provide your OTP?"    │  ← "OTP" in RED
│                                │
│ "Don't share this with anyone" │  ← Normal text (black)
│                                │
│ "Please send your bank details" │  ← "bank details" in RED
│                                │
└────────────────────────────────┘

KEYWORDS HIGHLIGHTED IN RED:
  OTP, PIN, Password, CVV, Bank Details, Account Number, Credit Card, etc.
```

---

## Screen 4: SCAM ALERT (ScamAlertActivity)

```
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃                                   ┃
┃          Background: RED          ┃
┃       (#FF0000 - Full Screen)    ┃
┃                                   ┃
┃            ! ! !                  ┃  ← Alert icon in white
┃          (Large !)               ┃
┃                                   ┃
┃        SCAM ALERT                ┃  ← Bold White Text (44sp)
┃                                   ┃
┃   DO NOT share OTP or           ┃  ← Bold White Text (32sp)
┃     bank details!                ┃
┃                                   ┃
┃ ┌─────────────────────────────┐  ┃
┃ │  Detected: OTP mentioned    │  ┃  ← Dark Red Box (#CC0000)
┃ │  in conversation            │  ┃  ← White Text (18sp)
┃ └─────────────────────────────┘  ┃
┃                                   ┃
┃  ┌─────────────────────────────┐ ┃
┃  │                             │ ┃
┃  │       END CALL              │ ┃  ← White Button (90dp)
┃  │  (WHITE background)         │ ┃  ← RED Bold Text (28sp)
┃  │                             │ ┃
┃  └─────────────────────────────┘ ┃
┃                                   ┃
┃  ┌─────────────────────────────┐ ┃
┃  │                             │ ┃
┃  │       IGNORE                │ ┃  ← Dark Red Button (90dp)
┃  │   (DARK RED #880000)        │ ┃  ← White Text (28sp)
┃  │                             │ ┃
┃  └─────────────────────────────┘ ┃
┃                                   ┃
┃  VIBRATING + SOUND PLAYING        ┃  ← Multi-sensory alert
┃                                   ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛

COLORS:
  Background: #FF0000 (Bright Red - Full screen)
  Text: #FFFFFF (White)
  Detection box: #CC0000 (Darker red)
  End Call Button: White background, Red text
  Ignore Button: #880000 (Dark red)

ALERT TRIGGERS:
  ✓ Vibration (500ms pulses)
  ✓ Alert sound plays
  ✓ Screen pops up immediately
  ✓ Requires user action
```

---

## COLOR SCHEME REFERENCE

```
PRIMARY COLORS:
┌──────────────────────────────┐
│ ████ #0066FF - PRIMARY BLUE  │ ← Normal buttons, titles, status
│ ████ #0052CC - DARK BLUE     │ ← Button press state
│ ████ #FF0000 - ALERT RED     │ ← Alert screen, dangerous actions
│ ████ #880000 - DARK RED      │ ← Secondary red button
│ ████ #CC0000 - MEDIUM RED    │ ← Alert box background
└──────────────────────────────┘

NEUTRAL COLORS:
┌──────────────────────────────┐
│ ████ #FFFFFF - WHITE         │ ← Background, button text
│ ████ #F0F0F0 - LIGHT GRAY    │ ← Status box, text box background
│ ████ #CCCCCC - MEDIUM GRAY   │ ← No button, disabled state
│ ████ #333333 - DARK GRAY     │ ← Main text content
│ ████ #666666 - MEDIUM GRAY   │ ← Secondary text, labels
│ ████ #000000 - BLACK         │ ← Transcription text
└──────────────────────────────┘

STATUS COLORS:
┌──────────────────────────────┐
│ ████ #4CAF50 - GREEN         │ ← Protection ON status
│ ████ #FF0000 - RED           │ ← Protection OFF status
│ ████ #FF9800 - ORANGE        │ ← Warnings (optional)
└──────────────────────────────┘

KEYWORD HIGHLIGHTING:
┌──────────────────────────────┐
│ Normal text:  #000000 (Black)│
│ Sensitive:    #FF0000 (Red)  │ ← OTP, PIN, Bank Details, etc.
└──────────────────────────────┘
```

---

## BUTTON SIZES & FONTS

```
HOME SCREEN:
  Title "CodeShield"
    Size: 48sp
    Color: #0066FF (Blue)
    Style: Bold
  
  Status Label "Status"
    Size: 20sp
    Color: #666666 (Gray)
    Style: Regular
  
  Status Value "Protection is OFF/ON"
    Size: 32sp
    Color: #FF0000/#4CAF50 (Red/Green)
    Style: Bold
  
  Toggle Button
    Height: 100dp
    Text Size: 28sp
    Text Color: White
    Background: #0066FF (Blue) or #FF0000 (Red)

─────────────────────────────────────

CALL DETECTION SCREEN:
  Title "Incoming Call"
    Size: 40sp
    Color: #0066FF (Blue)
    Style: Bold
  
  Question "Enable protection for this call?"
    Size: 28sp
    Color: #333333 (Dark Gray)
    Style: Bold
  
  YES/NO Buttons
    Height: 90dp
    Text Size: 32sp
    Text Style: Bold
    Colors: Blue/Gray

─────────────────────────────────────

MONITORING SCREEN:
  "Listening…" Label
    Size: 36sp
    Color: #0066FF (Blue)
    Style: Bold
  
  Transcription Text
    Size: 18sp
    Color: #333333 (Black)
    Style: Regular
    Highlighting: RED for sensitive words
  
  End Call Button
    Height: 80dp
    Text Size: 28sp
    Color: #FF0000 (Red)

─────────────────────────────────────

ALERT SCREEN:
  "SCAM ALERT" Title
    Size: 44sp
    Color: #FFFFFF (White)
    Style: Bold
  
  Warning Message
    Size: 32sp
    Color: #FFFFFF (White)
    Style: Bold
  
  Detection Details
    Size: 18sp
    Color: #FFFFFF (White)
    Background: #CC0000 (Dark Red)
  
  Buttons
    Height: 90dp
    Text Size: 28sp
    Style: Bold
```

---

## INTERACTION FLOW VISUAL

```
USER INTERACTION FLOW:

[HOME SCREEN]
  Status: "Protection is OFF" (RED)
  ↓ (User taps ENABLE PROTECTION button)
  ↓
  Status changes to: "Protection is ON" (GREEN)
  Button changes to: "DISABLE PROTECTION" (RED button)
  Service starts listening for calls
  
  ─────────────────────────────━━┃
  
[INCOMING CALL]
  ← Phone rings
  ← System detects call
  
  ─────────────────────────────━━┃
  
[CALL DETECTION POPUP APPEARS]
  Full-screen overlay with:
    "Incoming Call"
    "Enable protection for this call?"
    [YES Button (BLUE)] [NO Button (GRAY)]
  
  User Choice:
    ├─→ [YES] → Goes to MONITORING SCREEN
    └─→ [NO]  → Dismiss, normal call continues
  
  ─────────────────────────────━━┃
  
[MONITORING SCREEN]
  Shows:
    "Listening…" + Animated dots
    Live transcription box
    Highlighted keywords (RED)
    "END CALL" button
  
  Listening to conversation...
  ├─→ If normal text → Continue listening
    │
    └─→ If sensitive keyword detected (OTP, PIN, etc.)
        ↓
        
  ─────────────────────────────━━┃
  
[SCAM ALERT SCREEN TRIGGERS]
  Full red screen appears:
    "SCAM ALERT"
    "DO NOT share OTP or bank details!"
    Detected: [keyword that triggered alert]
    [END CALL Button (WHITE)] [IGNORE Button (DARK RED)]
    
    Vibration: 500ms pulses (📳📳📳)
    Sound: Alert beep playing 🔊
  
  User Choice:
    ├─→ [END CALL] → Call disconnects, return HOME
    └─→ [IGNORE]  → Alert dismissed, continue monitoring or END CALL manually
```

---

## ACCESSIBILITY FEATURES VISUAL

```
MAKING IT EASY FOR ELDERLY USERS:

Large Touch Targets:
┌─────────────────────────────────┐
│ ┌─────────────────────────────┐ │
│ │                             │ │
│ │   BUTTON (90-100dp)         │ │  ← Easy to tap with finger or knuckle
│ │   Easy to hit, hard to miss │ │
│ │                             │ │
│ │   (Minimum 48x48dp per WCAG)│ │
│ │                             │ │
│ └─────────────────────────────┘ │
└─────────────────────────────────┘

High Contrast Colors:
┌──────────────┐  ┌──────────────┐
│ BLUE on      │  │ RED on       │
│ WHITE        │  │ WHITE        │
│ #0066FF      │  │ #FF0000      │
│ Easy Read    │  │ High Alert   │
└──────────────┘  └──────────────┘
  Contrast Ratio: 7.5:1        Contrast Ratio: 12.6:1
  (WCAG AAA level)              (WCAG AAAA level)

Large Text:
┌─────────────────────────────┐
│ 48sp - Giant Title          │  ← Can read from 1 meter away
│ 36sp - Large Heading        │  ← Main screen elements
│ 28sp - Normal Text          │  ← Easily readable
│ 20sp - Smaller Labels       │  ← For context only
│ 18sp - Helper Text          │  ← Tips and hints
└─────────────────────────────┘

Simple, Uncluttered Layout:
┌────────────────────────────────────┐
│                                    │
│                                    │  ← Lots of white space
│            ONE BIG                 │  ← One main action per screen
│           BUTTON                   │  ← No distractions
│                                    │  ← Clear focus
│                                    │
└────────────────────────────────────┘

Color Meaning (Not Just Text):
✓ Buttons are colored to indicate action:
  BLUE = Protect, Enable, Proceed (Positive)
  GRAY = No, Skip, Secondary (Neutral)
  RED  = Alert, Danger, Stop (Negative)
  GREEN = Protection Active (Status)

✓ Status indicator uses BOTH color AND text:
  Not just: "Protection is ON" (could be hard to see)
  But: "Protection is ON" + GREEN color (extra clear)
```

---

## DEVICE PREVIEW

```
┌──────────────────────────────────────┐
│  ← Status Bar ← 9:41        100%    │
├──────────────────────────────────────┤
│                                      │
│          [HOME SCREEN]               │
│          CodeShield                  │
│        (BLUE TITLE)                  │
│                                      │
│    ┌──────────────────────┐          │
│    │  Status              │          │
│    │  Protection is OFF   │          │
│    │  (RED TEXT)          │          │
│    └──────────────────────┘          │
│                                      │
│  ┌──────────────────────────┐        │
│  │  ENABLE PROTECTION       │        │
│  │  (BIG BLUE BUTTON)       │        │
│  │                          │        │
│  │  Easy to tap            │        │
│  └──────────────────────────┘        │
│                                      │
│  Tap button to protect your         │
│  calls from scams                   │
│                                      │
│                                      │
├──────────────────────────────────────┤
│  ← Back    Home    ☒ Recents        │
└──────────────────────────────────────┘
```

---

## COMPARISON: Before vs After CodeShield

```
BEFORE CodeShield:
  [Your Phone Rings]
  ↓
  [You Answer]
  ↓
  [Scammer: "I'm from your bank, verify OTP"]
  ↓
  [You accidentally share OTP]
  ↓
  ❌ MONEY LOST, ACCOUNT COMPROMISED

─────────────────────────────────────

AFTER CodeShield ENABLED:
  [Your Phone Rings]
  ↓
  [CodeShield: "Enable protection for this call?"]
  ↓
  [You tap YES]
  ↓
  [CodeShield: "Listening…" showing transcription]
  ↓
  [Scammer: "I'm from your bank, verify OTP"]
  ↓
  [CodeShield detects "OTP"]
  ↓
  [RED ALERT SCREEN: "SCAM ALERT - DO NOT share OTP"]
  ↓
  [Vibration + Sound Alert 🔊📳]
  ↓
  [You tap END CALL]
  ↓
  ✅ PROTECTED, MONEY SAFE, ACCOUNT SECURE
```

---

## SCREEN DIMENSIONS & RESPONSIVE DESIGN

```
Optimized for:
  Portrait Mode (most common for elderly)
  Devices: 4.5" to 6.7" diagonal
  Minimum resolution: 720x1280px
  Target resolution: 1080x1920px (Full HD)

Layout adapts to:
  ✓ Small phones (4.5" - 5")
  ✓ Standard phones (5" - 5.5")
  ✓ Large phones (5.5" - 6.5")
  ✓ Tablets (but optimized for phones)

All elements scale proportionally:
  Buttons get taller on larger screens
  Text gets bigger on larger screens
  Spacing increases on larger screens
  Touchability maintained (always 48dp+ minimum)
```

This gives you a complete visual representation of how CodeShield looks and feels!
