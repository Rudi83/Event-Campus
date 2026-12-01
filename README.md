# EventKampus 🎓

<p align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.webp" width="110" alt="EventKampus Logo"/>
</p>

<p align="center">
  <b>Aplikasi Android Informasi & Pendaftaran Kegiatan Kampus</b><br/>
  Universitas Malikussaleh (UNIMAL)
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/Min%20SDK-API%2024%20(Android%207.0)-orange" />
  <img src="https://img.shields.io/badge/Target%20SDK-API%2037-blue" />
  <img src="https://img.shields.io/badge/Version-1.1-success" />
  <img src="https://img.shields.io/badge/UI-Material%20Design%203-6750A4?logo=materialdesign&logoColor=white" />
</p>

<p align="center">
  <a href="https://github.com/Rudi83/Event-Campus/releases/latest">
    <img src="https://img.shields.io/badge/⬇️%20Download%20APK-EventKampus%20v1.1-0D47A1?style=for-the-badge" />
  </a>
</p>

---

## 📖 Tentang Aplikasi

**EventKampus** adalah aplikasi mobile Android yang memudahkan mahasiswa UNIMAL menemukan, mendaftar, dan mengikuti berbagai kegiatan kampus — seminar, workshop, lomba, dan kepanitiaan — langsung dari smartphone.

Aplikasi ini memiliki dua peran: **Admin** yang mengelola kegiatan dan menyetujui pendaftar, serta **Mahasiswa** yang mendaftar dan mengikuti kegiatan.

> Proyek Akhir Mata Kuliah **Pemrograman Mobile**  
> Program Studi Teknik Informatika — Universitas Malikussaleh (UNIMAL)  
> Semester 5 — 2026

---

## ✨ Fitur Aplikasi

### 👤 Mahasiswa
| Fitur | Keterangan |
|---|---|
| 🔐 **Autentikasi** | Register dengan validasi lengkap (NIM angka, format HP Indonesia, email valid), login, hapus akun |
| 🏠 **Beranda** | Daftar kegiatan terbaru dengan filter kategori |
| 🔍 **Eksplorasi** | Cari kegiatan + filter kategori, format (online/offline), harga, kuota, dan sorting |
| 📋 **Detail Kegiatan** | Info lengkap: pemateri, waktu, lokasi, fasilitas, syarat & ketentuan |
| 📝 **Pendaftaran** | Form daftar kegiatan — status awal "Menunggu" hingga disetujui admin |
| 🎟️ **E-Tiket + QR Code** | Tiket digital dengan QR Code presensi setelah pendaftaran disetujui |
| 🗺️ **Peta Lokasi** | Buka Google Maps / Maps browser untuk navigasi ke lokasi kegiatan |
| 🔔 **Notifikasi Lokal** | Konfirmasi pendaftaran & pengingat jadwal kegiatan |
| 🌐 **Portal UNIMAL** | Akses website kampus langsung dalam aplikasi (WebView) |
| 👤 **Profil** | Statistik event diikuti, poin SKP, e-sertifikat |
| 🌙 **Dark Mode** | Adaptif mengikuti mode gelap sistem Android |

### 🛡️ Admin
| Fitur | Keterangan |
|---|---|
| ➕ **Tambah Kegiatan** | Form lengkap dengan upload banner, kategori, kuota, harga, waktu otomatis dari date picker |
| ✏️ **Edit Kegiatan** | Ubah semua data kegiatan yang sudah ada |
| 🗑️ **Hapus Kegiatan** | Hapus permanen dengan konfirmasi dialog |
| 📋 **Kelola Peserta** | Lihat daftar pendaftar per event (tab Kelola) |
| ✅ **Setujui / Tolak** | Approve → kuota bertambah; Tolak → kuota dikembalikan jika sebelumnya disetujui |
| 🗺️ **Pilih Lokasi dari Maps** | Peta interaktif OpenStreetMap untuk memilih lokasi presisi |
| 📤 **Ekspor Nomor WA** | Unduh daftar nomor WhatsApp peserta per event |
| 🔗 **Link Sertifikat** | Input link Google Drive sertifikat per event |

---

## 🔑 Akun Demo

> Di halaman login, ketuk baris akun untuk mengisi otomatis

| Role | Email | Password |
|---|---|---|
| 🛡️ **Admin** | nasyir@mhs.unimal.ac.id | password123 |
| 👤 **User** | sarah@mhs.unimal.ac.id | password123 |

---

## 🔄 Alur Pendaftaran

```
Mahasiswa daftar kegiatan
        ↓
  Status: Menunggu
  (kuota belum terhitung)
        ↓
  Admin tinjau di tab Kelola
        ↓
   ┌────┴────┐
Setujui     Tolak
   ↓           ↓
Status:     Status:
Disetujui   Ditolak
Kuota -1    Kuota tetap
E-Tiket
terbit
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
│   ├── manage/       → AddEditEventActivity
│   ├── profile/      → ProfileFragment
│   ├── certificate/  → MyCertificatesActivity
│   └── web/          → CampusWebActivity
└── util/             → NotificationHelper, QrCodeGenerator, SkpHelper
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
| Web | Android WebView |
| Min SDK | API 24 — Android 7.0 Nougat |
| Target SDK | API 37 |

---

## 📦 Download & Instalasi

### Download APK
👉 **[Klik di sini untuk download APK terbaru](https://github.com/Rudi83/Event-Campus/releases/latest)**

### Langkah instalasi
1. Download file `.apk` dari link di atas
2. Buka file APK di perangkat Android
3. Jika muncul **"Install unknown apps"** → izinkan dari browser atau file manager
4. Ikuti proses instalasi
5. Buka aplikasi → gunakan akun demo untuk mencoba

> **Minimum:** Android 7.0 (Nougat / API 24) atau lebih baru

---

## 🚀 Build dari Source

```bash
# Clone repository
git clone https://github.com/Rudi83/Event-Campus.git

# Buka di Android Studio
# File → Open → pilih folder Event-Campus

# Tunggu Gradle sync, lalu Run (Shift+F10)
```

**Requirement:** Android Studio Ladybug 2024.2+ · JDK 11+ · Android SDK API 24–37

---

## 📋 Riwayat Versi

| Versi | Tanggal | Ringkasan |
|---|---|---|
| **v1.1** | November 2026 | Perbaikan scroll keyboard, kuota pending approval, kelola peserta per event, hapus akun, upload banner, dark mode, icon baru |
| **v1.0** | November 2026 | Rilis pertama — CRUD kegiatan, e-tiket QR, notifikasi, Maps, WebView, role admin/user |

---

## 👨‍💻 Developer

**Nasyiruddin**  
NIM: 240170050 · Teknik Informatika  
Universitas Malikussaleh (UNIMAL)  
📧 nasyir@mhs.unimal.ac.id  

> Mata Kuliah: Pemrograman Mobile — Semester 5, 2026

---

<p align="center">Dibuat dengan ❤️ untuk UNIMAL &nbsp;•&nbsp; EventKampus v1.1 &nbsp;•&nbsp; 2026</p>
