# 🏗️ 3×1 Journal — Architecture Overview

## 📐 System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         PRESENTATION LAYER                       │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐          │
│  │ HomeScreen   │  │ Recording    │  │ Summary      │          │
│  │              │  │ Screen       │  │ Screen       │          │
│  └──────────────┘  └──────────────┘  └──────────────┘          │
│         │                  │                  │                  │
│         ▼                  ▼                  ▼                  │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐          │
│  │ Navigation   │  │ Recording    │  │ Summary      │          │
│  │              │  │ ViewModel    │  │ ViewModel    │          │
│  └──────────────┘  └──────────────┘  └──────────────┘          │
│                           │                  │                   │
│                    (State + Events)   (State only)               │
└───────────────────────────┼──────────────────┼──────────────────┘
                            │                  │
┌───────────────────────────┼──────────────────┼──────────────────┐
│                         DOMAIN LAYER          │                  │
│  ┌───────────────────────────────────────────────────────────┐  │
│  │                      USE CASES                             │  │
│  ├───────────────────────────────────────────────────────────┤  │
│  │  • StartRecordingUseCase                                   │  │
│  │  • StopRecordingUseCase                                    │  │
│  │  • SaveAudioUseCase                                        │  │
│  │  • PlayAudioUseCase           ← Fixed memory leak          │  │
│  │  • CompleteDayUseCase         ← NEW (Phase 2)             │  │
│  │  • GetMonthCompletionUseCase  ← NEW (Phase 2)             │  │
│  └───────────────────────────────────────────────────────────┘  │
│                            │                                     │
│  ┌───────────────────────────────────────────────────────────┐  │
│  │                      REPOSITORIES                          │  │
│  ├───────────────────────────────────────────────────────────┤  │
│  │  AudioJournalRepository (interface)                        │  │
│  │    ├─ saveAudio()                                          │  │
│  │    ├─ getJournalByDate()                                   │  │
│  │    ├─ getJournalHistory()                                  │  │
│  │    └─ markDayCompleted()     ← NEW (Phase 2)              │  │
│  └───────────────────────────────────────────────────────────┘  │
│                            │                                     │
│  ┌───────────────────────────────────────────────────────────┐  │
│  │                      DOMAIN MODELS                         │  │
│  ├───────────────────────────────────────────────────────────┤  │
│  │  • AudioEntry                                              │  │
│  │  • AudioJournal                                            │  │
│  │  • JournalType (Happy, Annoying, Grateful)                │  │
│  │  • DayCompletion              ← NEW (Phase 2)             │  │
│  │  • CompletionLevel            ← NEW (Phase 2)             │  │
│  └───────────────────────────────────────────────────────────┘  │
└───────────────────────────────┬─────────────────────────────────┘
                                │
┌───────────────────────────────┼─────────────────────────────────┐
│                         DATA LAYER            │                  │
│  ┌───────────────────────────────────────────────────────────┐  │
│  │              AudioJournalRepositoryImpl                    │  │
│  └───────────────────────────────────────────────────────────┘  │
│                            │                                     │
│            ┌───────────────┴───────────────┐                    │
│            ▼                               ▼                    │
│  ┌──────────────────┐            ┌──────────────────┐          │
│  │  Room Database   │            │  Audio Players   │          │
│  ├──────────────────┤            ├──────────────────┤          │
│  │  AudioJournalDao │            │ AndroidAudio     │          │
│  │                  │            │ Player           │          │
│  │  Entity:         │            │   (singleton)    │          │
│  │  ┌─────────────┐ │            │                  │          │
│  │  │ date (PK)   │ │            │ AndroidAudio     │          │
│  │  │ happyPath   │ │            │ Recorder         │          │
│  │  │ annoyingPath│ │            │                  │          │
│  │  │ gratefulPath│ │            │ AudioFile        │          │
│  │  │ *Duration   │ │            │ Manager          │          │
│  │  │ isCompleted │ │ ← NEW      └──────────────────┘          │
│  │  │ completedAt │ │ ← NEW                                    │
│  │  └─────────────┘ │                                           │
│  │  Version: 2      │                                           │
│  │  (migrated)      │                                           │
│  └──────────────────┘                                           │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│                     BACKGROUND SERVICES                          │
│  ┌───────────────────────────────────────────────────────────┐  │
│  │                    WorkManager                             │  │
│  ├───────────────────────────────────────────────────────────┤  │
│  │  DailyReminderWorker                                       │  │
│  │    ↓                                                       │  │
│  │  JournalNotificationManager                                │  │
│  │    ↓                                                       │  │
│  │  Shows notification: "Time to reflect"                     │  │
│  └───────────────────────────────────────────────────────────┘  │
│                                                                  │
│  ┌───────────────────────────────────────────────────────────┐  │
│  │  ReminderScheduler (injectable)                            │  │
│  │    • scheduleDailyReminder(hour, minute)                   │  │
│  │    • cancelReminders()                                     │  │
│  └───────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🔄 Data Flow Diagrams

