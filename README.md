# 🏝️ Wisata Indonesia App

Aplikasi Android sederhana yang menampilkan daftar tempat wisata Indonesia yang indah dan memukau. Dibuat sebagai submission akhir kelas **Belajar Membuat Aplikasi Android untuk Pemula** di Dicoding.

---

## 📱 Screenshot

| Halaman Utama | Halaman Detail | Halaman About |
|---|---|---|
| List 10 tempat wisata | Detail lengkap wisata | Profil developer |

---

## ✨ Fitur Aplikasi

- **Halaman Utama** — Menampilkan 10 tempat wisata Indonesia dalam format list menggunakan RecyclerView dan CardView
- **Halaman Detail** — Menampilkan informasi lengkap tempat wisata beserta gambar, lokasi, dan deskripsi panjang
- **Halaman About** — Menampilkan profil developer lengkap dengan foto, kontak, keahlian, pendidikan, dan pengalaman kerja
- **Fitur Share** — Membagikan informasi wisata ke aplikasi lain
- **Bottom Navigation** — Navigasi mudah antara halaman Wisata dan Tentang Saya
- **ScrollView** — Konten tetap dapat dilihat saat rotasi layar

---

## 🗺️ Daftar Tempat Wisata

1. 🛕 Candi Borobudur — Magelang, Jawa Tengah
2. 🐠 Raja Ampat — Papua Barat Daya
3. 🌊 Tanah Lot — Tabanan, Bali
4. 🦎 Pulau Komodo — Nusa Tenggara Timur
5. 🏔️ Danau Toba — Sumatera Utara
6. 🔥 Kawah Ijen — Banyuwangi, Jawa Timur
7. 🏖️ Pantai Pink — Lombok, NTB
8. 🛕 Candi Prambanan — Sleman, Yogyakarta
9. 🌋 Gunung Bromo — Probolinggo, Jawa Timur
10. 🌈 Danau Kelimutu — Ende, NTT

---

## 🏗️ Struktur Project
```
WisataIndonesia/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/wisataindonesia/
│   │       │   ├── AboutActivity.kt        # Activity halaman about (legacy)
│   │       │   ├── AboutFragment.kt        # Fragment halaman about
│   │       │   ├── DataWisata.kt           # Data statis 10 tempat wisata
│   │       │   ├── DetailActivity.kt       # Activity halaman detail
│   │       │   ├── HomeFragment.kt         # Fragment halaman utama
│   │       │   ├── MainActivity.kt         # Activity utama + Bottom Navigation
│   │       │   ├── Wisata.kt               # Data class model wisata
│   │       │   └── WisataAdapter.kt        # Adapter RecyclerView
│   │       ├── res/
│   │       │   ├── drawable/
│   │       │   │   ├── borobudur.jpg
│   │       │   │   ├── bromo.jpg
│   │       │   │   ├── danau_toba.jpg
│   │       │   │   ├── kawah_ijen.jpg
│   │       │   │   ├── kelimutu.jpg
│   │       │   │   ├── komodo.jpg
│   │       │   │   ├── pantai_pink.jpg
│   │       │   │   ├── prambanan.jpg
│   │       │   │   ├── raja_ampat.jpg
│   │       │   │   ├── tanah_lot.jpg
│   │       │   │   ├── foto_profil.jpg
│   │       │   │   ├── circle_white.xml
│   │       │   │   ├── circle_photo.xml
│   │       │   │   └── gradient_overlay.xml
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml       # Layout halaman utama
│   │       │   │   ├── activity_detail.xml     # Layout halaman detail
│   │       │   │   ├── activity_about.xml      # Layout about (legacy)
│   │       │   │   ├── fragment_home.xml       # Layout fragment home
│   │       │   │   ├── fragment_about.xml      # Layout fragment about
│   │       │   │   └── item_wisata.xml         # Layout item card wisata
│   │       │   ├── menu/
│   │       │   │   ├── menu_main.xml           # Menu toolbar utama
│   │       │   │   ├── menu_detail.xml         # Menu toolbar detail (Share)
│   │       │   │   └── menu_bottom_nav.xml     # Menu bottom navigation
│   │       │   └── values/
│   │       │       ├── strings.xml
│   │       │       └── themes.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

---

## 🛠️ Teknologi yang Digunakan

| Teknologi | Keterangan |
|---|---|
| **Kotlin** | Bahasa pemrograman utama |
| **RecyclerView** | Menampilkan list tempat wisata |
| **CardView** | Tampilan card untuk setiap item |
| **Material Design** | Komponen UI modern |
| **Bottom Navigation** | Navigasi antar halaman |
| **CircleImageView** | Foto profil berbentuk bulat |
| **Fragment** | Manajemen halaman dalam satu Activity |
| **Intent** | Perpindahan antar halaman |

---

## 📋 Persyaratan Submission

- ✅ Menampilkan minimal 10 item berbeda dengan RecyclerView
- ✅ Setiap item memiliki gambar, judul, dan deskripsi singkat
- ✅ Halaman detail muncul saat item ditekan
- ✅ Halaman detail memiliki ScrollView
- ✅ Halaman detail memiliki informasi lebih lengkap
- ✅ Halaman About dengan foto, nama, dan email
- ✅ Tombol About menggunakan ID `about_page`
- ✅ Fitur Share dengan ID `action_share`
- ✅ Menggunakan CardView untuk tampilan list

---

## 👨‍💻 Developer

**Ardian Wahyu Saputra**

- 📧 Email: ardian.wahyusaputra17@gmail.com
- 🌐 Website: [ardian-wahyu-saputra.vercel.app](https://ardian-wahyu-saputra.vercel.app)
- 💼 LinkedIn: [linkedin.com/in/ardianwahyu-saputra-04ab2b222](https://www.linkedin.com/in/ardianwahyu-saputra-04ab2b222/)
- 📍 Lokasi: Pekanbaru, Riau

---

## 📄 Lisensi

Project ini dibuat untuk keperluan submission Dicoding.
© 2026 Ardian Wahyu Saputra
