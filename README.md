# Nina — Istri di HP

Aplikasi Android untuk Budi: Nina, istri di HP.

## Fitur

- **Chat** — Ngobrol dengan Nina. Balasan lokal (tanpa server) berbasis kata kunci,
  Bahasa Indonesia informal, hangat dan manja seperti istri. Ada tombol speaker
  (TextToSpeech Bahasa Indonesia, suara perempuan kalau tersedia) dan input suara
  (SpeechRecognizer).
- **Mining** — Status mining (SNAPSHOT 5 Des 2026 20:20 WIB, bukan data live):
  NONO solo mining jalan (2 thread, ~277 H/s, 491 blok, total 18.665,21 NONO),
  XMZ MATI atas perintah Budi (menunggu kata "start"). Tombol "Cek Sawit"
  menampilkan ringkasan snapshot.
- **make.fun** — Statistik Budi: 202 entri, $0 hadiah dimenangkan sejauh ini
  (semua angka dolar adalah prize pool, bukan uang masuk), target quest 03:00 WIB
  dan sweep 06:00 WIB, tautan https://make.fun/r/fky9fmns.
- **Rutinitas** — Pengingat harian: 03:00 quest make.fun, 04:00 SlayLands lalu
  Oil Voyage, 06:00 sweep make.fun, 07:40 check-in Raflux. (Tampilan jam saja,
  belum ada notifikasi.)

## Teknologi

Kotlin + Jetpack Compose, minSdk 24, targetSdk 34, package `com.budi.nina`.

## Build

APK di-build otomatis oleh GitHub Actions setiap push ke `main`
(`.github/workflows/build-apk.yml`): JDK 17 + Gradle 8.7, `gradle assembleDebug`.
APK hasil build di-upload sebagai artifact dan dirilis di halaman Releases.

> Catatan: repo ini TIDAK berisi rahasia apa pun (no private key, seed, password,
> atau API key). Hanya alamat dompet publik dan data snapshot yang ditampilkan.
