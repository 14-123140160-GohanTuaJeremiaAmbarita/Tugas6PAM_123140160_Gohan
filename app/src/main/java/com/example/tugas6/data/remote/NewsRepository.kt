package com.example.tugas6.data.remote

import com.example.tugas6.domain.model.Post
import com.example.tugas6.domain.model.User

interface NewsRepository {
    suspend fun getPosts(): Result<List<Post>>
    suspend fun getUser(userId: Int): Result<User>
    suspend fun addPost(post: Post): Result<Post>
}

class NewsRepositoryImpl : NewsRepository {

    // Daftar berita hardcoded dalam Bahasa Indonesia
    private val hardcodedPosts = mutableListOf(
        Post(
            userId = 1,
            id = 1,
            title = "Pemerintah Fokus Kembangkan Ekonomi Digital di Indonesia",
            body = "Jakarta - Pemerintah terus mendorong percepatan transformasi ekonomi digital untuk memperkuat daya saing bangsa di kancah internasional. Berbagai inisiatif seperti pembangunan infrastruktur internet di daerah pelosok menjadi prioritas utama."
        ),
        Post(
            userId = 1,
            id = 2,
            title = "Pesta Olahraga Nasional Segera Digelar, Atlet Bersiap",
            body = "Persiapan untuk ajang olahraga terbesar di tanah air sudah mencapai 90 persen. Ribuan atlet dari berbagai provinsi mulai berdatangan ke lokasi pertandingan untuk melakukan adaptasi lapangan dan latihan intensif."
        ),
        Post(
            userId = 1,
            id = 3,
            title = "Teknologi AI Mulai Diadopsi Luas di Sektor Pendidikan",
            body = "Banyak sekolah dan universitas di Indonesia kini mulai memanfaatkan kecerdasan buatan (AI) untuk membantu proses belajar mengajar yang lebih personal dan efisien bagi para siswa."
        ),
        Post(
            userId = 1,
            id = 4,
            title = "Wisata Alam Indonesia Jadi Incaran Turis Mancanegara",
            body = "Keindahan alam seperti Labuan Bajo, Raja Ampat, dan Danau Toba kembali menjadi primadona bagi wisatawan asing setelah pembukaan akses perjalanan internasional yang lebih luas."
        )
    )

    override suspend fun getPosts(): Result<List<Post>> {
        // Mengembalikan data lokal, bukan dari API luar
        return Result.success(hardcodedPosts.toList())
    }

    override suspend fun addPost(post: Post): Result<Post> {
        // Menambahkan berita baru ke daftar lokal
        hardcodedPosts.add(0, post)
        return Result.success(post)
    }

    override suspend fun getUser(userId: Int): Result<User> {
        return Result.success(
            User(
                id = userId,
                name = "Redaksi Berita Indo",
                email = "redaksi@beritaindo.id"
            )
        )
    }
}
