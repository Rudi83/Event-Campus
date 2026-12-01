# Laporan Singkat Proyek Akhir
## Mata Kuliah Pemrograman Mobile

---

| | |
|---|---|
| **Nama** | Nasyiruddin |
| **NIM** | 240170050 |
| **Program Studi** | Teknik Informatika |
| **Universitas** | Universitas Malikussaleh (UNIMAL) |
| **Mata Kuliah** | Pemrograman Mobile |
| **Semester** | 5 (Lima) — 2026 |
| **Nama Aplikasi** | EventKampus |
| **Versi** | 1.1 |
| **Platform** | Android (Min SDK 24 / Android 7.0) |

---

## 1. Deskripsi Aplikasi

**EventKampus** adalah aplikasi mobile berbasis Android yang dirancang untuk memudahkan mahasiswa Universitas Malikussaleh (UNIMAL) dalam mengakses informasi, mendaftar, dan mengelola kegiatan kampus secara digital.

### Latar Belakang

Selama ini informasi kegiatan kampus seperti seminar, workshop, lomba, dan kepanitiaan disebarkan secara manual melalui poster fisik atau grup media sosial yang tidak terstruktur. Hal ini menyulitkan mahasiswa untuk menemukan informasi yang relevan, serta menyulitkan panitia dalam mengelola pendaftaran peserta.

### Solusi

EventKampus menyediakan platform terpusat berbasis Android di mana:
- **Mahasiswa** dapat menemukan, mendaftar, dan mendapatkan e-tiket kegiatan
- **Admin/Panitia** dapat menambah kegiatan, meninjau pendaftar, dan menyetujui/menolak peserta

### Fitur Utama

**Untuk Mahasiswa:**
- Registrasi & login akun dengan validasi lengkap
- Jelajahi kegiatan dengan filter kategori, format, harga, dan kuota
- Daftar kegiatan dengan form validasi (NIM angka, format HP Indonesia)
- Tiket digital dengan QR Code presensi unik
- Notifikasi lokal konfirmasi pendaftaran dan pengingat jadwal
- Navigasi lokasi kegiatan via Google Maps
- Portal website UNIMAL terintegrasi (WebView)
- Profil dengan statistik event, poin SKP, dan e-sertifikat
- Dukungan mode gelap (Dark Mode)

**Untuk Admin:**
- Tambah/edit/hapus kegiatan dengan form lengkap
- Upload banner kegiatan dari galeri perangkat
- Pilih lokasi presisi via peta interaktif OpenStreetMap
- Kelola pendaftar per event — setujui atau tolak
- Kuota event baru bertambah setelah admin menyetujui (bukan langsung saat daftar)
- Ekspor nomor WhatsApp peserta
- Input link Google Drive untuk e-sertifikat

---

## 2. Desain UI

### Panduan Desain

Aplikasi mengikuti **Material Design 3** (Material You) dari Google dengan penyesuaian identitas kampus.

| Elemen | Nilai |
|---|---|
| **Primary Color** | Navy #0D47A1 (identitas akademik) |
| **Secondary Color** | Orange #FF8F00 (aksi & badge) |
| **Background** | #F8FAFC (light) / #0F172A (dark) |
| **Surface Card** | #FFFFFF (light) / #1E293B (dark) |
| **Typography** | Material Design 3 default (Roboto) |
| **Corner Radius** | 10–18dp (konsisten di semua card) |

### Struktur Navigasi

```
LoginActivity
    └── MainActivity (Bottom Navigation 4 tab)
            ├── Beranda (HomeFragment)
            │     └── DetailEventActivity
            │           ├── RegisterEventActivity → TicketDetailActivity
            │           └── AddEditEventActivity (admin)
            ├── Eksplorasi (ExploreFragment)
            │     └── DetailEventActivity (sama)
            ├── Tiket Saya / Kelola
            │     ├── MyTicketsFragment (user) → TicketDetailActivity
            │     └── AdminParticipantsFragment (admin) → ManageParticipantsActivity
            └── Profil (ProfileFragment)
                  └── CampusWebActivity
```

