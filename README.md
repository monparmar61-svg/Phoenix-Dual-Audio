# Phoenix Audio Studio (Native Android — Java)

- **Package Name:** `com.phoenix.dualaudio`
- **Language:** Java 17
- **Target Device Profile:** OnePlus Nord CE4 Lite (Android 16 / API 36) and Android 6.0+ devices
- **SDK Configuration:** `minSdk 23`, `compileSdk 36`, `targetSdk 36`
- **Build System:** Gradle 8.11.1 + Android Gradle Plugin 8.9.1

## Core Capabilities

1. **Real-Time Bluetooth Audio Output Detection (`BluetoothAudioMonitor.java`)**
   - Uses `AudioManager.getDevices(AudioManager.GET_DEVICES_OUTPUTS)` and `AudioDeviceCallback` (API 23+) combined with `BluetoothProfile.A2DP` proxy and `BroadcastReceiver` events.
   - Displays speaker name, hardware address/ID, transport profile (`A2DP`, `LE Audio`, `Auracast`, `Hearing Aid`, `SCO`), audio specs, and live connection/streaming status.
2. **Honest Dual-Speaker Verification (`DualAudioCapabilityChecker.java`)**
   - Never fakes hardware support or falsely claims simultaneous dual-speaker playback is working.
   - Standard Android (including classic Bluetooth 5.1 A2DP on OnePlus Nord CE4 Lite) routes media audio to a single active A2DP sink. Simultaneous output is marked supported **only** when verified via Android 13+ Bluetooth LE Audio Broadcast with 2+ LE Audio speakers or verified active OEM Dual Audio mode.
3. **Strictly Gated Test-Tone Generator (`TestTonePlayer.java`)**
   - Locked in UI and rejected at runtime unless `DualAudioReport.isTestToneAllowed()` returns `true`.
   - Synthesizes calibrated 44.1 kHz 16-bit stereo PCM sine waves (440 Hz, 528 Hz, 880 Hz; Dual Stereo or Alternating L/R Ping) with smooth 25 ms cosine fade ramps.
4. **Android 16 Edge-to-Edge Compliance**
   - Full `EdgeToEdge.enable(...)` and `WindowInsetsCompat` system-bar/display-cutout handling in `SplashActivity` and `MainActivity`.

## Upload to an Existing GitHub Repository & Download APK

1. Extract `phoenix-audio-studio-android.zip` — all project files (`app/`, `gradle/`, `gradlew`, `build.gradle`, `settings.gradle`, `.github/workflows/build.yml`) are directly at the ZIP root.
2. Clone your existing GitHub repository locally (or open it in terminal), copy the extracted files into the repository root (ensure hidden folder `.github/workflows/build.yml` is included), then commit and push:
   ```bash
   git add .
   git commit -m "Add Phoenix Audio Studio Android 16 project"
   git push origin main
   ```
3. Open your repository on GitHub and click the **Actions** tab.
4. Open the **Build Phoenix Audio Studio APK** workflow run triggered by your push.
5. Once the job finishes, scroll to **Artifacts** at the bottom of the workflow summary and download **`phoenix-audio-studio-debug-apk`** (extract the ZIP to get `app-debug.apk` to install on your OnePlus Nord CE4 Lite).

## Local Gradle Commands

```bash
./gradlew testDebugUnitTest --stacktrace
./gradlew lintDebug --stacktrace
./gradlew assembleDebug --stacktrace
```
