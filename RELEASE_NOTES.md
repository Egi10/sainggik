# Release Notes — Sainggik

Semua perubahan penting pada aplikasi **Sainggik** didokumentasikan pada file ini.

---

## [v1.0.0] — 2026-12-28

Rilis besar **Sainggik 1.0.0** dengan desain ulang menyeluruh, alur budget berbasis siklus gajian, laporan keuangan, manajemen kategori, pengaturan lengkap, serta pengingat harian.

| Informasi | Detail |
| --- | --- |
| **Versi** | `1.0.0` (Android `versionCode: 3`) |
| **Platform** | Android (`minSdk 24`, `targetSdk 37`) & iOS |
| **Penyimpanan** | Lokal di perangkat (100% offline, tanpa login) |

### ✨ Fitur Baru

#### 🚀 Splash & Onboarding
- **Splash Screen** dengan informasi versi aplikasi dan pengecekan status onboarding.
- **Onboarding Siklus Gajian**: Pengguna baru dapat mengatur tanggal gajian dan nama panggilan untuk langsung menyesuaikan siklus keuangan.

#### 🏠 Beranda (Home) Redesain
- **Dashboard Baru**: Hero card sisa saldo bulan ini dengan tombol **Sembunyikan/Tampilkan Saldo** yang tersimpan permanen.
- **Pengeluaran Harian**: Grafik 7 hari terakhir beserta rata-rata harian dan indikator perbandingan terhadap hari sebelumnya.
- **Perbandingan Budget**: Ringkasan perbandingan siklus aktif terhadap siklus sebelumnya beserta peringatan batas budget dan prompt salin budget saat siklus berakhir.
- **Transaksi Terbaru**: Filter cepat (**Semua**, **Pengeluaran**, **Pemasukan**) dan pintasan ke detail transaksi.

#### 🔄 Aktivitas (Activity)
- **Riwayat Transaksi Lengkap**: Pencarian transaksi, filter tipe, dan pemilihan periode (preset maupun rentang tanggal kustom).
- **Detail Transaksi**: Informasi lengkap transaksi, dampak terhadap budget terkait, serta fitur **Bagikan Transaksi**.
- **Catat & Edit Transaksi**: Form baru dengan preset nominal, pemilihan kategori, tanggal, dan catatan.

#### 🎯 Budget & Riwayat Budget
- **Halaman Budget Utama**: Ringkasan limit total, sisa budget, progres per kategori, filter status (**Semua**, **Hampir Habis**, **Aman**), serta banner peringatan.
- **Kelola Budget**: Tambah/edit/hapus limit budget per kategori dengan ambang batas peringatan yang dapat disesuaikan.
- **Riwayat & Perbandingan Siklus**: Navigasi dan pemilih siklus (*cycle picker*) untuk membandingkan realisasi budget antar periode, serta fitur salin budget dari siklus sebelumnya.

#### 📊 Laporan (Report)
- **Laporan Keuangan per Siklus**: Ringkasan performa budget, rekomendasi kategori (melebihi limit, hampir habis, aman), rincian per kategori, dan tren pengeluaran mingguan.
- **Pemilih Siklus**: Ganti siklus laporan berdasarkan tahun dan periode.

#### ⚙️ Pengaturan & Kategori
- **Pengaturan Lengkap**: Ubah siklus tanggal gajian, kelola kategori, toggle **Pengingat Catat Harian**, toggle **Sembunyikan Saldo**, informasi versi aplikasi, dan **Reset Data Lokal** dengan konfirmasi.
- **Pengingat Catat Harian**: Notifikasi harian pukul **20.00** (Android `AlarmManager` + dukungan `BOOT_COMPLETED` dan iOS `UNUserNotificationCenter`) dengan permintaan izin notifikasi runtime.
- **Kelola Kategori**: Halaman khusus CRUD kategori **Pengeluaran** dan **Pemasukan** lengkap dengan pemilih ikon dan proteksi penghapusan kategori yang masih memiliki transaksi.

### 🔧 Perbaikan & Peningkatan
- **Navigasi & Transisi**: Navigasi *bottom bar* diperbarui menjadi **Beranda**, **Aktivitas**, **Budget**, dan **Laporan**. Transisi layar menggunakan animasi *slide* mulus dengan overlay bottom bar tanpa lonjakan layout.
- **Perilaku Tombol Back**: Menekan tombol Back dari tab selain Beranda langsung kembali ke **Beranda**, dan dari Beranda langsung keluar aplikasi.
- **Sinkronisasi & Error Handling**: Status **Sembunyikan Saldo** di Beranda kini tersimpan permanen dan sinkron dengan Pengaturan; error di Pengaturan kini ditampilkan melalui *bottom sheet*.
- **Ikon Aplikasi Baru**: Pembaruan *launcher icon* Android termasuk dukungan *monochrome icon*.
- **Pembersihan Kode**: Menghapus layar dan use case legacy yang sudah tidak digunakan.

