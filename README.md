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

| Technology            | Usage                           |
| --------------------- | ------------------------------- |
| Java                  | Application logic               |
| XML                   | Android UI layout               |
| Android SDK           | Android application development |
| Gradle                | Build automation                |
| Android Gradle Plugin | Android build configuration     |
| MediaPlayer           | Background music                |
| Git & GitHub          | Version control                 |

## 3. Requirements

Before running this project, install:

- Git
- **JDK 25** (required by the Gradle Daemon configuration)
- Android Studio (recommended)
- Android SDK Platform 37
- Android SDK Build-Tools
- Android SDK Platform-Tools

An internet connection is required during the initial build to download Gradle and project dependencies.

## 4. Project Configuration

| Component                  | Version |
| -------------------------- | ------- |
| Java Development Kit (JDK) | 25      |
| Android Gradle Plugin      | 9.5.3   |
| Gradle Wrapper             | 9.6.0   |
| Compile SDK                | 37      |
| Minimum SDK                | 24      |
| Target SDK                 | 37      |
| Java Source Compatibility  | 11      |

**Notes:**

- The Gradle Wrapper is included in this repository. You do not need to install Gradle separately.
- The project uses JDK 25 for the Gradle Daemon, as specified in `gradle/gradle-daemon-jvm.properties`.
- Java Source Compatibility 11 is the language compatibility level used when compiling the application. It does not mean that JDK 11 must be installed.
- Android Studio can help install the required Android SDK components.

## 5. Clone the Repository

Open a terminal and run:

```bash
git clone https://github.com/...../MemoryGame.git
```

Navigate to the project directory:

```bash
cd MemoryGame
```

## 6. Environment Setup

### 6.1. Verify Java Installation

Make sure JDK 25 is installed and configured.

Check the Java version:

```bash
java -version
```

Check the Java compiler:

```bash
javac -version
```

Both commands should report Java version 25.

### 6.2. Install Android SDK

Using Android Studio:

1. Open Android Studio.
2. Select **More Actions → SDK Manager**.
3. Open the **SDK Platforms** tab.
4. Install Android SDK Platform 37.
5. Open the **SDK Tools** tab.
6. Make sure Android SDK Build-Tools and Android SDK Platform-Tools are installed.
7. Click Apply and wait for installation to finish.

## 7. Open the Project

### Option A: Android Studio (Recommended)

1. Open Android Studio.
2. Select **Open**.
3. Choose the cloned `MemoryGame` folder.
4. Wait for Gradle Sync to finish.
5. Install any missing SDK components if prompted.

### Option B: Visual Studio Code

1. Open the `MemoryGame` folder in VS Code.
2. Make sure JDK 25 and Android SDK are installed and configured.
3. Open the integrated terminal.
4. Follow the SDK configuration instructions below.
5. Run the Gradle build command.

## 8. Configure Android SDK

Android Studio usually handles Android SDK configuration automatically.

If you are using the command line, configure the Android SDK location using either the `ANDROID_HOME` environment variable or a `local.properties` file in the project root.

Example for Windows:

```properties
sdk.dir=C:/Users/YOUR_USERNAME/AppData/Local/Android/Sdk
```

Example for Linux:

```properties
sdk.dir=/home/YOUR_USERNAME/Android/Sdk
```

**Important:**

- Replace the example paths with your actual Android SDK location.
- Do not commit `local.properties` to GitHub.
- Each developer should configure their own local SDK path.

## 9. Build the Project

Open a terminal in the project root.

### Windows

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

## 10. Run the Application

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

## 11. Project Structure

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
│   ├── wrapper/
│   ├── libs.versions.toml
│   └── gradle-daemon-jvm.properties
│
├── app/build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── README.md
```

## 12. Game Rules

1. Select a board size from the dropdown menu.
2. All cards are shuffled and placed face down.
3. Select two cards to reveal their images.
4. If the images match, the pair remains visible.
5. If the images do not match, both cards are flipped back after one second.
6. Find all pairs to win the game.

The game tracks the score and number of attempts.

## 13. Assets

The project includes:

- 18 fruit images.
- One card-back image.
- One background music file.

All assets are stored locally in the Android resource folders and are packaged into the APK.

No external image or music URL is required.

## 14. Troubleshooting

### Gradle build fails

- Check that JDK 25 is installed.
- Run `java -version` and `javac -version`.
- Check your Android SDK installation.
- Verify that Gradle Sync completed successfully.
- Check your internet connection for dependency downloads.

### Android SDK location not found

Configure `ANDROID_HOME` or create `local.properties` with the correct SDK path.

### Missing Android SDK Platform 37

Open Android Studio SDK Manager and install Android SDK Platform 37.

### App does not install

Check that your device or emulator supports Android API 24 or later.

---

**Repository:** https://github.com/...../MemoryGame.git