### Deskripsi Layar Utama

**Login & Register**
Tampilan full-screen dengan hero banner gradient navy. Form login memiliki dua baris demo account yang bisa diketuk untuk mengisi otomatis. Keyboard terdeteksi dan layar scroll otomatis agar tidak ada field yang tertutup.

**Beranda (Home)**
Header sapaan personal dengan nama dan role (Admin Kampus / Mahasiswa). Chip filter kategori horizontal. RecyclerView daftar event dengan card yang menampilkan banner gradient, badge kategori, badge harga, quota progress bar, dan informasi waktu & lokasi.

**Eksplorasi**
Header compact — judul "Eksplorasi" sejajar dengan search bar. Filter chip kategori dan sort dapat digeser horizontal. Empty state dengan ikon dan tombol reset filter.

**Detail Event**
CollapsingToolbarLayout dengan banner gradient. Card info: waktu, lokasi, kuota, harga. Tombol Peta Lokasi (buka Google Maps) dan Ingatkan Saya (notifikasi lokal). Bagian Deskripsi, Fasilitas, dan Syarat. Tombol daftar / lihat tiket di bottom bar. Card Kelola hanya muncul untuk admin.

**E-Tiket**
Card tiket formal dengan QR Code yang di-generate langsung di perangkat (tanpa library eksternal) menggunakan algoritma custom berbasis SHA-256 hash. Nomor tiket unik format TCK-XXXXXX.

**Tab Kelola (Admin)**
Daftar event dengan badge jumlah peserta per status (Menunggu / Disetujui / Ditolak). Ketuk event untuk membuka halaman kelola peserta lengkap dengan filter dan tombol Setujui/Tolak.

**Profil**
Avatar inisial nama dalam lingkaran gradient. Badge role (Administrator / Mahasiswa). Statistik 3 kolom. Menu navigasi ke sertifikat, akademik, portal web. Tombol Keluar dan Hapus Akun.

---

## 3. Struktur Data

Aplikasi menggunakan dua mekanisme penyimpanan:

- **SQLite** — untuk data kegiatan (events) dan tiket (tickets) via `EventDatabaseHelper`
- **SharedPreferences** — untuk data pengguna (users) via `AuthRepository` dan sesi login via `SessionManager`

### 3.1 Entity Relationship Diagram (ERD)

```
┌─────────────────────────────────────────┐
│                  USERS                  │
│         (SharedPreferences JSON)        │
├─────────────────────────────────────────┤
│ PK  id            : String (USR-xxx)    │
│     namaLengkap   : String              │
│     nim           : String              │
│     email         : String (unique)     │
│     prodi         : String              │
│     noWhatsapp    : String              │
│     password      : String              │
│     role          : String (admin/user) │
└───────────────┬─────────────────────────┘
                │ 1
                │ mendaftar
                │ N
┌───────────────▼──────────────────────────┐       ┌────────────────────────────────┐
│                TICKETS                   │       │             EVENTS             │
│            (SQLite Table)                │       │          (SQLite Table)        │
├──────────────────────────────────────────┤       ├────────────────────────────────┤
│ PK  ticket_id        : TEXT              │  N    │ PK  id              : TEXT     │
│ FK  event_id         : TEXT ────────────────────►│     title           : TEXT     │
│     event_title      : TEXT (denormal.)  │       │     category        : TEXT     │
│     event_category   : TEXT              │       │     organizer       : TEXT     │
│     event_date_time  : TEXT              │       │     speaker         : TEXT     │
│     event_location   : TEXT              │       │     date_time       : TEXT     │
│     participant_name : TEXT              │       │     location        : TEXT     │
│     participant_nim  : TEXT              │       │     is_online       : INTEGER  │
│     participant_prodi: TEXT              │       │     quota           : INTEGER  │
│     qr_token         : TEXT              │       │     registered_count: INTEGER  │
│     registered_date  : TEXT              │       │     price           : REAL     │
│     status           : TEXT              │       │     description     : TEXT     │
│     price            : REAL              │       │     benefits        : TEXT     │
└──────────────────────────────────────────┘       │     terms           : TEXT     │
                                                   │     created_at      : INTEGER  │
                                                   │     start_epoch     : INTEGER  │
                                                   │     end_epoch       : INTEGER  │
                                                   └────────────────────────────────┘
```

