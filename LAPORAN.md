# LAPORAN PROYEK AKHIR
## Mata Kuliah Pemrograman Mobile

---

| | |
|---|---|
| **Nama** | Nasyiruddin |
| **NIM** | 240170050 |
| **Program Studi** | Teknik Informatika |
| **Universitas** | Universitas Malikussaleh (UNIMAL) |
| **Mata Kuliah** | Pemrograman Mobile |
| **Dosen Pengampu** | *(isi nama dosen)* |
| **Semester** | 5 (Lima) — Tahun Ajaran 2025/2026 |
| **Nama Aplikasi** | EventKampus |
| **Versi** | 1.1 |
| **Platform** | Android (Min SDK 24 / Android 7.0) |
| **Link Repository** | https://github.com/Rudi83/Event-Campus |
| **Link APK** | https://github.com/Rudi83/Event-Campus/releases/latest |

---

## BAB 1 — DESKRIPSI APLIKASI

### 1.1 Latar Belakang

Informasi kegiatan kampus seperti seminar, workshop, lomba, dan kepanitiaan selama ini disebarkan secara manual melalui poster fisik atau grup media sosial yang tidak terstruktur. Hal ini menyulitkan mahasiswa menemukan informasi yang relevan dan mempersulit panitia mengelola pendaftaran peserta secara efisien.

### 1.2 Tujuan

Membangun aplikasi mobile Android yang menyediakan platform terpusat bagi mahasiswa UNIMAL untuk:
- Menemukan dan mendaftar kegiatan kampus dengan mudah
- Mendapatkan konfirmasi pendaftaran dan slip tiket digital
- Admin dapat mengelola kegiatan dan menyetujui/menolak pendaftar

### 1.3 Deskripsi Aplikasi

**EventKampus** adalah aplikasi Android yang memudahkan mahasiswa UNIMAL mengakses informasi dan mendaftar kegiatan kampus langsung dari smartphone.

Aplikasi memiliki dua peran pengguna:
- **Admin (Nasyiruddin)** — menambah, mengedit, menghapus kegiatan, mengelola pendaftar
- **Mahasiswa (Sarah Nabila, dll.)** — mendaftar kegiatan, mendapatkan slip tiket, melihat profil SKP

### 1.4 Fitur Aplikasi

#### Fitur Mahasiswa
| No | Fitur | Keterangan |
|---|---|---|
| 1 | Autentikasi | Register & login dengan validasi lengkap |
| 2 | Beranda | Daftar kegiatan terbaru dengan filter kategori |
| 3 | Eksplorasi | Pencarian + filter multi-kriteria + sorting |
| 4 | Detail Kegiatan | Info lengkap pemateri, waktu, lokasi, fasilitas |
| 5 | Pendaftaran | Form daftar, status awal "Menunggu" |
| 6 | Slip Tiket | Slip digital dengan nomor registrasi & QR Code |
| 7 | Peta Lokasi | Navigasi via Google Maps |
| 8 | Notifikasi Lokal | Konfirmasi pendaftaran & pengingat jadwal |
| 9 | Portal UNIMAL | WebView website kampus in-app |
| 10 | Profil | Statistik event, poin SKP, e-sertifikat |
| 11 | Dark Mode | Adaptif mode gelap sistem Android |
| 12 | Hapus Akun | Hapus akun sendiri dari dalam aplikasi |

#### Fitur Admin
| No | Fitur | Keterangan |
|---|---|---|
| 1 | Tambah Kegiatan | Form lengkap dengan upload banner + crop manual |
| 2 | Edit Kegiatan | Ubah semua data kegiatan |
| 3 | Hapus Kegiatan | Hapus dengan konfirmasi |
| 4 | Crop Banner | Crop manual in-app rasio 16:9 |
| 5 | Kelola Peserta | Lihat pendaftar per event |
| 6 | Setujui / Tolak | Approve/reject dengan update kuota otomatis |
| 7 | Pilih Lokasi | Peta interaktif OpenStreetMap |
| 8 | Ekspor Kontak | Unduh nomor WA peserta |
| 9 | Link Sertifikat | Input link Google Drive sertifikat |

---

## BAB 2 — DESAIN UI

### 2.1 Panduan Desain

Aplikasi mengikuti **Material Design 3** (Material You) dari Google.

| Elemen | Light Mode | Dark Mode |
|---|---|---|
| Primary | #1A56DB (Biru) | #60A5FA |
| Secondary | #F59E0B (Amber) | #FCD34D |
| Background | #F9FAFB | #111827 |
| Surface Card | #FFFFFF | #1F2937 |
| Text Primary | #111827 | #F9FAFB |
| Text Secondary | #6B7280 | #9CA3AF |

