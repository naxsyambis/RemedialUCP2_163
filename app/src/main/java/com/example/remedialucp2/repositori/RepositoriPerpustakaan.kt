package com.example.perpustakaan.repositori

import androidx.room.Transaction
import com.example.perpustakaan.room.BukuDao
import com.example.perpustakaan.room.KategoriDao
import com.example.remedialucp2.room.BukuFisik
import com.example.remedialucp2.room.JudulBuku
import com.example.remedialucp2.room.JudulBukuDao
import com.example.remedialucp2.room.JudulBukuDenganPengarang
import com.example.remedialucp2.room.Kategori
import com.example.remedialucp2.room.Pengarang
import com.example.remedialucp2.room.PengarangDao
import kotlinx.coroutines.flow.Flow



interface RepositoriPerpustakaan {

    fun getAllJudulBuku(): Flow<List<JudulBuku>>
    fun getJudulBuku(id: Int): Flow<JudulBuku?>
    suspend fun insertJudulBuku(judul: JudulBuku)
    suspend fun updateJudulBuku(judul: JudulBuku)
    suspend fun softDeleteJudulBuku(judul: JudulBuku)

    fun getAllBukuFisik(): Flow<List<BukuFisik>>
    suspend fun insertBukuFisik(buku: BukuFisik)
    suspend fun updateBukuFisik(buku: BukuFisik)

    fun getAllPengarang(): Flow<List<Pengarang>>
    suspend fun insertPengarang(pengarang: Pengarang)

    fun getJudulBukuDenganPengarang():
            Flow<List<JudulBukuDenganPengarang>>

    fun getAllKategori(): Flow<List<Kategori>>
    suspend fun insertKategori(kategori: Kategori)
    suspend fun updateKategori(kategori: Kategori)

    suspend fun deleteKategoriWithRule(
        kategoriId: Int,
        deleteMode: DeleteMode
    )
}

enum class DeleteMode {
    SOFT_DELETE,
    MOVE_TO_UNCATEGORIZED
}


class OfflineRepositoriPerpustakaan(
    private val bukuDao: BukuDao,
    private val judulDao: JudulBukuDao,
    private val pengarangDao: PengarangDao,
    private val kategoriDao: KategoriDao
) : RepositoriPerpustakaan {

    override fun getAllJudulBuku(): Flow<List<JudulBuku>> =
        judulDao.getAll()

    override fun getJudulBuku(id: Int): Flow<JudulBuku?> =
        judulDao.getById(id)

    override suspend fun insertJudulBuku(judul: JudulBuku) =
        judulDao.insert(judul)

    override suspend fun updateJudulBuku(judul: JudulBuku) =
        judulDao.update(judul)

    override suspend fun softDeleteJudulBuku(judul: JudulBuku) =
        judulDao.softDelete(judul.idJudul)

    override fun getAllBukuFisik(): Flow<List<BukuFisik>> =
        bukuDao.getAll()

    override suspend fun insertBukuFisik(buku: BukuFisik) =
        bukuDao.insert(buku)

    override suspend fun updateBukuFisik(buku: BukuFisik) =
        bukuDao.update(buku)

    override fun getAllPengarang(): Flow<List<Pengarang>> =
        pengarangDao.getAll()

    override suspend fun insertPengarang(pengarang: Pengarang) =
        pengarangDao.insert(pengarang)

    override fun getJudulBukuDenganPengarang():
            Flow<List<JudulBukuDenganPengarang>> =
        judulDao.getJudulBukuDenganPengarang()

    override fun getAllKategori(): Flow<List<Kategori>> =
        kategoriDao.getAll()

    override suspend fun insertKategori(kategori: Kategori) =
        kategoriDao.insert(kategori)

    override suspend fun updateKategori(kategori: Kategori) =
        kategoriDao.update(kategori)

    @Transaction
    override suspend fun deleteKategoriWithRule(
        kategoriId: Int,
        deleteMode: DeleteMode
    ) {
        val masihDipinjam =
            bukuDao.countDipinjamByKategori(kategoriId)

        if (masihDipinjam > 0) {
            throw IllegalStateException(
                "Rollback: masih ada buku dipinjam"
            )
        }

        val semuaKategori =
            kategoriDao.getAllChildKategori(kategoriId)

        when (deleteMode) {
            DeleteMode.SOFT_DELETE ->
                bukuDao.softDeleteByKategori(semuaKategori)

            DeleteMode.MOVE_TO_UNCATEGORIZED ->
                bukuDao.moveToUncategorized(semuaKategori)
        }

        kategoriDao.softDelete(kategoriId)
    }
}
