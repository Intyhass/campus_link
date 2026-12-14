# CampusLink – Mobile Application Development

## Student Information

| | |
|---|---|
| Student Name | Intisar Hassan Nandwa |
| Admission Number | BBIT/4/00025/2/26 |
| Unit Code | BBIT 401 |
| Unit Name | Mobile Application Development |
| Institution | The Management University of Africa |

## Project Overview

CampusLink is a mobile application designed to support students in managing academic tasks, receiving reminders, accessing announcements and viewing device information.

The project covers the concepts taught throughout the 14-week Mobile Application Development unit through native Android and iOS implementations.

## Project Features

- Academic task management, including adding, completing and deleting tasks.
- Local notifications and task reminders.
- Device and network information.
- Local data persistence and offline caching.
- Announcements retrieved from a demonstration REST API.
- Background processing and asynchronous operations.
- Android CSV task export with progress reporting and cancellation.
- Demonstration of a freemium business model on Android.
- Unit tests for selected application logic.

## Technologies Used

| Android | iOS |
|---|---|
| Kotlin | Objective-C |
| XML layouts | UIKit and Auto Layout |
| Gradle | Xcode |
| ViewModel and LiveData | Model-View-Controller and NSNotificationCenter |
| Kotlin Coroutines | Grand Central Dispatch |
| HttpURLConnection | NSURLSession |
| JUnit | XCTest |

## Repository Structure

```text
campus_link/
├── android/     # Android application source and configuration
├── ios/         # iOS application source
├── docs/        # Weekly course references and code examples
└── README.md    # Project documentation
```

## Getting Started

Clone the repository:

```bash
git clone https://github.com/Intyhass/campus_link.git
cd campus_link
```

### Android

Requirements: JDK 17, Android SDK 35, compatible Gradle installation, and an Android emulator or physical device.

1. Open the `android` directory in Android Studio.
2. Sync the Gradle project and install any required SDK components.
3. Use the IDE's Gradle support or generate a Gradle wrapper using Gradle 8.9.
4. Select an emulator or connected Android device and run the application.

### iOS

Requirements: macOS and Xcode.

1. Create an Objective-C UIKit application in Xcode.
2. Configure programmatic navigation and the scene manifest as described in Week 10 of the course guide.
3. Add the source files from `ios/CampusLink/` to the appropriate targets, placing `CLTaskTests.m` in the unit test target.
4. Select an iOS simulator and build the application.

## Project Status

The repository contains source code assembled from the CampusLink course guide for academic submission. Build verification, device testing and execution of the unit tests are pending. The Android Gradle wrapper and iOS Xcode project configuration are not included. Release signing and store deployment have not been completed.

## Acknowledgement

This project follows the CampusLink project guide provided for BBIT 401 – Mobile Application Development at The Management University of Africa.