**Warna per Kategori:**
| Kategori | Warna Strip |
|---|---|
| Seminar | Biru #1A56DB |
| Workshop | Amber #D97706 |
| Lomba | Ungu #7C3AED |
| Kepanitiaan | Hijau #059669 |
| Lainnya | Abu #6B7280 |

### 2.2 Navigasi Aplikasi

```
LoginActivity
    └── MainActivity (Bottom Navigation 4 tab)
            ├── Beranda (HomeFragment)
            │     └── DetailEventActivity
            │           ├── RegisterEventActivity → TicketDetailActivity
            │           └── AddEditEventActivity (admin)
            │                 └── CropImageActivity (crop banner)
            ├── Eksplorasi (ExploreFragment)
            │     └── DetailEventActivity (sama)
            ├── Tiket Saya / Kelola
            │     ├── MyTicketsFragment → TicketDetailActivity (user)
            │     └── AdminParticipantsFragment → ManageParticipantsActivity (admin)
            └── Profil (ProfileFragment)
                  └── CampusWebActivity (WebView)
```

### 2.3 Deskripsi Layar Utama

**Login & Register** — Form dengan validasi real-time, dua baris demo account (Admin & User) yang bisa diketuk untuk isi otomatis.

**Beranda** — Header sapaan personal + hero banner compact + chip kategori horizontal + daftar event dengan card berstrip warna per kategori.

**Card Event** — Strip warna kiri per kategori, badge harga, judul, pemateri, tanggal+lokasi 1 baris, quota progress bar. Banner foto muncul jika admin upload.

**Detail Event** — CollapsingToolbar dengan banner foto/gradient + scrim gelap agar teks terbaca. Info kegiatan dalam card, tombol Maps & Reminder, bagian Deskripsi/Fasilitas/Syarat. Tombol kelola hanya untuk admin.

**Crop Banner** — Layar hitam fullscreen, gambar tampil fit center, kotak crop dengan 4 sudut handle putih, grid 3×3, rasio 16:9 terkunci. Geser kotak untuk pindah, tarik sudut untuk resize.

**Slip Tiket** — Card formal dengan header gradient navy, nomor registrasi monospace, detail peserta & kegiatan, info "Tunjukkan kepada panitia".

**Tab Kelola (Admin)** — Daftar event dengan badge jumlah peserta per status (Menunggu/Disetujui/Ditolak). Ketuk event untuk buka halaman kelola peserta lengkap.

**Profil** — Avatar inisial, badge role (Administrator/Mahasiswa), statistik 3 kolom, menu navigasi, tombol Keluar dan Hapus Akun.

---

## BAB 3 — STRUKTUR DATA

### 3.1 Mekanisme Penyimpanan

| Data | Mekanisme | Keterangan |
|---|---|---|
| Kegiatan (events) | SQLite | Tabel `events` di `event_kampus.db` |
| Tiket (tickets) | SQLite | Tabel `tickets` di `event_kampus.db` |
| Data Pengguna | SharedPreferences | JSON array di `event_kampus_registered_users` |
| Sesi Login | SharedPreferences | Key-value di `event_kampus_user_session` |
| Link Sertifikat | SharedPreferences | Per event ID di `cert_link_store` |

### 3.2 Entity Relationship Diagram (ERD)

```
┌──────────────────────────────────────┐
│                USERS                 │
│         (SharedPreferences)          │
├──────────────────────────────────────┤
│ PK  id            : String           │
│     namaLengkap   : String           │
│     nim           : String (unik)    │
│     email         : String (unik)    │
│     prodi         : String           │
│     noWhatsapp    : String           │
│     password      : String           │
│     role          : String           │
│                  admin / user        │
└───────────────┬──────────────────────┘
                │ 1
                │ mendaftar
                │ N
┌───────────────▼──────────────────────────┐     ┌──────────────────────────────────────┐
│                TICKETS                   │     │               EVENTS                 │
│            (SQLite)                      │     │             (SQLite)                 │
├──────────────────────────────────────────┤     ├──────────────────────────────────────┤
│ PK  ticket_id        : TEXT              │ N   │ PK  id              : TEXT           │
│ FK  event_id         : TEXT ────────────►│  1  │     title           : TEXT           │
│     event_title      : TEXT (denormal)   │     │     category        : TEXT           │
│     event_category   : TEXT             │     │     organizer       : TEXT           │
│     event_date_time  : TEXT             │     │     speaker         : TEXT           │
│     event_location   : TEXT             │     │     date_time       : TEXT           │
│     participant_name : TEXT             │     │     location        : TEXT           │
│     participant_nim  : TEXT             │     │     is_online       : INTEGER        │
│     participant_prodi: TEXT             │     │     quota           : INTEGER        │
│     qr_token         : TEXT             │     │     registered_count: INTEGER        │
│     registered_date  : TEXT             │     │     price           : REAL           │
│     status           : TEXT             │     │     description     : TEXT           │
│       Menunggu / Disetujui /            │     │     benefits        : TEXT           │
│       Ditolak / Hadir / Batal           │     │     terms           : TEXT           │
│     price            : REAL             │     │     created_at      : INTEGER        │
└──────────────────────────────────────────┘     │     start_epoch     : INTEGER        │
                                                 │     end_epoch       : INTEGER        │
                                                 │     banner_uri      : TEXT           │
                                                 └──────────────────────────────────────┘
```

