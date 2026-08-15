# GlobalMarket Pro 🌐💳

<p align="center">
  <img src="app/src/main/res/drawable/img_readme_hero_banner_1786777830809.jpg" alt="GlobalMarket Pro Hero Banner" width="100%" style="border-radius: 16px;" />
</p>

<p align="center">
  <strong>Next-Generation Global Sales Terminal & Localized Payment Simulator for Android</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Platform Android" />
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Language-Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Database-Room-009688?style=for-the-badge&logo=sqlite&logoColor=white" alt="Room DB" />
  <img src="https://img.shields.io/badge/Design-Material%203-FF4081?style=for-the-badge&logo=materialdesign&logoColor=white" alt="Material 3" />
</p>

---

## 📖 Overview

**GlobalMarket Pro** is a modern, high-performance Android application built with **Kotlin** and **Jetpack Compose**. It equips businesses and digital merchants with an intuitive, all-in-one terminal to sell products worldwide, convert currencies on the fly, accept payments via localized simulations, and analyze global sales distribution in real time.

---

## 🌟 Key Features

<p align="center">
  <img src="app/src/main/res/drawable/img_globalmarket_hero_1783938782508.jpg" alt="Global Marketplace Terminal" width="85%" style="border-radius: 12px; margin-bottom: 12px;" />
</p>

### 1. 💱 Dynamic Multi-Currency Terminal
- Live exchange rate calculator supporting major global currencies:
  - 🇺🇸 **USD** (US Dollar - Base Currency)
  - 🇪🇺 **EUR** (Euro - €)
  - 🇬🇧 **GBP** (British Pound - £)
  - 🇯🇵 **JPY** (Japanese Yen - ¥)
  - 🇨🇳 **CNY** (Chinese Yuan - ¥)
- Instant dual-currency payout preview with custom rate computations.

### 2. 🌍 Instant 5-Language Localization
Switch between languages dynamically without restarting the app:
- 🇺🇸 **English**
- 🇪🇸 **Español**
- 🇫🇷 **Français**
- 🇩🇪 **Deutsch**
- 🇨🇳 **中文 (Chinese)**

### 3. 💳 Encrypted Payment & Subscription Simulator
- Interactive credit card checkout modal with real-time input formatting and field validation.
- Secure financial gateway simulation with active subscription linking (`org_6RsNhnGbSQ3s7rFPAoYfQjA`).
- Visual feedback with loading indicators and confirmation banners.

### 4. 📊 Real-Time Global Sales Analytics
- Visual distribution chart breaking down sales volume across European, North American, British, and Asian markets.
- Dynamic percentage bars connected directly to local transaction history.

### 5. 🗄️ Offline-First Local Data Persistence (Room DB)
- All transactions are stored locally using Android **Room Database** (`TransactionEntity`, `TransactionDao`).
- Reactive data streaming via Kotlin Coroutines and `StateFlow`.
- Transaction history log with customer name, timestamp, localized amount, and clear history tools.

---

## 📱 Visual Asset Gallery

| Adaptive Launcher Icon | Interactive Terminal View |
| :---: | :---: |
| <img src="app/src/main/res/drawable/img_globalmarket_icon_fg_1783938803497.jpg" width="180" alt="App Icon" style="border-radius: 20px;" /> | <img src="app/src/main/res/drawable/img_globalmarket_hero_1783938782508.jpg" width="320" alt="Terminal UI" style="border-radius: 12px;" /> |
| **Custom Vector Icon** | **Space-Theme Hero Header** |

---

## 🏗️ Architecture & Tech Stack

```
com.example
├── data/
│   ├── AppDatabase.kt          # Room Database instance
│   ├── TransactionDao.kt       # DAO interface with reactive Flows
│   ├── TransactionEntity.kt    # Transaction Room Entity definition
│   └── TransactionRepository.kt# Clean Architecture Repository
├── ui/
│   ├── theme/                  # M3 Typography, Color & Theme
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   └── GlobalMarketViewModel.kt# MVVM ViewModel handling state & localization
└── MainActivity.kt             # Jetpack Compose Edge-to-Edge Single-Activity
```

- **Framework**: Android 16 (API 36 Ready)
- **UI Toolkit**: Jetpack Compose with Material Design 3 (M3)
- **Architecture**: MVVM (Model-View-ViewModel) + Repository Pattern
- **Reactive Programming**: Kotlin Coroutines & `StateFlow` / `collectAsStateWithLifecycle`
- **Database**: Android Jetpack Room (SQLite local storage)
- **Design System**: Deep Space Theme (`#0F0B1E`) with vibrant neon purple and cyan accents

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio** Ladybug (2024.2.1) or newer
- **JDK 17** or newer
- **Android SDK** API 36 / Android Gradle Plugin 8.9+

### Build & Run
1. Clone the repository:
   ```bash
   git clone https://github.com/jurgen-paul/GlabaMarketingPro.git
   cd GlabaMarketingPro
   ```
2. Open the project in Android Studio.
3. Sync Gradle dependencies.
4. Run on an Android device or emulator (Android 7.0+ / API 24+).

### Running Unit Tests
```bash
gradle :app:testDebugUnitTest
```

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