### **Recording Flow**

```
User taps "Start Today's Journal"
        │
        ▼
┌───────────────────────┐
│   HomeScreen          │
│   ├─ onStartJournal   │ ────────────┐
│   └─ onViewCalendar   │             │ navigate("record/happy")
└───────────────────────┘             │
                                      ▼
                        ┌────────────────────────────┐
                        │  RecordingScreen (Happy)   │
                        ├────────────────────────────┤
                        │  RecordingViewModel        │
                        │    ├─ startRecording()     │ ← User taps mic
                        │    ├─ stopRecording()      │
                        │    ├─ play()               │
                        │    └─ save()               │ ← Triggers NavigationEvent
                        └────────────────────────────┘
                                      │
                                      │ emit(NavigateToNext)
                                      ▼
                        ┌────────────────────────────┐
                        │  RecordingScreen (Annoying)│
                        │  ... (same flow)           │
                        └────────────────────────────┘
                                      │
                                      ▼
                        ┌────────────────────────────┐
                        │  RecordingScreen (Grateful)│
                        │  ... (same flow)           │
                        └────────────────────────────┘
                                      │
                                      ▼
                        ┌────────────────────────────┐
                        │  SummaryScreen             │
                        │    ├─ Shows 3 entries      │
                        │    ├─ Play buttons         │
                        │    └─ "Save Day" button    │ ← User finalizes
                        └────────────────────────────┘
                                      │
                                      │ markDayCompleted()
                                      ▼
                        ┌────────────────────────────┐
                        │  Database                  │
                        │  isCompleted = true        │
                        │  completedAt = timestamp   │
                        └────────────────────────────┘
```

---

### **Audio Lifecycle**

```
┌────────────────────────────────────────────────────────────────┐
│                         BEFORE (Phase 1)                        │
├────────────────────────────────────────────────────────────────┤
│  PlayAudioUseCase.play()                                        │
│    ├─ Creates new MediaPlayer()         ❌ Memory leak!        │
│    ├─ setDataSource()                                          │
│    ├─ prepare()                                                │
│    └─ start()                           ❌ Never released      │
│                                                                 │
│  User navigates away                    ❌ Audio keeps playing │
└────────────────────────────────────────────────────────────────┘

┌────────────────────────────────────────────────────────────────┐
│                         AFTER (Phase 1 Fixed)                   │
├────────────────────────────────────────────────────────────────┤
│  PlayAudioUseCase                                               │
│    ├─ Injects singleton AudioPlayer    ✅ DI                   │
│    ├─ play(path)                                               │
│    └─ stop()                                                   │
│                                                                 │
│  AndroidAudioPlayer (singleton)                                │
│    ├─ Validates file exists            ✅ No crashes           │
│    ├─ Stops previous audio             ✅ One at a time        │
│    ├─ OnCompletionListener             ✅ Auto cleanup         │
│    └─ Checks isPlaying before stop     ✅ No IllegalState      │
│                                                                 │
│  RecordingViewModel.onCleared()                                │
│    └─ playAudio.stop()                 ✅ Cleanup on nav       │
│                                                                 │
│  SummaryViewModel.onCleared()                                  │
│    └─ playAudio.stop()                 ✅ Cleanup on nav       │
└────────────────────────────────────────────────────────────────┘
```

---

### **Calendar Data Flow**

