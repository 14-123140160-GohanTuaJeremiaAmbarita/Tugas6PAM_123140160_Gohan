# News Reader - Kotlin Multiplatform (KMP)
**Oleh: Gohan Tua Jeremia Ambarita (NIM: 123140160)**

Proyek ini adalah aplikasi pembaca berita lintas platform (Android & iOS) yang dikembangkan menggunakan **Kotlin Multiplatform** dan **Compose Multiplatform**. Aplikasi ini mengintegrasikan data dari REST API publik dengan standar arsitektur modern untuk memastikan performa yang optimal dan kode yang mudah dipelihara.

## 🚀 Fitur Utama

Aplikasi ini dirancang dengan fokus pada pengalaman pengguna (UX) dan efisiensi pengambilan data:

### 1. Sinkronisasi Data Real-time
*   **List Berita:** Menampilkan daftar artikel terbaru yang diambil dari endpoint `/posts` JSONPlaceholder.
*   **Detail Artikel:** Memberikan tampilan mendalam untuk setiap artikel, mencakup konten lengkap dan integrasi data penulis.
*   **Informasi Penulis:** Secara otomatis melakukan mapping data dari endpoint `/users` untuk menampilkan identitas penulis (Nama & Email) di setiap detail artikel.

### 2. State Management & UX Modern
*   **Reactive UI:** Menggunakan `StateFlow` untuk memastikan UI selalu sinkron dengan data terbaru di background.
*   **Smart Loading:** Implementasi `CircularProgressIndicator` yang halus saat proses pengambilan data berlangsung.
*   **Robust Error Handling:** Jika terjadi kegagalan koneksi atau timeout, aplikasi menampilkan pesan error yang informatif lengkap dengan tombol **"Retry"** untuk memulihkan state tanpa harus restart aplikasi.

### 3. Navigasi Multiplatform
*   Implementasi `Navigation Compose` yang dibagikan (shared) antara Android dan iOS, memungkinkan transisi antar layar yang konsisten dengan dukungan argument passing yang aman.

### 4. Mekanisme Caching (Fitur Bonus)
*   **In-Memory Cache:** Mengurangi penggunaan kuota data dan latensi dengan menyimpan data artikel yang sudah pernah dibuka.
*   **Stale-While-Revalidate:** Aplikasi dapat menampilkan data lama dari cache terlebih dahulu saat jaringan tidak stabil, memberikan pengalaman aplikasi yang terasa instan bagi pengguna.

---

## 🛠️ Stack Teknologi

*   **Core:** Kotlin Multiplatform (KMP)
*   **UI:** Compose Multiplatform (Material 3)
*   **Networking:** Ktor Client (Android Engine & Darwin Engine)
*   **Serialization:** Kotlinx Serialization (JSON Parsing)
*   **Architecture:** MVVM (Model-View-ViewModel) + Repository Pattern
*   **Asynchronous:** Kotlin Coroutines

---

## 🏛️ Arsitektur & Keputusan Teknis

### Repository Pattern dengan Result Wrapper
Kami menggunakan **Repository Pattern** sebagai sumber kebenaran data tunggal (*Single Source of Truth*). Semua pemanggilan API dibungkus dalam objek `Result<T>`. Pendekatan fungsional ini memastikan bahwa *exception* (seperti timeout atau 404) ditangani secara eksplisit dan tidak menyebabkan aplikasi crash.

### Sealed Class UiState
Layar diatur menggunakan **Sealed Class** untuk `UiState`. Ini memaksa UI untuk menangani tiga kondisi mutlak:
1.  **Loading:** Menampilkan indikator progres.
2.  **Success:** Menampilkan data ke komponen LazyColumn.
3.  **Error:** Menampilkan visualisasi kegagalan dan opsi pemulihan.

### HttpClient Factory
`HttpClient` dikonfigurasi menggunakan Factory Pattern dengan plugin `ContentNegotiation` dan `HttpTimeout`. Hal ini krusial untuk mencegah kebocoran memori (*memory leaks*) dan memastikan penggunaan resource yang efisien pada perangkat mobile.

---

## 🛡️ Standar Kualitas Produksi

*   **Thread Safety:** Semua network call dipastikan berjalan di background thread menggunakan engine Ktor yang bersifat non-blocking.
*   **Scalability:** Model data dipisahkan antara `NetworkModel` dan `DomainModel` untuk mempermudah migrasi jika API di masa depan berubah.
*   **Performance:** Menggunakan `LazyColumn` dengan optimasi state untuk memastikan scroll list yang mulus.
*   **Type Safety:** Navigasi menggunakan rute yang terdefinisi dengan parameter bertipe data untuk menghindari kesalahan routing manual.

---
*Proyek ini dikembangkan sebagai bagian dari Tugas Praktikum Mobile App Development Week 6.*
