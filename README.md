
# Memory Game

A simple Android Memory Card Matching Game built with Java and XML.

The objective is to find all matching pairs of fruit cards. Players can choose different board sizes, track their scores, and enjoy background music while playing.

## 1. Features

- 18 different fruit images.
- Randomly shuffled cards.
- Multiple board sizes:
  - 4 x 4
  - 4 x 5
  - 4 x 6
  - 5 x 6
  - 6 x 6
- Card matching logic.
- Score and attempt tracking.
- Background music with loop playback.
- Music on/off setting.
- Win notification and replay option.

## 2. Technologies

| Technology | Usage |
|---|---|
| Java | Application logic |
| XML | Android UI layout |
| Android SDK | Android application development |
| Gradle | Build automation |
| Android Gradle Plugin | Android build configuration |
| MediaPlayer | Background music |
| Git & GitHub | Version control |

## 3. Requirements

Before running this project, install:

- Git
- JDK 17 or later
- Android Studio (recommended)
- Android SDK Platform 37
- Android SDK Build Tools compatible with the project

### Project Configuration

| Configuration | Version |
|---|---|
| Android Gradle Plugin | 9.5.3 |
| Gradle Wrapper | 9.6.0 |
| Compile SDK | 37 |
| Minimum SDK | 24 |
| Target SDK | 37 |
| Java Source Compatibility | 11 |
| Java Target Compatibility | 11 |

**Note:**

- Gradle Wrapper is included in this repository. You do not need to install Gradle separately.
- Android Studio can help download the required Android SDK components.
- The JDK used to run Gradle is separate from the Java source compatibility configured for the application.
- An internet connection is required during the initial build to download Gradle and project dependencies.

## 4. Clone the Repository

Open a terminal and run:

```bash
git clone https://github.com/phanphan000/MemoryGame.git
```

Navigate to the project directory:

```bash
cd MemoryGame
```

## 5. Open the Project

### Option A: Android Studio (Recommended)

1. Open Android Studio.
2. Select **Open**.
3. Choose the cloned `MemoryGame` folder.
4. Wait for Gradle Sync to finish.
5. Install any missing Android SDK components if prompted.

### Option B: Visual Studio Code

1. Open the `MemoryGame` folder in VS Code.
2. Make sure JDK and Android SDK are installed and configured.
3. Open the integrated terminal.
4. Run the Gradle build command described below.

## 6. Configure Android SDK

Android Studio usually handles Android SDK configuration automatically.

If you are using the command line, make sure the Android SDK location is configured.

You can use the `ANDROID_HOME` environment variable or create a local `local.properties` file in the project root.

Example for Windows:

```properties
sdk.dir=C\:\\Users\\YOUR_USERNAME\\AppData\\Local\\Android\\Sdk
```

Example for Linux:

```properties
sdk.dir=/home/YOUR_USERNAME/Android/Sdk
```

**Important:**

- Replace the example paths with your actual Android SDK location.
- Do not commit `local.properties` to GitHub.
- Each developer should configure their own local SDK path.

## 7. Build the Project

### Windows

Open a terminal in the project root:

```bash
gradlew.bat assembleDebug
```

### Linux / macOS

```bash
chmod +x gradlew
./gradlew assembleDebug
```

If the build succeeds, the debug APK will be generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 8. Run the Application

You can run the application using either:

- Android Emulator from Android Studio.
- A physical Android device with USB Debugging enabled.

In Android Studio:

1. Start an emulator or connect your Android device.
2. Select the `app` configuration.
3. Click **Run**.

Alternatively, install the generated APK using ADB:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## 9. Project Structure

```text
MemoryGame/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/memorygame/
│           │       ├── MainActivity.java
│           │       ├── Card.java
│           │       └── GameManager.java
│           │
│           ├── res/
│           │   ├── drawable-nodpi/
│           │   │   ├── card_back.png
│           │   │   ├── fruit_01.png
│           │   │   ├── ...
│           │   │   └── fruit_18.png
│           │   │
│           │   ├── layout/
│           │   │   └── activity_main.xml
│           │   │
│           │   └── raw/
│           │       └── background_music.mp3
│           │
│           └── AndroidManifest.xml
│
├── gradle/
│   └── wrapper/
│
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
└── README.md
```

## 10. Game Rules

1. Select a board size from the dropdown menu.
2. All cards are shuffled and placed face down.
3. Select two cards to reveal their images.
4. If the images match, the pair remains visible.
5. If the images do not match, both cards are flipped back after one second.
6. Find all pairs to win the game.

The game tracks the score and number of attempts.

## 11. Assets

The project includes:

- 18 fruit images.
- One card-back image.
- One background music file.

All assets are stored locally in the Android resource folders and are packaged into the APK.

No external image or music URL is required.

## 12. Troubleshooting

### Gradle build fails

- Check your JDK version.
- Check your Android SDK installation.
- Verify that Gradle Sync completed successfully.
- Check your internet connection for dependency downloads.

### Android SDK location not found

Configure `ANDROID_HOME` or create `local.properties` with the correct SDK path.

### Missing Android SDK Platform 37

Open Android Studio SDK Manager and install Android SDK Platform 37.

### App does not install

Check that your device or emulator supports Android API 24 or later.

