# GetSensors Android Application

[![License](https://img.shields.io/github/license/spair2k/GetSensors?style=flat-square&color=blue)](LICENSE)
[![Language](https://img.shields.io/badge/Language-Java-orange?style=flat-square&logo=openjdk&logoColor=white)](https://www.java.com)
[![Platform](https://img.shields.io/badge/Platform-Android-green?style=flat-square&logo=android&logoColor=white)](https://developer.android.com)
[![minSdk](https://img.shields.io/badge/minSdk-24-brightgreen?style=flat-square&logo=android&logoColor=white)]()
[![Built with OpenCode](https://img.shields.io/badge/Built%20with-OpenCode-090909?style=flat-square&logo=opencode&logoColor=white)](https://opencode.ai)

Shows the state of all sensors on an Android smartphone in a table with dynamically updating values.

## Features

- Enumerates every sensor available on the device (`SensorManager.getSensorList(Sensor.TYPE_ALL)`)
- Displays a row per sensor: name + live value
- Updates values in real time via `SensorEventListener`
- Formats multi-axis values (e.g. X, Y, Z for accelerometer)

## Build / Run

```bash
# build debug APK
gradlew.bat :app:assembleDebug

# install on a connected device/emulator
gradlew.bat :app:installDebug
```

Output APK: `app/build/outputs/apk/debug/app-debug.apk`

## Toolchain

| Component | Version |
|---|---|
| JDK | 25 (LTS 25.0.5.1) |
| Gradle | 9.9.4 (wrapper) |
| Android Gradle Plugin | 9.5.3 |
| compileSdk / targetSdk | 36 |
| Build Tools | 36.1.0 |
| minSdk | 24 |
| Language | Java 17 |

`local.properties` points `sdk.dir` at the local Android SDK (`C:\Users\spair\AppData\Local\Android\Sdk`). It is machine-specific and must not be committed.

## Project layout

```
app/src/main/
├── AndroidManifest.xml             # entry point (MainActivity is launcher)
├── java/com/example/getsensors/
│   ├── MainActivity.java           # Activity + SensorEventListener
│   ├── SensorAdapter.java          # BaseAdapter for the ListView
│   └── SensorEntry.java            # name/value model per row
└── res/
    ├── layout/activity_main.xml    # screen with ListView
    ├── layout/sensor_item.xml      # single row layout
    ├── values/{strings,themes}.xml
    └── drawable/ic_launcher.xml    # vector launcher icon
```

## Notes

- Some sensors are hardware-dependent and may not exist on all devices; the app only lists what is present.
- The `:app` module namespaces to `com.example.getsensors`; there is no separate legacy `src/` tree — those were removed during cleanup.