### 3.2 Penjelasan Tabel

#### Tabel `events` (SQLite)

| Kolom | Tipe | Keterangan |
|---|---|---|
| `id` | TEXT PK | Format: `EVT-XXXXXX` |
| `title` | TEXT | Judul kegiatan (5–120 karakter) |
| `category` | TEXT | Seminar, Workshop, Lomba, dll |
| `organizer` | TEXT | Nama ormawa/penyelenggara |
| `speaker` | TEXT | Nama pemateri/narasumber |
| `date_time` | TEXT | Format: "Senin, 18 Nov 2026 • 09:00 - 12:00 WIB" |
| `location` | TEXT | Nama ruangan / "Zoom" jika online |
| `is_online` | INTEGER | 0 = offline, 1 = online |
| `quota` | INTEGER | Total kuota peserta |
| `registered_count` | INTEGER | Jumlah peserta yang **disetujui** |
| `price` | REAL | Harga HTM (0.0 = gratis) |
| `description` | TEXT | Deskripsi panjang kegiatan |
| `benefits` | TEXT | Fasilitas, dipisah delimiter `|||` |
| `terms` | TEXT | Syarat, dipisah delimiter `|||` |
| `created_at` | INTEGER | Epoch millis waktu dibuat |
| `start_epoch` | INTEGER | Epoch millis waktu mulai |
| `end_epoch` | INTEGER | Epoch millis waktu selesai |

#### Tabel `tickets` (SQLite)

| Kolom | Tipe | Keterangan |
|---|---|---|
| `ticket_id` | TEXT PK | Format: `TCK-XXXXXX` |
| `event_id` | TEXT FK | Referensi ke `events.id` |
| `event_title` | TEXT | Denormalisasi untuk performa |
| `event_category` | TEXT | Denormalisasi |
| `event_date_time` | TEXT | Denormalisasi |
| `event_location` | TEXT | Denormalisasi |
| `participant_name` | TEXT | Nama lengkap pendaftar |
| `participant_nim` | TEXT | NIM pendaftar |
| `participant_prodi` | TEXT | Program studi |
| `qr_token` | TEXT | Format: `EVENTCAMPUS|eventId|ticketId|nim` |
| `registered_date` | TEXT | Tanggal & jam daftar |
| `status` | TEXT | Menunggu / Disetujui / Ditolak / Hadir / Batal |
| `price` | REAL | Harga saat daftar |

#### Data `users` (SharedPreferences JSON)

| Field | Tipe | Keterangan |
|---|---|---|
| `id` | String | Format: `USR-XXXXXXXX` |
| `namaLengkap` | String | Nama lengkap |
| `nim` | String | 5–15 digit angka |
| `email` | String | Unik, format email valid |
| `prodi` | String | Dari dropdown 37 prodi UNIMAL |
| `noWhatsapp` | String | Format Indonesia (+62/08xx) |
| `password` | String | Disimpan plaintext (scope lokal) |
| `role` | String | `"admin"` atau `"user"` |

### 3.3 Alur Data Pendaftaran

```
Mahasiswa submit form
        ↓
EventRepository.registerEvent()
        ↓
INSERT INTO tickets
  status = "Menunggu"
  (registered_count TIDAK diubah)
        ↓
Admin buka tab Kelola → ketuk event
        ↓
ManageParticipantsActivity
        ↓
   Setujui?               Tolak?
      ↓                      ↓
UPDATE tickets         UPDATE tickets
  status="Disetujui"     status="Ditolak"
      ↓
UPDATE events
  registered_count + 1
      ↓
Kuota tampil berkurang
```

---

## 4. Fitur Android Native yang Digunakan

