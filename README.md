# Member Management System - Android App

[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://www.android.com)
[![Language](https://img.shields.io/badge/Language-Java-orange.svg)](https://www.java.com)
[![Firebase](https://img.shields.io/badge/Firebase-Auth%20%7C%20Firestore-yellow.svg)](https://firebase.google.com)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

> 📱 Native Android dashboard application for member management with real-time synchronization, biometric-ready architecture, and offline support.

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Prerequisites](#-prerequisites)
- [Installation](#-installation)
- [Firebase Configuration](#-firebase-configuration)
- [Project Structure](#-project-structure)
- [Usage](#-usage)
- [Compliance & Security](#-compliance--security)
- [Testing](#-testing)
- [Contributing](#-contributing)
- [License](#-license)
- [Contact](#-contact)

---

## 🔍 Overview

This Android application is the mobile component of the **Member Registration and Management System with Biometric Validation and AI**. It serves exclusively as an **informative dashboard and consultation tool**, synchronizing in real-time with a central Firebase Firestore database.

### Key Principles
- 🎯 **Read-Only Mobile App**: Registration and biometric capture are handled exclusively via the web platform (Spring Boot + React)
- ⚡ **Real-Time Sync**: Changes made on the web platform reflect instantly on mobile devices
- 🔐 **Security-First**: Compliant with Colombian data protection law (Ley 1581 de 2012)
- 🌓 **User Experience**: Material Design 3 with automatic light/dark mode support
- 📴 **Offline-Ready**: Cached data visualization when connectivity is lost

---

## ✨ Features

### Authentication & Access
- ✅ Firebase Authentication with email/password
- ✅ Session persistence with secure token storage
- ✅ Role-based access control (Admin/Member)
- ✅ Automatic logout on token expiration

### Dashboard & Navigation
- 📊 Real-time metrics: Active members, registrations today
- 👥 Scrollable list of recently registered members
- 🔍 Quick search by name or ID number
- 🧭 Bottom navigation with intuitive tab structure

### Member Details
- 🪪 Full profile view with ID photo
- 📋 Extracted data display: name, ID number, birth date, address, validity
- 🟢 Status indicators: Active/Inactive/Deleted
- 🔄 Last update timestamp

### Settings & Preferences
- 🌓 Dark/Light mode toggle with system sync
- 🔐 Secure logout with session cleanup
- ℹ️ App version and compliance information
- 📜 Audit log access (Admin only)

### Offline & Resilience
- 📡 Automatic offline banner when connection is lost
- 💾 Local cache via Firestore persistence
- 🔄 Auto-reconnect and data sync restoration
- ⚠️ Graceful degradation of network-dependent features

---

## 🛠️ Tech Stack

| Category | Technology |
|----------|-----------|
| **Language** | Java 17+ |
| **Platform** | Android SDK (minSdk 29 / Android 10) |
| **UI Framework** | Android Views + Material Components 3 |
| **Architecture** | MVVM + Repository Pattern + Clean Architecture |
| **Backend Integration** | Firebase Authentication, Cloud Firestore |
| **Dependency Management** | Gradle Kotlin DSL + Version Catalog |
| **Navigation** | Android Navigation Component |
| **Image Loading** | Glide |
| **Biometrics** | Android BiometricPrompt API (ready for future integration) |
| **Testing** | JUnit, Espresso (foundation laid) |

---

## 🏗️ Architecture

```
app/
├── data/
│   ├── models/          # Domain models (Miembro.java)
│   └── repository/      # Data abstraction layer (MemberRepository.java)
├── ui/
│   ├── LoginFragment.java
│   ├── DashboardFragment.java
│   ├── MemberDetailFragment.java
│   └── SettingsFragment.java
├── adapter/             # RecyclerView adapters
├── utils/               # Helpers (NetworkMonitor, MockDataGenerator)
└── MainActivity.java    # Single-Activity architecture
```

### Data Flow
```
UI (Fragments) 
   ↓ observes
LiveData<T> 
   ↓ provided by
MemberRepository 
   ↓ abstracts
Firebase Firestore / Mock Data / Future REST API
```

### Key Design Decisions
1. **Repository Pattern**: Decouples UI from data source. Switching from Firebase to Spring Boot REST requires changes only in `MemberRepository.java`.
2. **LiveData**: Automatic UI updates when data changes; lifecycle-aware to prevent memory leaks.
3. **ViewBinding**: Type-safe view access, eliminates `findViewById()` and null-pointer risks.
4. **Singleton Repository**: Single instance manages all data operations, optimizing connections and cache.

---

## 📦 Prerequisites

Before you begin, ensure you have:

- [ ] **Android Studio** Giraffe (2023.3.1) or newer
- [ ] **Java Development Kit** (JDK) 17 or 21
- [ ] **Android SDK** with API 34 (Android 14) and Build Tools
- [ ] **Firebase Account** with a project configured
- [ ] **Git** for version control
- [ ] **Physical Android device** (Android 10+) or emulator with Google APIs

---

## 🚀 Installation

### 1. Clone the Repository
```bash
git clone https://github.com/johnkennedyls/MemberManagement-Android.git
cd MemberManagement-Android
```

### 2. Open in Android Studio
- Launch Android Studio
- Select **File > Open** and navigate to the project folder
- Wait for Gradle sync to complete

### 3. Configure Firebase (Critical Step)
See [Firebase Configuration](#-firebase-configuration) below.

### 4. Build and Run
```bash
# Via Android Studio: Click ▶️ Run 'app'
# Or via command line:
./gradlew installDebug
```

---

## 🔥 Firebase Configuration

### Step 1: Create Firebase Project
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click **Add project** → Name: `gestion-miembros-fup`
3. Disable Google Analytics (optional for development)

### Step 2: Register Android App
1. In Firebase Console, click the **Android icon** 🤖
2. Enter package name: `com.example.membermanagement`
3. Register app (skip debug SHA for development)

### Step 3: Download Configuration
1. Download `google-services.json`
2. Place it in: `app/google-services.json`

### Step 4: Enable Services
In Firebase Console:
- **Authentication** → Sign-in method → Enable **Email/Password**
- **Firestore Database** → Create database → Start in **Test Mode** (for development)

### Step 5: Sync Project
In Android Studio: Click **🐘 Sync Now** or `File > Sync Project with Gradle Files`

> 🔐 **Security Note**: For production, replace Test Mode rules with:
> ```javascript
> rules_version = '2';
> service cloud.firestore {
>   match /databases/{database}/documents {
>     match /miembros/{doc} {
>       allow read: if request.auth != null;
>       allow write: if request.auth != null && 
>                    get(/databases/$(database)/documents/usuarios/$(request.auth.uid)).data.role == 'ADMIN';
>     }
>   }
> }
> ```

---

## 📁 Project Structure

```
MemberManagement-Android/
├── app/
│   ├── build.gradle.kts          # Module-level dependencies & config
│   ├── google-services.json      # Firebase config (DO NOT commit if public repo)
│   └── src/main/
│       ├── java/com/example/membermanagement/
│       │   ├── data/
│       │   │   ├── models/Miembro.java          # Oracle-compatible data model
│       │   │   └── repository/MemberRepository.java  # Data abstraction layer
│       │   ├── ui/
│       │   │   ├── LoginFragment.java           # Authentication screen
│       │   │   ├── DashboardFragment.java       # Main dashboard with metrics
│       │   │   ├── MemberDetailFragment.java    # Member profile view
│       │   │   └── SettingsFragment.java        # Preferences & logout
│       │   ├── adapter/MemberAdapter.java       # RecyclerView adapter
│       │   ├── utils/
│       │   │   ├── NetworkMonitor.java          # Connectivity observer
│       │   │   └── MockDataGenerator.java       # Development data mock
│       │   └── MainActivity.java                # Single activity host
│       ├── res/
│       │   ├── layout/        # XML UI definitions
│       │   ├── values/        # Colors, strings, themes (light mode)
│       │   ├── values-night/  # Colors, themes (dark mode)
│       │   ├── navigation/    # NavGraph for fragment navigation
│       │   └── menu/          # Bottom navigation menu
│       └── AndroidManifest.xml
├── gradle/
│   └── libs.versions.toml     # Centralized dependency versions
├── build.gradle.kts           # Project-level build config
├── settings.gradle.kts        # Module inclusion
├── .gitignore                 # Files excluded from version control
└── README.md                  # This file
```

---

## ▶️ Usage

### First Launch
1. Open app → Login screen appears
2. Enter credentials created in Firebase Console
3. Check "I accept data processing terms" (Ley 1581 compliance)
4. Tap **Sign In**

### Dashboard Navigation
- **Metrics Cards**: View active members count and today's registrations
- **Member List**: Scroll to browse recent members; tap any item for details
- **Bottom Bar**: Switch between Dashboard and Settings

### Settings
- **Dark Mode**: Toggle switch to change theme instantly
- **Logout**: Ends session and returns to login screen

### Offline Testing
1. Disable device WiFi/mobile data
2. Observe blue banner: "📡 Offline mode. Showing last synced version."
3. Dashboard still displays cached member data
4. Re-enable connection → Data auto-syncs, banner disappears

---

## 🔐 Compliance & Security

### Data Protection (Ley 1581 de 2012 - Colombia)
- ✅ Explicit consent checkbox before authentication
- ✅ Consent timestamp stored in SharedPreferences
- ✅ No biometric templates stored on mobile (hash-only architecture ready)
- ✅ Sensitive data encrypted in transit (TLS 1.2+)

### Firebase Security Practices
- ✅ `google-services.json` contains public keys only (package-restricted)
- ✅ Firestore rules enforce authentication for all reads
- ✅ Write operations restricted to authenticated admin users (future implementation)

### Mobile Hardening
- ✅ No sensitive data logged to Logcat in production builds
- ✅ Session tokens stored in encrypted SharedPreferences
- ✅ BiometricPrompt API used for future secure authentication flows

---

## 🧪 Testing

### Manual Test Cases
| Test Case | Steps | Expected Result |
|-----------|-------|----------------|
| TC-01: Valid Login | Enter valid Firebase Auth credentials | Navigate to Dashboard |
| TC-02: Invalid Login | Enter wrong password | Show error message, stay on Login |
| TC-03: Offline Mode | Disable network, open app | Show offline banner, load cached data |
| TC-04: Dark Mode | Toggle switch in Settings | Entire app theme changes instantly |
| TC-05: Member Detail | Tap member in list | Open detail screen with correct data |
| TC-06: Logout | Tap logout in Settings | Clear session, return to Login |

### Running Instrumented Tests (Future)
```bash
# Run unit tests
./gradlew test

# Run UI tests on connected device
./gradlew connectedAndroidTest
```

---

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/amazing-feature`
3. Commit changes: `git commit -m 'Add amazing feature'`
4. Push to branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

### Development Guidelines
- Follow existing code style (Java conventions, Material Design)
- Add tests for new functionality
- Update documentation for significant changes
- Ensure Firebase rules are considered for any data-access changes

---

## 📄 License

Distributed under the **MIT License**. See `LICENSE` for more information.

```
Copyright (c) 2026 John Kennedy Landazuri Sandoval

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## 📬 Contact

**John Kennedy Landazuri Sandoval**  
🎓 Systems Engineering Student | Fundación Universitaria de Popayán  
📍 Cauca, Colombia  
🔗 [GitHub](https://github.com/johnkennedyls)  
📧 jkls1998@gmail.com
 ☎+573116244621

**Project Link**: [https://github.com/johnkennedyls/MemberManagement-Android](https://github.com/johnkennedyls/MemberManagement-Android)

---

> ⚠️ **Disclaimer**: This application is developed for academic purposes as part of the Software Engineering curriculum at Fundación Universitaria de Popayán. Biometric validation features are architected but not implemented in the mobile app per project scope; they are handled exclusively via the companion web platform.

<p align="center">
  <sub>Built with ❤️ for the Fundación Universitaria de Popayán community</sub>
</p>
