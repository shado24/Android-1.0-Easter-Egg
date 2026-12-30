# All New OS! An easter egg for Android 1.0

Tap **Firmware version** 7 times in **Settings > About phone** to reveal the egg.
Tested with the Android 1.0 r2 SDK emulator only. Real Hardware compatibility is unknown.

Unofficial fan project, not affiliated with or endorsed by Google.

## Folder structure

    apk/AllNewEgg.apk            the easter egg app
    apk/Settings-patched.apk     modified 1.0 Settings app
    src/                         Android Studio project for the egg
    src/app/src/main/            Java code, manifest and resources
    settings-patch/              modified smali file from Settings
    LICENSE-Apache-2.0.txt       license for the Settings app

## Requirements

To run the egg:

- Android 1.0 r2 SDK (for its emulator and adb)
- A computer that can run it. Tested on Ubuntu 20.04.
- On 64-bit Ubuntu, these 32-bit libraries:

        sudo dpkg --add-architecture i386
        sudo apt update
        sudo apt install libc6:i386 libstdc++6:i386 zlib1g:i386 libncurses5:i386 libx11-6:i386 libxext6:i386 libxrandr2:i386 libxrender1:i386 libxcursor1:i386

To compile the egg:

- Android Studio with JDK 17
- Android SDK Platform 34
- An internet connection for the first Gradle sync

Tools used to build the APKs in `apk/` (not needed just to install them):

- Ant and OpenJDK 8, to build the egg with the 1.0 SDK
- apktool and OpenJDK 11, to decompile and rebuild Settings
- apksigner and zip/unzip, to package and sign Settings
- The public AOSP platform test key (from the `donut-release` branch of platform/build)

        sudo apt install ant openjdk-8-jdk openjdk-11-jdk apktool apksigner zip unzip

## Install

Start the Android 1.0 emulator, then run these from the repository folder,
using the adb from the 1.0 SDK:

    adb install -r apk/AllNewEgg.apk
    adb remount
    adb shell stop
    adb push apk/Settings-patched.apk /system/app/Settings.apk
    adb shell start

Do not push this Settings app to any other device or Android build.
The patch may be lost when the emulator closes. Push it again if so.

## Compile with Android Studio

1. Choose **Open** and select the `src` folder.
2. Let Gradle sync (needs internet the first time). Use JDK 17 for Gradle.
   Decline any offer to upgrade the Android Gradle plugin.
3. Choose **Build > Build APK(s)**.
4. The APK is in `src/app/build/outputs/apk/debug/app-debug.apk`.
5. If another build of the egg is installed, remove it first, then install:

        adb uninstall com.easteregg.easteregg
        adb install path/to/app-debug.apk

The APK in `apk/` was built with Ant. The Android Studio build is untested.

## About the Settings patch

`Settings-patched.apk` is a modified version of the AOSP Settings app
(Apache License 2.0). Changes: the Firmware version row is enabled, and
7 taps on it open the egg. It is signed with the public AOSP platform test key.

## Credits

The Android robot is reproduced or modified from work created and shared by
Google and used according to terms described in the Creative Commons 3.0
Attribution License.
