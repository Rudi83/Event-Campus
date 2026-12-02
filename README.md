# EventKampus 🎓

<p align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.webp" width="110" alt="EventKampus Logo"/>
</p>

<p align="center">
  <b>Aplikasi Android — Informasi & Pendaftaran Kegiatan Kampus</b><br/>
  Universitas Malikussaleh (UNIMAL)
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/Min%20SDK-API%2024%20(Android%207.0)-orange" />
  <img src="https://img.shields.io/badge/Target%20SDK-API%2037-blue" />
  <img src="https://img.shields.io/badge/Versi-1.1-success" />
  <img src="https://img.shields.io/badge/UI-Material%20Design%203-6750A4?logo=materialdesign&logoColor=white" />
</p>

<p align="center">
  <a href="https://github.com/Rudi83/Event-Campus/releases/latest">
    <img src="https://img.shields.io/badge/⬇️%20Download%20APK-EventKampus%20v1.1-1A56DB?style=for-the-badge" />
  </a>
</p>

---

## 📖 Deskripsi

**EventKampus** adalah aplikasi mobile Android yang dirancang untuk memudahkan mahasiswa Universitas Malikussaleh (UNIMAL) dalam mengakses informasi, mendaftar, dan mengikuti kegiatan kampus secara digital — seminar, workshop, lomba, dan kepanitiaan — langsung dari smartphone.

Aplikasi memiliki dua peran: **Admin** yang mengelola kegiatan dan menyetujui pendaftar, serta **Mahasiswa** yang mendaftar dan mengikuti kegiatan.

> 📚 Proyek Akhir · Mata Kuliah **Pemrograman Mobile** · Teknik Informatika UNIMAL · Semester 5 — 2026

---

## ✨ Fitur

### 👤 Mahasiswa
| Fitur | Keterangan |
|---|---|
| 🔐 Autentikasi | Register & login dengan validasi lengkap (NIM angka, format HP, email valid), hapus akun |
| 🏠 Beranda | Daftar kegiatan terbaru, filter kategori, hero banner |
| 🔍 Eksplorasi | Cari + filter kategori, format, harga, kuota, dan sorting |
| 📋 Detail Kegiatan | Info lengkap: pemateri, waktu, lokasi, fasilitas, syarat |
| 📝 Pendaftaran | Form daftar, status awal **Menunggu** hingga disetujui admin |
| 🎟️ Slip Pendaftaran | Tiket digital dengan nomor registrasi unik + QR Code |
| 🗺️ Peta Lokasi | Navigasi ke lokasi event via Google Maps |
| 🔔 Notifikasi Lokal | Konfirmasi pendaftaran & pengingat jadwal |
| 🌐 Portal UNIMAL | Akses website kampus langsung dalam aplikasi (WebView) |
| 👤 Profil | Statistik event diikuti, poin SKP, e-sertifikat |
| 🌙 Dark Mode | Adaptif mengikuti mode gelap sistem Android |

### 🛡️ Admin
| Fitur | Keterangan |
|---|---|
| ➕ Tambah Kegiatan | Form lengkap + upload banner dengan **crop manual 16:9** |
| ✏️ Edit Kegiatan | Ubah semua data kegiatan yang sudah ada |
| 🗑️ Hapus Kegiatan | Hapus permanen dengan konfirmasi dialog |
| 📸 Banner Event | Pilih dari galeri → crop manual in-app → simpan |
| 📋 Kelola Peserta | Lihat daftar pendaftar per event |
| ✅ Setujui / Tolak | Approve → kuota berkurang; Tolak → kuota dikembalikan |
| 🗺️ Pilih Lokasi | Peta interaktif OpenStreetMap untuk lokasi presisi |
| 📤 Ekspor Nomor WA | Unduh daftar kontak WhatsApp peserta |
| 🔗 Link Sertifikat | Input link Google Drive sertifikat per event |

---

## 🔑 Akun Demo

> Ketuk baris akun di halaman Login untuk isi otomatis

