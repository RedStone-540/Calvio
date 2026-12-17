# Schedule Widget

Android app that recognizes schedule from photos and displays it in a beautiful home screen widget.

## Features

- 📸 **Photo OCR** - Select a schedule photo from gallery, automatically recognizes lessons and breaks using ML Kit Text Recognition
- 🏠 **Home Screen Widget** - Glance-powered widget showing current/next lesson and breaks
- 🎨 **10 Beautiful Themes** - Default, Glass, Neon, Ocean, Sunset, Forest, Lavender, Midnight, Rose, Amber, Monochrome
- ✨ **Custom Themes** - Create your own color scheme
- 🎯 **Widget Backgrounds** - Neutral, Themed, or Transparent
- ⚙️ **Configurable Schedule** - Edit lessons, breaks, class times, durations
- 🔔 **Notifications** - Lesson reminders
- 📱 **Lightweight Onboarding** - 3 screens, skippable, essential only

## Architecture

```
app/
├── data/
│   ├── db/           # Room database (Schedule, Lesson, Break entities)
│   ├── model/        # Room entities
│   ├── ocr/          # ML Kit Text Recognition service
│   ├── preferences/  # DataStore settings repository
│   └── repository/   # Repository implementations
├── domain/
│   ├── model/        # Domain models (Schedule, Lesson, Break, Theme)
│   ├── repository/   # Repository interfaces
│   └── usecase/      # Use cases (Get, Save, Process, Delete Schedule)
├── presentation/
│   ├── theme/        # ThemeProvider with 10 themes + custom
│   ├── onboarding/   # 3-screen onboarding
│   ├── schedule/     # Main screen, editor
│   ├── settings/     # Settings screen
│   ├── widget/       # Glance AppWidget
│   └── MainActivity  # Navigation, permissions, photo picker
├── di/               # Hilt modules
└── util/             # Time utilities
```

## Tech Stack

- **Kotlin 2.0** + **Jetpack Compose** (Material 3)
- **Glance** for App Widgets
- **Room** for local database
- **ML Kit Text Recognition** (on-device OCR)
- **DataStore Preferences** for settings
- **Hilt** for Dependency Injection
- **WorkManager** for background tasks
- **Coil** for image loading
- **Accompanist** for permissions & system UI
- **RxJava3** for reactive settings

## Requirements

- Android Studio Ladybug (2024.2.1+) or later
- JDK 17
- Android SDK 35
- Min SDK 26 (Android 8.0)

## Building

1. Open project in Android Studio
2. Sync Gradle
3. Run on device/emulator (API 26+)

### Gradle Commands

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest

# Lint
./gradlew lint
```

## Permissions

- `READ_MEDIA_IMAGES` / `READ_EXTERNAL_STORAGE` - Access gallery photos
- `POST_NOTIFICATIONS` - Lesson reminders
- `FOREGROUND_SERVICE` - Background OCR processing
- `RECEIVE_BOOT_COMPLETED` - Widget updates on reboot

## Widget Setup

1. Long press home screen → Widgets
2. Find "Schedule Widget"
3. Drag to home screen
4. Tap widget to open app

## Theme Customization

1. Open Settings → Appearance → Theme
2. Choose from 10 presets or create Custom Theme
3. Widget background: Neutral / Themed / Transparent

## OCR Tips

For best recognition:
- Clear, well-lit photo
- Schedule in table/list format
- Times in HH:MM format (e.g., 09:00-10:30)
- Day names visible (Mon, Tue, etc.)

## Project Structure Details

### Domain Models
- `Schedule` - Contains lessons & breaks, helper methods for current/next
- `Lesson` - Name, day, time, room, teacher, color
- `Break` - Name, day, time
- `DayOfWeek` - Enum with display names
- `ThemeType` - 10 preset themes
- `CustomTheme` - Full Material 3 ColorScheme serialization
- `WidgetBackground` - Neutral, Themed, Transparent

### Use Cases
- `GetScheduleUseCase` - Observe/get current schedule
- `SaveScheduleUseCase` - Persist schedule
- `DeleteScheduleUseCase` - Clear schedule
- `ProcessScheduleUseCase` - OCR photo → parse → save

### ThemeProvider
Singleton managing:
- Current theme (10 presets + custom)
- Widget background preference
- Custom theme serialization
- Reactive via DataStore Flowables

## Testing

```bash
# Unit tests
./gradlew test

# UI tests (requires device/emulator)
./gradlew connectedAndroidTest
```

## License

MIT License