```
User taps "View Calendar"
        │
        ▼
┌───────────────────────┐
│  CalendarScreen       │
│    │                  │
│    ├─ LazyVerticalGrid│ (7 columns)
│    └─ DayCell x 30    │
└───────────────────────┘
        │ init
        ▼
┌───────────────────────────────────────┐
│  CalendarViewModel                    │
│    └─ loadCurrentMonth()              │
└───────────────────────────────────────┘
        │
        ▼
┌───────────────────────────────────────┐
│  GetMonthCompletionUseCase            │
│    ├─ Get current month (Calendar)    │
│    ├─ Query each day from DB          │
│    └─ Calculate completion level      │
│         ├─ 3 entries → COMPLETE       │
│         ├─ 1-2 entries → PARTIAL      │
│         └─ 0 entries → NONE           │
└───────────────────────────────────────┘
        │
        ▼
┌───────────────────────────────────────┐
│  AudioJournalRepository               │
│    └─ getJournalByDate(date)          │
└───────────────────────────────────────┘
        │
        ▼
┌───────────────────────────────────────┐
│  Room Database                        │
│    └─ SELECT * WHERE date = ?         │
└───────────────────────────────────────┘
        │
        ▼
┌───────────────────────────────────────┐
│  UI renders with colors:              │
│    ├─ COMPLETE: Primary (80% alpha)   │
│    ├─ PARTIAL: Primary (30% alpha)    │
│    └─ NONE: Surface color             │
└───────────────────────────────────────┘
```

---

## 🎨 State Management

### **State vs Events**

```kotlin
// ❌ BAD: Using state for navigation
data class UIState(
    val isFinished: Boolean = false  // Triggers navigation
)

// Problem: Recomposition retriggers LaunchedEffect

// ✅ GOOD: Using events for navigation
sealed class NavigationEvent {
    object NavigateToNext : NavigationEvent()
}

// In ViewModel:
private val _navigationEvent = MutableSharedFlow<NavigationEvent>()
val navigationEvent = _navigationEvent.asSharedFlow()

// In UI:
LaunchedEffect(Unit) {
    viewModel.navigationEvent.collectLatest { event ->
        when (event) {
            NavigationEvent.NavigateToNext -> navigate()
        }
    }
}

// Benefit: Event consumed once, navigation happens once
```

---

## 🔐 Dependency Injection (Hilt)

```
┌─────────────────────────────────────────────────────────────┐
│                    @HiltAndroidApp                           │
│                         App                                  │
└─────────────────────────────────────────────────────────────┘
                            │
            ┌───────────────┴───────────────┐
            ▼                               ▼
┌──────────────────────┐      ┌──────────────────────┐
│  @Module             │      │  @Module             │
│  DatabaseModule      │      │  AudioModule         │
├──────────────────────┤      ├──────────────────────┤
│  @Provides           │      │  @Provides           │
│  @Singleton          │      │  @Singleton          │
│  JournalDatabase     │      │  AudioPlayer         │
│    ├─ Migration_1_2  │      │  AudioRecorder       │
│    └─ Dao            │      └──────────────────────┘
└──────────────────────┘
            │
            ▼
┌──────────────────────────────────────────────────────────────┐
│  @Module                                                      │
│  RepositoryModule                                             │
├──────────────────────────────────────────────────────────────┤
│  @Binds                                                       │
│  AudioJournalRepository → AudioJournalRepositoryImpl          │
└──────────────────────────────────────────────────────────────┘
            │
            ▼
┌──────────────────────────────────────────────────────────────┐
│  @HiltViewModel                                               │
│  RecordingViewModel @Inject constructor(                     │
│      startRecording: StartRecordingUseCase,                  │
│      stopRecording: StopRecordingUseCase,                    │
│      saveAudio: SaveAudioUseCase,                            │
│      playAudio: PlayAudioUseCase,                            │
│      application: Application                                │
│  )                                                            │
└──────────────────────────────────────────────────────────────┘
            │
            ▼
┌──────────────────────────────────────────────────────────────┐
│  @Composable                                                  │
│  RecordingScreen(                                             │
│      viewModel: RecordingViewModel = hiltViewModel()         │
│  )                                                            │
└──────────────────────────────────────────────────────────────┘
```

