# Release Notes — Sainggik

Semua perubahan penting pada aplikasi **Sainggik** didokumentasikan pada file ini.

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
