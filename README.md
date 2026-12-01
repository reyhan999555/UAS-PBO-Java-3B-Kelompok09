<div align="center">

# 🏋️ FITZONE GYM

### Membership & Booking System

**Aplikasi desktop untuk mengelola data anggota, booking personal trainer, pembayaran, dan presensi gym.**

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-5382A1?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![XAMPP](https://img.shields.io/badge/XAMPP-Server-FB7A24?style=for-the-badge&logo=xampp&logoColor=white)
![VS Code](https://img.shields.io/badge/VS%20Code-IDE-007ACC?style=for-the-badge&logo=visualstudiocode&logoColor=white)

![Status](https://img.shields.io/badge/status-selesai-C6F54B?style=flat-square)
![Tugas](https://img.shields.io/badge/UAS-Pemrograman%20Berorientasi%20Objek-1E2A3A?style=flat-square)

**Kelas 3B Sistem Informasi • Kelompok 09** • Bunga Aulia Raya • Reyhan Sulaiman • Khalid Abdulmalik

**[Kelompok](#-identitas-kelompok)** • **[Fitur](#-fitur)** • **[Tampilan](#-tampilan-aplikasi)** • **[Arsitektur](#-arsitektur)** • **[OOP](#-penerapan-konsep-oop)** • **[Database](#-database)** • **[Instalasi](#-cara-menjalankan)** • **[Login](#-akun-login)**

<br>

<img src="docs/screenshots/dashboard.png" alt="Dashboard FITZONE GYM" width="90%">

<sub><i>FITZONE — Keep Moving. Keep Improving.</i></sub>

</div>

---

## ✨ Fitur

| | Modul | Keterangan |
|:-:|---|---|
| 🔐 | **Login** | Masuk sebagai admin, dengan validasi tiap kolom dan tombol tampilkan password. |
| 📊 | **Dashboard** | Kartu statistik (total anggota, membership aktif, booking hari ini, pendapatan lunas) dan menu akses cepat. |
| 👥 | **Data Anggota** | Tambah, ubah, cari, dan nonaktifkan anggota tipe **REGULAR** atau **VIP**. |
| 🏃 | **Booking Trainer** | Jadwalkan sesi personal trainer dan pantau statusnya. |
| 💳 | **Pembayaran** | Catat pembayaran membership atau trainer, tunai maupun transfer. |
| ✅ | **Presensi** | Check-in dan check-out anggota setiap hari. |
| ⏰ | **Auto-Expired** | Saat aplikasi dibuka, membership yang sudah lewat masa berlakunya otomatis menjadi `EXPIRED`. |

<details>
<summary><b>📦 Lihat daftar paket membership</b></summary>

<br>

| Paket | Durasi | Harga REGULAR | Harga VIP |
|---|:-:|--:|--:|
| Harian | 1 hari | Rp30.000 | Rp40.000 |
| Mingguan | 7 hari | Rp100.000 | Rp130.000 |
| Bulanan | 30 hari | Rp250.000 | Rp350.000 |
| Tiga Bulan | 90 hari | Rp650.000 | Rp900.000 |
| Tahunan | 365 hari | Rp2.200.000 | Rp3.000.000 |

> Harga tersimpan di tabel `membership_package_prices` dan dapat diubah sesuai kebijakan gym.

</details>

<details>
<summary><b>🔄 Lihat alur status (membership, booking, pembayaran)</b></summary>

<br>

**Status Membership**
```mermaid
stateDiagram-v2
    [*] --> AKTIF : Daftar
    AKTIF --> EXPIRED : Masa berlaku habis (otomatis)
    AKTIF --> NONAKTIF : Dinonaktifkan admin
```

**Status Booking Trainer**
```mermaid
stateDiagram-v2
    [*] --> PENDING : Booking dibuat
    PENDING --> DIKONFIRMASI
    PENDING --> DIBATALKAN
    DIKONFIRMASI --> SELESAI
    DIKONFIRMASI --> DIBATALKAN
```

**Status Pembayaran:** `BELUM_LUNAS` ➜ `LUNAS`

</details>

---

## 🖼️ Tampilan Aplikasi

<table>
  <tr>
    <td align="center"><b>🔐 Halaman Login</b></td>
    <td align="center"><b>📊 Dashboard</b></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/login.png" alt="Halaman Login"></td>
    <td><img src="docs/screenshots/dashboard.png" alt="Dashboard"></td>
  </tr>
</table>

<details>
<summary><b>🔍 Klik untuk melihat screenshot ukuran penuh</b></summary>

<br>

**Halaman Login**

![Halaman Login](docs/screenshots/login.png)

**Dashboard**

![Dashboard](docs/screenshots/dashboard.png)

</details>

---

## 🏗️ Arsitektur

Aplikasi memakai pola berlapis **Model – DAO – View – Controller**.

```mermaid
flowchart LR
    U([👤 Admin]) --> V
    subgraph APP [Aplikasi Java Swing]
        V[🖥️ View<br/>LoginFrame, Dashboard,<br/>Form*] --> C[🎮 Controller<br/>MemberController]
        C --> D[🗄️ DAO<br/>MemberDAO, BookingDAO,<br/>PembayaranDAO, ...]
        V --> D
        D --> M[📦 Model<br/>Member, Booking,<br/>Pembayaran, ...]
        D --> K[🔌 Koneksi<br/>JDBC]
    end
    K --> DB[(🐬 MySQL<br/>db_fitzone)]
```

<details>
<summary><b>📁 Lihat struktur folder</b></summary>

<br>

```
FITZONE_GYM/
├── database/
│   ├── db_fitzone.sql                 # Struktur tabel + data dummy (import ini saja)
│   ├── FIX_PEMBAYARAN_MIGRATION.sql   # Riwayat: tabel harga paket REGULAR/VIP
│   └── MIGRASI_NONAKTIF_ANGGOTA.sql   # Riwayat: menambah status NONAKTIF
├── docs/
│   ├── Laporan_UAS_PBO_FITZONE_GYM_Kelas3B.pdf   # Laporan akhir
│   ├── Laporan_UAS_PBO_FITZONE_GYM_Kelas3B.docx  # Versi Word (bisa diedit)
│   ├── class-diagram.jpg              # Class diagram
│   ├── images/                        # Gambar kode, GUI, dan bukti pengujian
│   └── screenshots/                   # Screenshot untuk README
├── release/FitzoneGym.jar             # Aplikasi siap jalan
├── lib/
│   └── mysql-connector-j-26.10.0.jar  # Driver JDBC MySQL
└── src/
    ├── Main.java                      # Titik masuk aplikasi
    ├── TestKoneksi.java               # Uji koneksi ke database
    ├── assets/                        # Gambar latar dan banner
    ├── controller/                    # MemberController
    ├── dao/                           # Akses data (Member, Paket, Booking, Pembayaran, Presensi)
    ├── database/Koneksi.java          # Konfigurasi koneksi JDBC
    ├── model/                         # Kelas entitas
    ├── util/                          # Tema UI, pemuat gambar, validasi
    └── view/                          # Login, Dashboard, dan form-form
```

</details>

---

## 🧩 Penerapan Konsep OOP

```mermaid
classDiagram
    class Member {
        <<abstract>>
        -int memberId
        -String kodeMember
        -String namaMember
        -String tipeMember
        +getFasilitasMembership()* String
    }
    class MemberRegular {
        +getFasilitasMembership() String
    }
    class MemberVIP {
        +getFasilitasMembership() String
    }
    Member <|-- MemberRegular
    Member <|-- MemberVIP
```

<details>
<summary><b>🔒 Encapsulation (Enkapsulasi)</b></summary>

<br>

Atribut kelas model dibuat `private` dan hanya bisa diakses lewat getter/setter.
Lihat `model/Member.java`, `Booking.java`, `Pembayaran.java`, `Presensi.java`, `PaketMembership.java`, dan `PersonalTrainer.java`.

</details>

<details>
<summary><b>🧬 Inheritance (Pewarisan)</b></summary>

<br>

- `MemberRegular` dan `MemberVIP` mewarisi `Member`.
- `LoginFrame` dan `Dashboard` mewarisi `JFrame`.
- `FormMember`, `FormBooking`, `FormPembayaran`, `FormPresensi`, dan `ImageBanner` mewarisi `JPanel`.

</details>

<details>
<summary><b>🎭 Polymorphism (Polimorfisme)</b></summary>

<br>

Method `getFasilitasMembership()` di-override dengan isi berbeda di `MemberRegular` dan `MemberVIP`.
`MemberDAO` menyimpan keduanya dalam referensi bertipe `Member`, lalu method yang sesuai terpanggil sendiri.

</details>

<details>
<summary><b>🧱 Abstraction (Abstraksi)</b></summary>

<br>

`Member` adalah kelas `abstract` yang menjadi cetak biru semua jenis anggota.
Method abstrak `getFasilitasMembership()` wajib diimplementasikan setiap kelas turunannya.

</details>

---

## 🗄️ Database

Database **`db_fitzone`** terdiri dari 7 tabel:

```mermaid
erDiagram
    membership_packages ||--o{ members : "dipilih"
    membership_packages ||--|| membership_package_prices : "punya harga"
    members ||--o{ bookings : "membuat"
    trainers ||--o{ bookings : "melayani"
    members ||--o{ payments : "membayar"
    bookings |o--o{ payments : "dibayar"
    members ||--o{ attendance : "hadir"

    membership_packages {
        int package_id PK
        varchar nama_paket
        int durasi_hari
        decimal harga
    }
    membership_package_prices {
        int package_id PK,FK
        decimal harga_regular
        decimal harga_vip
    }
    members {
        int member_id PK
        varchar kode_member UK
        varchar nama_member
        enum tipe_member
        int package_id FK
        date tanggal_berakhir
        enum status_membership
    }
    trainers {
        int trainer_id PK
        varchar nama_trainer
        varchar spesialisasi
        decimal tarif_sesi
    }
    bookings {
        int booking_id PK
        int member_id FK
        int trainer_id FK
        date tanggal_booking
        time jam_mulai
        enum status_booking
    }
    payments {
        int payment_id PK
        varchar kode_transaksi UK
        int member_id FK
        int booking_id FK
        enum jenis_pembayaran
        decimal jumlah_bayar
        enum status_pembayaran
    }
    attendance {
        int attendance_id PK
        int member_id FK
        date tanggal
        time jam_checkin
        time jam_checkout
    }
```

---

## 🚀 Cara Menjalankan

### Prasyarat
- [x] JDK 17 atau lebih baru
- [x] XAMPP (MySQL/MariaDB)
- [x] Visual Studio Code dan Extension Pack for Java

<details open>
<summary><b>1️⃣ Siapkan database</b></summary>

<br>

1. Jalankan **Apache** dan **MySQL** di XAMPP.
2. Buka **phpMyAdmin** di `http://localhost/phpmyadmin`.
3. Klik tab **Import**, pilih file **`database/db_fitzone.sql`**, lalu klik **Go**.

File ini otomatis membuat database `db_fitzone` lengkap dengan seluruh tabel **dan data dummy** untuk pengujian:

| Tabel | Jumlah data |
|---|:-:|
| `membership_packages` | 5 |
| `membership_package_prices` | 5 |
| `trainers` | 4 |
| `members` | 20 |
| `bookings` | 14 |
| `payments` | 24 |
| `attendance` | 28 |

> [!NOTE]
> `MIGRASI_NONAKTIF_ANGGOTA.sql` dan `FIX_PEMBAYARAN_MIGRATION.sql` adalah riwayat perubahan skema. Isinya sudah termasuk di `db_fitzone.sql`, jadi **tidak perlu dijalankan lagi**.

</details>

<details>
<summary><b>2️⃣ Atur koneksi database (opsional)</b></summary>

<br>

Konfigurasi default di `src/database/Koneksi.java`:

```java
URL      = "jdbc:mysql://localhost:3306/db_fitzone?useSSL=false&serverTimezone=Asia/Jakarta"
USER     = "root"
PASSWORD = ""
```

Ubah nilainya jika user atau password MySQL Anda berbeda.

</details>

<details>
<summary><b>3️⃣ Jalankan aplikasi</b></summary>

<br>

**Lewat VS Code**
1. Buka folder `FITZONE_GYM` di VS Code. Library di `lib/` otomatis terbaca melalui `.vscode/settings.json`.
2. (Opsional) Jalankan `src/TestKoneksi.java` untuk mengecek koneksi.
3. Jalankan `src/Main.java` dengan tombol **▶ Run**.

**Lewat terminal (PowerShell)**
```powershell
javac -d bin -cp "lib/*" -sourcepath src src/Main.java
Copy-Item -Recurse -Force src/assets bin/
java -cp "bin;lib/*" Main
```

</details>

<details>
<summary><b>🛠️ Troubleshooting</b></summary>

<br>

| Masalah | Solusi |
|---|---|
| `MySQL Connector/J belum terbaca` | Pastikan file `.jar` ada di folder `lib/`, lalu reload VS Code. |
| `Communications link failure` | MySQL di XAMPP belum berjalan. Klik **Start** pada MySQL. |
| `Unknown database 'db_fitzone'` | Import `database/db_fitzone.sql` terlebih dahulu. |
| Pilihan paket kosong | Import ulang `database/db_fitzone.sql`. |
| Gambar tidak muncul | Pastikan folder `assets` ikut tersalin ke `bin/`. |

</details>

---

## 📄 Laporan & Pengujian

- 📘 **Laporan akhir:** [docs/Laporan_UAS_PBO_FITZONE_GYM_Kelas3B.pdf](docs/Laporan_UAS_PBO_FITZONE_GYM_Kelas3B.pdf)
- 🧭 **Class diagram:** [docs/class-diagram.jpg](docs/class-diagram.jpg)
- ✅ **Black-Box Testing:** 21 skenario CRUD (Login, Anggota, Booking, Pembayaran, Presensi). **21/21 berhasil.** Bukti screenshot ada di `docs/images/testing/`.

---

## 🔑 Akun Login

| Username | Password |
|:-:|:-:|
| `admin` | `fitzone123` |

---

## 👥 Identitas Kelompok

| No | Nama | NIM |
|:-:|---|:-:|
| 1 | Bunga Aulia Raya | 2510631250017 |
| 2 | Reyhan Sulaiman | 2510631250044 |
| 3 | Khalid Abdulmalik | 2510631250065 |

| | |
|---|---|
| **Kelas** | 3B |
| **Kelompok** | 09 |
| **Tema** | Sistem Keanggotaan & Booking Gym / Fitness Center |
| **Mata Kuliah** | Pemrograman Berorientasi Objek (SYS61516) |
| **Program Studi** | S1 Sistem Informasi |
| **Dosen Pengampu** | Taufik Ridwan, M.T. |

<div align="center">

<br>

**FITZONE GYM** — *Keep Moving. Keep Improving.* 💪

</div>