### 🛠️ Teknis & Arsitektur
- Migrasi ke **AGP `9.5.3`**, pemisahan modul `androidApp` dan `shared`, serta pembaruan **Kotlin (`2.5.0`)**, **Compose Multiplatform (`1.13.0`)**, **SQLDelight (`2.4.1`)**, **Koin (`4.2.2`)**, **Orbit MVI (`12.0.1`)**, dan **Navigation Compose (`2.10.0`)**.
- Pembaruan menyeluruh token **Design System** (`SainggikTheme`) dan komponen UI.

---

## [v0.9.5] — 2025-07-24

**Rilis awal** aplikasi pelacak keuangan pribadi **Sainggik** berbasis Kotlin Multiplatform & Compose Multiplatform.

| Informasi | Detail |
| --- | --- |
| **Versi** | `0.9.5` (Android `versionCode: 2`) |
| **Platform** | Android (`minSdk 24`, `targetSdk 35`) & iOS |
| **Penyimpanan** | Lokal di perangkat (100% offline, tanpa login) |

### ✨ Fitur Baru

#### 🏠 Beranda (Home)
- **Filter Periode**: Tampilkan ringkasan keuangan berdasarkan periode **Minggu Ini** dan **Bulan Ini**.
- **Ringkasan Transaksi**: Menampilkan **Total Pemasukan**, **Total Pengeluaran**, dan **Saldo Tersisa** dalam format mata uang Rupiah.
- **Ringkasan Pengeluaran**: Menampilkan kategori dengan pengeluaran tertinggi (*Top Spending*) serta distribusi pengeluaran per kategori beserta persentasenya.
- **Tren Pengeluaran Harian**: Grafik batang pengeluaran harian terbaru lengkap dengan rata-rata pengeluaran harian.
- **Peringatan Anggaran (*Budget Alert*)**: Mendeteksi dan menampilkan peringatan untuk kategori anggaran yang penggunaannya mencapai atau melebihi **70%** dari batas anggaran.

#### 💸 Transaksi (Transactions)
- **Riwayat Transaksi Terkelompok**: Daftar transaksi dipisahkan ke dalam tab **Pengeluaran** dan **Pemasukan**, dikelompokkan berdasarkan tanggal dengan *sticky header*.
- **Kelola Transaksi**: Tambah dan ubah transaksi dengan input nominal berformat mata uang otomatis, pemilih kategori (*bottom sheet*), pemilih tanggal (*calendar bottom sheet*), dan catatan transaksi.
- **Aksi Geser (*Swipe Actions*)**: Geser item transaksi untuk mengedit atau menghapus dengan cepat.

#### 📋 Perencanaan (Planning)
- **Manajemen Kategori**: Tambah, ubah, dan hapus kategori untuk **Pemasukan** maupun **Pengeluaran** melalui *bottom sheet* dan aksi geser.
- **Kategori Bawaan**: Dilengkapi 8 kategori awal otomatis saat pertama kali digunakan (*Makanan & Minuman*, *Transportasi*, *Belanja*, *Tagihan*, *Hiburan*, *Gaji*, *Bonus*, dan *Investasi*).
- **Manajemen Anggaran (*Budgets*)**: Atur batas anggaran per kategori untuk rentang tanggal tertentu (tanggal mulai & selesai), serta ubah atau hapus anggaran kapan saja.
- **Ringkasan Anggaran (*Summary*)**: Pantau progres penggunaan setiap anggaran lengkap dengan *progress bar*, jumlah terpakai, dan sisa anggaran per periode.

#### 🎨 Tampilan & Pengalaman Pengguna
- **Dukungan Tema Terang & Gelap**: Otomatis mengikuti pengaturan tema sistem perangkat (*Light* & *Dark Mode*) menggunakan `SainggikTheme` dan tipografi Inter.
- **Navigasi Utama**: Navigasi cepat melalui *bottom navigation* untuk **Home**, **Transactions**, dan **Planning**.
- **State Umpan Balik**: Tampilan *empty state* dan *error state* yang informatif saat data belum tersedia atau gagal dimuat.

### 🛠️ Teknis & Arsitektur
- Dibangun menggunakan **Kotlin Multiplatform (`2.2.0`)** dan **Compose Multiplatform (`1.8.2`)** dengan Material 3.
- State management menggunakan **Orbit MVI**, dependency injection dengan **Koin**, dan penyimpanan lokal menggunakan **SQLDelight (`2.1.0`)**.
- Optimasi rilis Android dengan **R8 minification**, **resource shrinking**, dan **Baseline Profiles**.