### 3.3 Penjelasan Kolom Penting

#### Tabel `events`
| Kolom | Tipe | Keterangan |
|---|---|---|
| `id` | TEXT PK | Format: `EVT-XXXXXX` |
| `registered_count` | INTEGER | Hanya bertambah saat admin **setujui** (bukan saat daftar) |
| `benefits` / `terms` | TEXT | Multiple nilai dipisah delimiter `|||` |
| `start_epoch` / `end_epoch` | INTEGER | Epoch millis untuk alarm otomatis |
| `banner_uri` | TEXT | URI lokal gambar banner hasil crop (kosong = gradient default) |

#### Tabel `tickets`
| Kolom | Tipe | Keterangan |
|---|---|---|
| `ticket_id` | TEXT PK | Format: `TCK-XXXXXX` |
| `qr_token` | TEXT | Format: `EVENTCAMPUS\|eventId\|ticketId\|nim` |
| `status` | TEXT | Alur: Menunggu → Disetujui/Ditolak → Hadir |

### 3.4 Alur Data Pendaftaran

```
Mahasiswa submit form
        ↓
INSERT tickets (status = "Menunggu")
registered_count TIDAK berubah
        ↓
Admin buka tab Kelola → ketuk event
        ↓
   Setujui?               Tolak?
      ↓                      ↓
UPDATE status           UPDATE status
= "Disetujui"          = "Ditolak"
registered_count + 1   (jika sebelumnya
                        Disetujui:
                        registered_count - 1)
```

---

## BAB 4 — FITUR ANDROID NATIVE

| Fitur | Implementasi | Kelas Terkait |
|---|---|---|
| **Notifikasi Lokal** | `NotificationCompat` — konfirmasi pendaftaran & pengingat jadwal | `NotificationHelper` |
| **Google Maps / Lokasi** | `Intent(ACTION_VIEW, geo:...)` — navigasi ke lokasi event | `DetailEventActivity` |
| **Kamera / Galeri** | `ActivityResultContracts.GetContent()` — upload banner event | `AddEditEventActivity` |
| **Crop Gambar** | `CropImageView` custom (Canvas + MotionEvent) — crop manual 16:9 | `CropImageActivity`, `CropImageView` |
| **WebView** | Portal website UNIMAL in-app | `CampusWebActivity` |
| **SQLite Database** | `SQLiteOpenHelper` — CRUD kegiatan & tiket | `EventDatabaseHelper` |
| **SharedPreferences** | Manajemen akun & sesi login | `AuthRepository`, `SessionManager` |
| **AlarmManager** | Alarm otomatis saat event mulai & jendela absensi | `EventScheduler`, `EventAlarmReceiver` |
| **FileProvider** | URI aman untuk file crop banner | `AndroidManifest.xml` |

---

## BAB 5 — SCREENSHOT APLIKASI

> *Tambahkan screenshot perangkat di sini*

| Layar | Deskripsi |
|---|---|
| Login | Form login dengan demo account |
| Register | Form registrasi dengan 37 prodi UNIMAL |
| Beranda (Admin) | Strip kategori, hero banner, daftar event |
| Beranda (User) | Tampilan tanpa tombol tambah |
| Eksplorasi | Search bar compact + filter chip + sort |
| Detail Event (Foto) | Banner foto dengan scrim + info lengkap |
| Detail Event (Gradient) | Banner gradient navy default |
| Form Tambah Kegiatan | Form upload banner, date picker |
| Crop Banner | Layar crop manual 16:9 |
| Slip Tiket | Kartu tiket formal + nomor registrasi |
| Tab Kelola (Admin) | Daftar event dengan badge status peserta |
| Kelola Peserta | Daftar pendaftar + tombol Setujui/Tolak |
| Profil Admin | Badge Administrator, statistik admin |
| Profil User | Badge Mahasiswa, statistik SKP |
| Dark Mode | Tampilan mode gelap |

