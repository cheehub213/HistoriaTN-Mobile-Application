# Setup Guide - HistoriaTN 🛠️

Follow these steps to set up your development environment and get **HistoriaTN** running on your local machine.

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

1.  **Android Studio**: Koala | 2024.1.1 or newer. [Download here](https://developer.android.com/studio).
2.  **JDK 17**: Android Studio usually comes with an embedded JDK, but ensure your project is configured to use JDK 17.
3.  **Android SDK**: Ensure you have the Android SDK for API 34 (Upside Down Cake) or higher installed via the SDK Manager.

## 🚀 Step-by-Step Setup

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/HistoriaTN.git
cd HistoriaTN
```

### 2. Open the Project
- Launch Android Studio.
- Select **Open** and navigate to the folder where you cloned the repository.
- Click **OK**.

### 3. Sync Gradle
- Once the project opens, Android Studio should automatically start a Gradle sync.
- If it doesn't, click the **"Sync Project with Gradle Files"** icon in the toolbar (it looks like an elephant with a blue arrow).
- Wait for the sync to complete successfully.

### 4. Set Up an Emulator or Physical Device
- **Emulator**: 
    - Open the **Device Manager**.
    - Click **Create Device**.
    - Choose a device (e.g., Pixel 7) and an OS version (API 34+ recommended).
    - Finish the setup and start the emulator.
- **Physical Device**:
    - Enable **Developer Options** and **USB Debugging** on your Android device.
    - Connect it to your computer via USB.

### 5. Run the Application
- Select the `app` configuration in the toolbar.
- Select your device/emulator.
- Click the **Run** button (green play icon).

## 🛠️ Troubleshooting

- **Gradle Sync Fails**: Check your internet connection. Try **File > Invalidate Caches / Restart**.
- **Build Errors**: Ensure your `local.properties` file has the correct path to your Android SDK.
- **Dependency Issues**: If you see "Unresolved reference" errors, try running `./gradlew clean` and then sync again.

## 🔧 Useful Gradle Commands

- `./gradlew assembleDebug`: Build the debug APK.
- `./gradlew test`: Run unit tests.
- `./gradlew connectedAndroidTest`: Run instrumentation tests on a device.
- `./gradlew lint`: Run static analysis to find potential bugs.

---
Need more help? Feel free to open an issue on the repository!