| Role | Email | Password |
|---|---|---|
| 🛡️ **Admin** (Nasyiruddin) | nasyir@mhs.unimal.ac.id | password123 |
| 👤 **User** (Sarah Nabila) | sarah@mhs.unimal.ac.id | password123 |

---

## 🔄 Alur Pendaftaran

```
Mahasiswa daftar kegiatan
         ↓
   Status: Menunggu
   (kuota belum berkurang)
         ↓
  Admin tinjau di tab Kelola
     ↙           ↘
 Setujui         Tolak
   ↓               ↓
Status:         Status:
Disetujui       Ditolak
Kuota -1      Kuota tetap
Slip terbit
```

---

## 🏗️ Arsitektur & Teknologi

```
EventKampus/
├── data/
│   ├── model/        → Event, Ticket, User, Category
│   ├── db/           → SQLite (EventDatabaseHelper)
│   ├── repository/   → EventRepository, AuthRepository
│   └── session/      → SessionManager (SharedPreferences)
├── ui/
│   ├── auth/         → LoginActivity, RegisterActivity
│   ├── home/         → HomeFragment
│   ├── explore/      → ExploreFragment
│   ├── detail/       → DetailEventActivity
│   ├── register/     → RegisterEventActivity
│   ├── ticket/       → TicketDetailActivity
│   ├── tickets/      → MyTicketsFragment
│   ├── admin/        → AdminParticipantsFragment, ManageParticipantsActivity
│   ├── manage/       → AddEditEventActivity, CropImageActivity, CropImageView
│   ├── profile/      → ProfileFragment
│   ├── certificate/  → MyCertificatesActivity
│   ├── map/          → LocationPickerActivity
│   └── web/          → CampusWebActivity
├── receiver/         → EventAlarmReceiver
└── util/             → NotificationHelper, QrCodeGenerator, SkpHelper, EventScheduler
```

| Komponen | Teknologi |
|---|---|
| Bahasa | Kotlin |
| UI | Material Design 3 + ViewBinding |
| Database | SQLite (tanpa Room/ORM) |
| Session | SharedPreferences |
| Notifikasi | NotificationCompat (lokal) |
| Peta Navigasi | Google Maps Intent |
| Peta Picker | OpenStreetMap + Leaflet.js (WebView) |
| Crop Gambar | Custom CropImageView (Canvas + Touch) |
| Web | Android WebView |
| Min SDK | API 24 — Android 7.0 |
| Target SDK | API 37 |

---

## 📦 Download & Instalasi

### Download APK
👉 **[Klik di sini untuk download APK terbaru](https://github.com/Rudi83/Event-Campus/releases/latest)**

### Langkah instalasi
1. Download file `.apk` dari link di atas
2. Buka file APK di perangkat Android
3. Jika muncul **"Install unknown apps"** → izinkan dari browser/file manager
4. Ikuti proses instalasi
5. Buka aplikasi → gunakan akun demo untuk mencoba

> Minimum: Android 7.0 (API 24) atau lebih baru

---

## 🚀 Build dari Source

```bash
git clone https://github.com/Rudi83/Event-Campus.git
# Buka di Android Studio → File → Open → pilih folder
# Tunggu Gradle sync → Run (Shift+F10)
```

**Requirement:** Android Studio Ladybug 2024.2+ · JDK 11+ · Android SDK API 24–37

---

## 📋 Riwayat Versi

| Versi | Tanggal | Ringkasan |
|---|---|---|
| **v1.1** | Februari 2026 | Crop banner manual, approve/reject fix, dark mode, redesain UI, role admin/user |
| **v1.0** | November 2026 | Rilis pertama — CRUD kegiatan, slip tiket, notifikasi, Maps, WebView |

---

## 👨‍💻 Developer

**Nasyiruddin** · NIM 240170050 · Teknik Informatika · UNIMAL  
📧 nasyiruddin836@gmail.com · Pemrograman Mobile — Semester 5, 2026

---

<p align="center">Dibuat dengan ❤️ untuk UNIMAL &nbsp;•&nbsp; EventKampus v1.1 &nbsp;•&nbsp; 2026</p>