---

## 🗄️ Database Schema Evolution

### **Version 1 (Original)**

```sql
CREATE TABLE audio_journal (
    date TEXT PRIMARY KEY NOT NULL,
    happyPath TEXT,
    annoyingPath TEXT,
    gratefulPath TEXT,
    happyDuration INTEGER,
    annoyingDuration INTEGER,
    gratefulDuration INTEGER
);
```

### **Version 2 (Phase 2)**

```sql
-- Migration 1 → 2
ALTER TABLE audio_journal ADD COLUMN isCompleted INTEGER NOT NULL DEFAULT 0;
ALTER TABLE audio_journal ADD COLUMN completedAt INTEGER;

-- New schema:
CREATE TABLE audio_journal (
    date TEXT PRIMARY KEY NOT NULL,
    happyPath TEXT,
    annoyingPath TEXT,
    gratefulPath TEXT,
    happyDuration INTEGER,
    annoyingDuration INTEGER,
    gratefulDuration INTEGER,
    isCompleted INTEGER NOT NULL DEFAULT 0,  -- NEW
    completedAt INTEGER                      -- NEW
);
```

**Semantic Meaning:**
- `isCompleted = false` → Draft (entries saved but not finalized)
- `isCompleted = true` → Finalized (user clicked "Save Day")
- `completedAt` → Timestamp of finalization

**Future Use Cases:**
- Only show completed days in calendar
- Only sync completed days to cloud
- Analytics: "Users complete entries at 9 PM on average"

---

## 🔔 Notification Architecture

### **Why WorkManager > AlarmManager**

```
┌─────────────────────────────────────────────────────────────┐
│                    AlarmManager                              │
├─────────────────────────────────────────────────────────────┤
│  ❌ Requires BroadcastReceiver                              │
│  ❌ Killed on app force-stop (until next device reboot)     │
│  ❌ More boilerplate                                         │
│  ❌ Battery drain if not careful                            │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│                    WorkManager                               │
├─────────────────────────────────────────────────────────────┤
│  ✅ Survives app kill                                        │
│  ✅ Survives device reboot (auto-restarts)                  │
│  ✅ Battery efficient (JobScheduler under the hood)         │
│  ✅ Clean API (no BroadcastReceiver)                        │
│  ✅ Part of Android Jetpack (official)                      │
└─────────────────────────────────────────────────────────────┘
```

### **Notification Flow**

```
User sets reminder time (future feature)
        │
        ▼
┌─────────────────────────────────────┐
│  ReminderScheduler                  │
│    └─ scheduleDailyReminder(20, 0) │ ← 8 PM
└─────────────────────────────────────┘
        │
        │ enqueueUniquePeriodicWork()
        ▼
┌─────────────────────────────────────┐
│  WorkManager (system service)       │
│    ├─ Initial delay calculated      │
│    ├─ Repeat every 24 hours         │
│    └─ Survives app kill & reboot    │
└─────────────────────────────────────┘
        │
        │ At 8 PM daily
        ▼
┌─────────────────────────────────────┐
│  DailyReminderWorker.doWork()       │
└─────────────────────────────────────┘
        │
        ▼
┌─────────────────────────────────────┐
│  JournalNotificationManager         │
│    └─ showDailyReminder()           │
└─────────────────────────────────────┘
        │
        ▼
┌─────────────────────────────────────┐
│  NotificationManager (system)       │
│    ├─ Channel: "Daily Reminders"    │
│    ├─ Title: "Time to reflect"      │
│    ├─ Content: "Take 3 minutes..."  │
│    ├─ Priority: DEFAULT              │
│    └─ PendingIntent → MainActivity   │
└─────────────────────────────────────┘
```

---

## 🎨 Theme Architecture

### **Color Scheme**

