# Profilify - Android Profile Application

**Profilify** adalah aplikasi Android sederhana yang dirancang untuk manajemen profil pengguna. Aplikasi ini dibangun menggunakan bahasa pemrograman **Java** dan basis data lokal **SQLite**. 

Proyek ini dibuat untuk memenuhi tugas **Asesmen Sumatif Akhir Semester (ASAS) Ganjil** mata pelajaran Pemrograman Perangkat Bergerak (Fase F Lanjutan RPL) di SMKN 21 Jakarta.

## 🚀 Fitur Utama
Aplikasi ini memiliki fitur *CRUD* (Create, Read, Update, Delete) dasar untuk data pengguna:
- **Registrasi User**: Membuat akun baru dengan mengisi *Username*, *Nama Lengkap*, *Nomor Telepon*, dan *Password*.
- **Login User**: Validasi masuk aplikasi berdasarkan data yang tersimpan di database SQLite.
- **Home / Profile**: Menampilkan informasi profil pengguna yang sedang *login* (Username, Nama, dan Nomor Telepon).
- **Edit Profile**: Memperbarui informasi Nama dan Nomor Telepon pengguna.
- **Logout**: Mengakhiri sesi pengguna dan kembali ke halaman Login (membersihkan *backstack*).

## 🛠️ Teknologi yang Digunakan
- **Android Studio** (Java)
- **SQLite** (Melalui `DatabaseHelper` untuk manajemen *data persistence*)
- **Material Design Components** (TextInputLayout, MaterialButton, CardView untuk UI modern)

## 📸 Screenshots
Berikut adalah tampilan antarmuka dari aplikasi Profilify:

| Login | Register | Home | Edit Profile |
| :---: | :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/keyrasadana/Profilify/main/screenshots/Login.JPEG" /> 
| <img src="https://raw.githubusercontent.com/keyrasadana/Profilify/main/screenshots/Register.JPEG" /> 
| <img src="https://raw.githubusercontent.com/keyrasadana/Profilify/main/screenshots/Home.JPEG" /> 
| <img src="https://raw.githubusercontent.com/USERNAME_GITHUB_LU/Profilify/main/screenshots/Edit Profile.JPEG"/> |

## 📂 Struktur Direktori Utama
- `java/com/example/profilify/` : Berisi *logic* aplikasi (Activities dan DatabaseHelper).
- `res/layout/` : Berisi file XML untuk tampilan antarmuka.
- `res/drawable/` : Berisi aset gambar/logo aplikasi.
- `screenshots/` : Berisi *screenshot* aplikasi untuk dokumentasi.

---
*Dibuat oleh: [Adelia] | Kelas: 12/XII-RPL*