---

## BAB 6 — STRUKTUR PROYEK

```
app/src/main/
├── java/com/example/eventkampus/
│   ├── MainActivity.kt
│   ├── data/
│   │   ├── db/            EventDatabaseHelper.kt
│   │   ├── model/         Event.kt, Ticket.kt, User.kt, Category.kt
│   │   ├── repository/    EventRepository.kt, AuthRepository.kt
│   │   └── session/       SessionManager.kt
│   ├── receiver/          EventAlarmReceiver.kt
│   ├── ui/
│   │   ├── adapter/       EventAdapter.kt, TicketAdapter.kt, CategoryAdapter.kt
│   │   ├── admin/         AdminParticipantsFragment.kt, ManageParticipantsActivity.kt
│   │   │                  GroupedParticipantsAdapter.kt, ParticipantAdapter.kt
│   │   │                  AdminParticipantsAdapter.kt, AdminDetailBottomSheet.kt
│   │   ├── auth/          LoginActivity.kt, RegisterActivity.kt
│   │   ├── attendance/    AttendanceActivity.kt
│   │   ├── certificate/   MyCertificatesActivity.kt, CertificateAdapter.kt
│   │   ├── detail/        DetailEventActivity.kt
│   │   ├── explore/       ExploreFragment.kt
│   │   ├── home/          HomeFragment.kt
│   │   ├── manage/        AddEditEventActivity.kt, CropImageActivity.kt, CropImageView.kt
│   │   ├── map/           LocationPickerActivity.kt
│   │   ├── profile/       ProfileFragment.kt
│   │   ├── register/      RegisterEventActivity.kt
│   │   ├── ticket/        TicketDetailActivity.kt
│   │   ├── tickets/       MyTicketsFragment.kt
│   │   └── web/           CampusWebActivity.kt
│   └── util/
│       ├── NotificationHelper.kt
│       ├── QrCodeGenerator.kt
│       ├── SkpHelper.kt
│       ├── EventScheduler.kt
│       └── CertificateLinkStore.kt
└── res/
    ├── drawable/      Ikon & background (35 file)
    ├── layout/        Layout XML (27 file)
    ├── values/        strings.xml (161 string), colors.xml, themes.xml
    ├── values-night/  colors.xml (dark mode override)
    └── xml/           network_security_config.xml, file_provider_paths.xml
```

---

## BAB 7 — VALIDASI & KETAHANAN

### Form Validation
| Form | Validasi yang Diterapkan |
|---|---|
| **Register Akun** | Nama (hanya huruf, min 3), NIM (hanya angka, 5-15 digit), email (format valid), HP (format Indonesia +62/0), password (min 6 char), konfirmasi password cocok |
| **Tambah/Edit Event** | Judul (5-120 char), kategori wajib pilih, kuota (1-10.000), harga (0-10 juta), deskripsi (min 10 char) |
| **Daftar Event** | Nama peserta (hanya huruf), NIM (hanya angka), HP (format Indonesia) |
| **Login** | Email/NIM tidak kosong, format email jika berisi '@', password min 6 char |

### Error Handling
- **Kegagalan jaringan** (WebView) — tampilkan error state + tombol Muat Ulang
- **URI gambar hangus** — banner tidak tampil, fallback ke gradient (tidak crash)
- **Kuota penuh** — dialog informatif sebelum submit form
- **Sudah terdaftar** — dialog peringatan, tidak bisa daftar dua kali
- **QR Code gagal render** — tampilkan placeholder, tidak crash
- **Tombol submit disabled** saat proses berlangsung (anti double-submit)

---

## BAB 8 — KESIMPULAN

EventKampus berhasil dibangun sebagai aplikasi Android yang:

1. **Fungsional** — CRUD kegiatan, sistem pendaftaran dengan approval workflow, slip tiket digital
2. **Native Android** — memanfaatkan notifikasi lokal, Google Maps, galeri, WebView, SQLite
3. **UI/UX** — Material Design 3, konsisten, mendukung dark mode, card berstrip warna per kategori
4. **Robust** — validasi form lengkap, error handling di semua titik kritis, tidak force close
5. **Distribusi** — APK tersedia di GitHub Releases, dapat diinstal di perangkat lain

---

*Nasyiruddin — NIM 240170050 — Teknik Informatika UNIMAL — Pemrograman Mobile 2026*