```kotlin
// Dark Theme
darkColorScheme(
    primary = PrimaryBlue,                 // #1E88E5
    primaryContainer = PrimaryBlueDark,    // #1565C0
    background = DarkBg,                   // #0B0E11 (very dark)
    surface = DarkSurface,                 // #13171C
    surfaceVariant = DarkSurfaceVariant,   // #1C2127
    onPrimary = PureWhite,
    onBackground = PureWhite,
    onSurface = PureWhite,
    onSurfaceVariant = MutedGray
)

// Light Theme
lightColorScheme(
    primary = PrimaryBlue,
    primaryContainer = PrimaryBlueLight,
    background = LightBg,                  // #FAFAFA
    surface = LightSurface,                // #FFFFFF
    surfaceVariant = LightSurfaceVariant,  // #F5F5F5
    onPrimary = PureWhite,
    onBackground = DarkGray,
    onSurface = DarkGray,
    onSurfaceVariant = MutedGray
)
```

### **Usage in Composables**

```kotlin
// ❌ BAD
Text(
    text = "Hello",
    color = Color.White  // Hardcoded!
)

// ✅ GOOD
Text(
    text = "Hello",
    color = MaterialTheme.colorScheme.onBackground
)
```

---

## 📊 Performance Considerations

### **Room Coroutines**

All database operations are suspended:

```kotlin
@Dao
interface AudioJournalDao {
    @Upsert
    suspend fun upsert(entity: AudioJournalEntity)
    
    @Query("SELECT * FROM audio_journal WHERE date = :date")
    suspend fun getByDate(date: String): AudioJournalEntity?
    
    @Query("SELECT * FROM audio_journal ORDER BY date DESC")
    suspend fun getAll(): List<AudioJournalEntity>
}
```

**Benefits:**
- Non-blocking (off main thread)
- Structured concurrency (tied to ViewModel scope)
- Automatic cancellation on ViewModel clear

### **Lazy Loading**

- `LazyVerticalGrid` for calendar (only renders visible cells)
- Room pagination ready (if needed for history)

---

## 🧪 Testing Strategy (Future)

### **Unit Tests**

```kotlin
// ViewModels
class RecordingViewModelTest {
    @Test
    fun `save emits navigation event`() = runTest {
        // Given: ViewModel with mocked dependencies
        // When: save() called
        // Then: NavigateToNext event emitted once
    }
}

// Use Cases
class GetMonthCompletionUseCaseTest {
    @Test
    fun `calculates completion levels correctly`() = runTest {
        // Given: Repository returns journals
        // When: Use case invoked
        // Then: Completion levels match entries count
    }
}
```

### **UI Tests**

```kotlin
@Test
fun fullJourneyFlow() {
    // Start at home
    composeTestRule.onNodeWithText("Start Today's Journal").performClick()
    
    // Record happy
    composeTestRule.onNodeWithContentDescription("Record").performClick()
    // ... record
    composeTestRule.onNodeWithText("Save").performClick()
    
    // Repeat for annoying, grateful
    
    // Verify summary shows all 3
    composeTestRule.onNodeWithText("All 3 entries completed").assertExists()
}
```

---

## 🚀 Deployment Checklist

### **Pre-Release**

- [ ] All TODOs completed ✅
- [ ] No linter errors ✅
- [ ] Database migration tested (v1 → v2)
- [ ] Audio cleanup tested (navigate away during playback)
- [ ] Splash screen tested (Android 12+)
- [ ] Notification tested (WorkManager persistence)
- [ ] Calendar tested (various months)

### **Play Store Submission**

1. **Generate signed APK/AAB:**
   ```bash
   ./gradlew bundleRelease
   ```

2. **Test on real device** (not emulator)

3. **Upload to Play Console:**
   - App bundle: `app/release/app-release.aab`
   - Screenshots (from README)
   - Description: "Audio-first daily journaling"
   - Category: Lifestyle / Health & Fitness

4. **Set age rating:** Everyone

5. **Submit for review**

---

## 📚 Further Reading

- [Architecture Components Best Practices](https://developer.android.com/topic/architecture)
- [WorkManager Guide](https://developer.android.com/topic/libraries/architecture/workmanager)
- [Room Migrations](https://developer.android.com/training/data-storage/room/migrating-db-versions)
- [Splash Screen API](https://developer.android.com/develop/ui/views/launch/splash-screen)
- [Material 3 Theme](https://m3.material.io/theme-builder)

---

**End of Architecture Documentation**
