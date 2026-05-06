# Tunisia Heritage Quest - UI Color Guide

## 🎨 Color Palette Reference

### Primary Colors
| Color Name | Hex Code | Usage |
|-----------|----------|-------|
| DeepBlue | #003B7A | Main background for all screens |
| MediterraneanBlue | #0057B8 | Accent/alternative blue |
| CardBlue | #1E5AA8 | Card backgrounds, button backgrounds |

### Accent Colors
| Color Name | Hex Code | Usage |
|-----------|----------|-------|
| SandGold | #D4A373 | Score highlights, important text, accents |
| SuccessGreen | #4CAF50 | Success states, easy difficulty, restart buttons |
| ErrorRed | #f44336 | Hard difficulty, error states |

### Utility Colors
| Color Name | Hex Code | Usage |
|-----------|----------|-------|
| LightCream | #F8F4E3 | Light backgrounds (reserved) |
| WarningAmber | #FFC107 | Timer warnings |
| TextWhite | #FFFFFF | Primary text on dark backgrounds |
| TextDark | #1a1a1a | Dark text (reserved) |

---

## 📱 Screen Color Implementation

### 🔲 SplashScreen
```
Background: DeepBlue
Title: SandGold
Duration: 2 seconds
```

### 🏠 MainMenuScreen
```
Background: DeepBlue
Title: TextWhite
Button Background: SandGold
Button Text: DeepBlue
Button Icon: 🚀
```

### 🏛️ CategoryScreen
```
Background: DeepBlue
Header: TextWhite
Buttons: CardBlue (54dp height, 16dp radius)
Button Icons: 🏛️ 🎭 🗺️
```

### ⭐ DifficultyScreen
```
Background: DeepBlue
Header: TextWhite
Easy Button: SuccessGreen
Medium Button: SandGold
Hard Button: ErrorRed
Frame Height: 58dp, Radius: 16dp
```

### 🧠 QuizScreen (Ready for update)
```
Background: DeepBlue
Timer Bar: CardBlue
Progress Bar: SandGold
Text: TextWhite
Buttons: CardBlue → SuccessGreen (when selected)
```

### 🏆 ResultScreen
```
Background: DeepBlue
Title: TextWhite
Score Circle: CardBlue (30% opacity)
Score Number: SandGold
Percentage: SandGold
Restart Button: SuccessGreen
Menu Button: TextWhite on DeepBlue (inverted)
```

---

## 🎯 Button Style Guide

**All buttons across the app use**:
- Border Radius: `RoundedCornerShape(16.dp)`
- Height: `58.dp` (standard), `56.dp` (alternate)
- Width: `fillMaxWidth()` on mobile layouts
- Typography: `FontWeight.SemiBold`, 18.sp for buttons

**Button States**:
- Default: Color from AppColors palette
- Pressed: Slightly darker (handled by Material3)
- Disabled: Grayed out

**Button Emojis** (for better UX):
- Start: 🚀
- Restart: 🔄
- Menu: 🏠
- Difficulty Easy: ⭐
- Difficulty Medium: ⭐⭐
- Difficulty Hard: ⭐⭐⭐

---

## 📏 Spacing System

**Consistent spacing throughout**:
- `16.dp` - Small padding, gaps between elements
- `24.dp` - Medium spacing, card padding
- `32.dp` - Large spacing, major section breaks
- `48.dp` - Extra large spacing, screen sections

---

## ✅ Implementation Checklist

- [x] Created AppColors.kt with centralized palette
- [x] Updated SplashScreen
- [x] Updated MainMenuScreen
- [x] Updated CategoryScreen
- [x] Updated DifficultyScreen
- [x] Updated ResultScreen
- [x] QuizScreen ready for full update
- [x] All screens compile without errors
- [x] Consistent button styling across app
- [x] Professional color hierarchy
- [x] Material3 compliance maintained

---

## 🚀 How to Use This Guide

1. **For future updates**: Reference the hex codes and color names
2. **For consistency**: Use `AppColors.kt` instead of hardcoded colors
3. **For new screens**: Follow the button style guide (16dp radius, 58dp height)
4. **For spacing**: Use the standard spacing values (16/24/32/48 dp)

---

**Created**: May 6, 2026  
**Status**: Production Ready  
**Quality**: Professional Polish Applied

