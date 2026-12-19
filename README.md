![Kotlin](https://img.shields.io/badge/Kotlin-Multiplatform-7F52FF?logo=kotlin)
![Compose](https://img.shields.io/badge/Compose-Multiplatform-4285F4?logo=jetpackcompose)
![AGP](https://img.shields.io/badge/AGP-9.5.3-3DDC84?logo=android)
![Download](https://img.shields.io/badge/Download-Google_Play-32CD32?logo=googleplay)
![License](https://img.shields.io/badge/License-Apache%202.0-lightgrey.svg)

**Sainggik** adalah aplikasi pelacak keuangan pribadi yang sederhana, ringan, dan powerful. Terinspirasi dari istilah legendaris Minang "Sainggik" (Rp 250), aplikasi ini mendorong Anda untuk lebih mindful terhadap setiap rupiah yang dikeluarkan—karena bahkan jumlah uang kecil bisa memiliki makna besar.

Dengan interface yang bersih dan mudah digunakan, Sainggik dirancang untuk membantu siapa saja—dari mahasiswa hingga profesional—mengelola keuangan harian mereka secara efisien.

<p align="center">
  <a href="https://play.google.com/store/apps/details?id=id.buaja.sainggik">
    <img src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png" width="200">
  </a>
</p>

## 🌟 Fitur Utama

### 💰 Pencatatan Keuangan Harian
- **Pencatatan Pemasukan & Pengeluaran** - Catat transaksi harian dengan mudah dan cepat
- **Kategori Transaksi Fleksibel** - Organisir pengeluaran dengan kategori yang dapat disesuaikan
- **Riwayat Transaksi** - Lacak semua transaksi dengan mudah dan terorganisir
- **Tanpa Login** - Data tersimpan lokal di perangkat, privasi terjamin

### 📊 Ringkasan & Analisis Keuangan
- **Ringkasan Harian, Mingguan, Bulanan** - Lihat pola keuangan dalam berbagai periode
- **Pengaturan Anggaran** - Tetapkan budget sesuai kebutuhan dan pantau pencapaiannya
- **Interface Bersih** - Desain sederhana yang mudah dipahami semua kalangan
- **Pengingat Finansial** - Aplikasi yang mengingatkan pentingnya kebiasaan kecil dalam keuangan

## 🚀 Teknologi

Aplikasi dibangun dengan teknologi modern dan best practices:

- **Kotlin Multiplatform (Kotlin 2.5.0)** - Codebase bersama untuk Android dan iOS
- **Compose Multiplatform (1.13.0)** - UI modern deklaratif cross-platform
- **Android Gradle Plugin 9 (9.5.3)** - Menggunakan `com.android.kotlin.multiplatform.library` untuk modul shared dan modul terpisah `:androidApp`
- **Orbit MVI (12.0.1)** - Arsitektur state management yang robust dan predictable
- **SQLDelight (2.4.1)** - Database multiplatform dengan type-safe queries
- **Koin (4.2.2)** - Dependency injection yang sederhana dan lightweight
- **Material 3 Design** - Mengikuti panduan desain terbaru Google

## 🗂 Struktur Project

```text
sainggik/
├── androidApp/                  # Modul entry point aplikasi Android (com.android.application)
│   ├── src/main/
│   │   ├── kotlin/id/buaja/sainggik/
│   │   │   ├── MainActivity.kt  # Entry point Activity Android
│   │   │   └── SainggikApp.kt   # Application class & inisialisasi Koin
│   │   ├── res/                 # Launcher icons & resource level aplikasi Android
│   │   └── AndroidManifest.xml
│   ├── proguard-rules.pro       # Aturan R8 / ProGuard untuk release build
│   └── build.gradle.kts
├── shared/                      # Modul library KMP & Compose Multiplatform
│   ├── src/
│   │   ├── commonMain/          # Kode bersama multiplatform
│   │   │   ├── kotlin/id/buaja/sainggik/
│   │   │   │   ├── core/        # Komponen inti, design system, datetime & utilities
│   │   │   │   ├── data/        # Repository dan sumber data lokal
│   │   │   │   ├── di/          # Dependency Injection (Koin)
│   │   │   │   ├── domain/      # Business logic, model, dan use cases
│   │   │   │   ├── feature/     # Fitur aplikasi (home, planning, saving, transactions)
│   │   │   │   └── App.kt       # Root Composable aplikasi
│   │   │   ├── composeResources/# Fonts, drawables, dan strings multiplatform
│   │   │   └── sqldelight/      # Skema & query database SQLDelight
│   │   ├── androidMain/         # Implementasi actual khusus Android (driver DB, formatter)
│   │   ├── androidHostTest/     # Unit test host Android (SQLite in-memory)
│   │   ├── iosMain/             # Implementasi actual khusus iOS & MainViewController
│   │   ├── iosTest/             # Unit test iOS
│   │   └── commonTest/          # Unit test bersama multiplatform
│   └── build.gradle.kts
├── iosApp/                      # Project Xcode untuk iOS (iosArm64 & iosSimulatorArm64)
├── gradle/
│   ├── libs.versions.toml       # Manajemen versi dependensi (Version Catalog)
│   └── wrapper/                 # Gradle Wrapper (9.6.0)
├── build.gradle.kts             # Konfigurasi build utama
└── settings.gradle.kts          # Definisi modul (:androidApp, :shared)
```

## ⚙️ Persyaratan & Build

- **JDK**: 17+
- **Gradle**: 9.6.0 (via Gradle Wrapper)
- **Android Studio**: Versi yang mendukung AGP 9.5.x
- **Android SDK**: `compileSdk` 37.1, `targetSdk` 37, `minSdk` 24
- **Xcode** *(untuk iOS)*: Mendukung target `iosArm64` dan `iosSimulatorArm64`

### Menjalankan Project
- **Android**: Pilih konfigurasi run **`:androidApp`** di Android Studio, atau jalankan lewat terminal:
  ```bash
  ./gradlew :androidApp:assembleDebug
  ```
- **iOS**: Buka `iosApp/iosApp.xcodeproj` di Xcode lalu jalankan ke simulator atau perangkat iOS.

## 🤝 Kontribusi

Kontribusi sangat diterima! Silakan ikuti langkah berikut:

1. **Fork** repository ini
2. **Buat branch** untuk fitur baru (`git checkout -b feature/AmazingFeature`)
3. **Commit** perubahan (`git commit -m 'Add some AmazingFeature'`)
4. **Push** ke branch (`git push origin feature/AmazingFeature`)
5. **Buat Pull Request**

### Cara Berkontribusi
- 🐛 **Melaporkan bug** - Gunakan GitHub Issues dengan template bug report
- 💡 **Menyarankan fitur baru** - Buat feature request dengan detail yang jelas
- 📖 **Meningkatkan dokumentasi** - Perbaiki atau tambahkan dokumentasi
- 🔧 **Code contribution** - Ikuti coding standards dan pastikan tests pass