| Fitur | Implementasi |
|---|---|
| **Notifikasi Lokal** | `NotificationCompat` — konfirmasi pendaftaran & pengingat jadwal |
| **Google Maps / Lokasi** | `Intent(ACTION_VIEW, geo:...)` — navigasi ke lokasi event |
| **Kamera / Galeri** | `ActivityResultContracts.GetContent` — upload banner event |
| **WebView** | `CampusWebActivity` — portal website UNIMAL in-app |
| **SQLite Database** | `SQLiteOpenHelper` — CRUD kegiatan dan tiket |
| **SharedPreferences** | Manajemen akun dan sesi login |

---

## 5. Screenshot

> *Tambahkan screenshot perangkat di sini*

| Layar | File Screenshot |
|---|---|
| Login | *(tambahkan gambar)* |
| Beranda | *(tambahkan gambar)* |
| Eksplorasi | *(tambahkan gambar)* |
| Detail Event | *(tambahkan gambar)* |
| Form Daftar | *(tambahkan gambar)* |
| E-Tiket + QR Code | *(tambahkan gambar)* |
| Tab Kelola (Admin) | *(tambahkan gambar)* |
| Kelola Peserta | *(tambahkan gambar)* |
| Tambah Kegiatan | *(tambahkan gambar)* |
| Profil Admin | *(tambahkan gambar)* |
| Profil Mahasiswa | *(tambahkan gambar)* |
| Dark Mode | *(tambahkan gambar)* |

---

## 6. Struktur Proyek

```
app/
├── src/main/
│   ├── java/com/example/eventkampus/
│   │   ├── data/
│   │   │   ├── db/            EventDatabaseHelper.kt
│   │   │   ├── model/         Event.kt, Ticket.kt, User.kt, Category.kt
│   │   │   ├── repository/    EventRepository.kt, AuthRepository.kt
│   │   │   └── session/       SessionManager.kt
│   │   ├── ui/
│   │   │   ├── auth/          LoginActivity.kt, RegisterActivity.kt
│   │   │   ├── home/          HomeFragment.kt
│   │   │   ├── explore/       ExploreFragment.kt
│   │   │   ├── detail/        DetailEventActivity.kt
│   │   │   ├── register/      RegisterEventActivity.kt
│   │   │   ├── ticket/        TicketDetailActivity.kt
│   │   │   ├── tickets/       MyTicketsFragment.kt
│   │   │   ├── admin/         AdminParticipantsFragment.kt
│   │   │   │                  ManageParticipantsActivity.kt
│   │   │   │                  GroupedParticipantsAdapter.kt
│   │   │   │                  ParticipantAdapter.kt
│   │   │   ├── manage/        AddEditEventActivity.kt
│   │   │   ├── profile/       ProfileFragment.kt
│   │   │   ├── certificate/   MyCertificatesActivity.kt
│   │   │   ├── map/           LocationPickerActivity.kt
│   │   │   └── web/           CampusWebActivity.kt
│   │   ├── util/
│   │   │   ├── NotificationHelper.kt
│   │   │   ├── QrCodeGenerator.kt
│   │   │   ├── SkpHelper.kt
│   │   │   ├── EventScheduler.kt
│   │   │   └── CertificateLinkStore.kt
│   │   └── MainActivity.kt
│   └── res/
│       ├── layout/            30+ file layout XML
│       ├── drawable/          Ikon & background drawable
│       ├── values/            strings.xml (161 string), colors.xml, themes.xml
│       └── values-night/      colors.xml (dark mode override)
└── build.gradle.kts           Min SDK 24, Target SDK 37
```

---

## 7. Kesimpulan

EventKampus berhasil dibangun sebagai aplikasi Android yang memanfaatkan kemampuan native perangkat (notifikasi, kamera/galeri, Google Maps, WebView) dengan antarmuka Material Design 3 yang konsisten dan adaptif di berbagai ukuran layar serta mendukung mode gelap. Aplikasi telah diuji pada emulator dan perangkat fisik, serta didistribusikan melalui GitHub Releases.

---

*Nasyiruddin — NIM 240170050 — Teknik Informatika UNIMAL — Pemrograman Mobile 2026*
