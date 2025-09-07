# SOS Emergency Alert

SOS Emergency Alert is an Android application that helps users quickly alert emergency contacts and services in critical situations. The app provides features such as sending SOS messages with location, emergency calling, flashlight activation, and easy management of emergency contacts.

## Features

- 🚨 **SOS Alert:** Send an emergency SMS with your current location to saved contacts.
- 📞 **Emergency Call:** Quickly call emergency services (e.g., 112).
- 🔦 **Flashlight:** Activate the flashlight for signaling.
- 📋 **Emergency Contacts:** Add, view, and remove emergency contacts.
- ⚙️ **Settings:** Toggle features like auto location sharing, sound alert, and vibration.
- 🌐 **Location Sharing:** Share your real-time location in alerts.
- 🛡️ **Privacy:** Your data is stored locally on your device.

## Screenshots

*(Add screenshots here if available)*

## Getting Started

### Prerequisites

- Android Studio (Flamingo or newer recommended)
- Android device or emulator (API 24+)

### Building & Running

1. **Clone the repository:**
   ```sh
   git clone <repo-url>
   cd SOSEmergencyAlert
   ```

2. **Open in Android Studio:**
   - Open the project folder in Android Studio.

3. **Build the project:**
   - Let Gradle sync and download dependencies.
   - Click **Run** or use `Shift+F10` to build and launch the app.

### Permissions

The app requires the following permissions:
- Phone (CALL_PHONE)
- SMS (SEND_SMS, READ_SMS, RECEIVE_SMS)
- Location (ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION)
- Camera (for flashlight)
- Contacts (optional, for contact management)
- Vibration

Grant these permissions for full functionality.

## Project Structure

- `app/src/main/java/com/example/sosemergencyalert/` — Main source code
- `app/src/main/res/` — Resources (layouts, drawables, values)
- `app/src/main/AndroidManifest.xml` — App manifest and permissions
- `app/build.gradle.kts` — App-level Gradle config

## Customization

- Update emergency numbers in [`Constants.kt`](app/src/main/java/com/example/sosemergencyalert/utils/Constants.kt).
- Modify SMS templates and UI as needed.

## Contributing

Pull requests are welcome! For major changes, please open an issue first to discuss what you would like to change.

## License

This project is licensed under the Apache 2.0 License.

---

**Disclaimer:** This app is for demonstration purposes. Always test emergency features before relying on them
