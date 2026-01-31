package com.example.perpustakaan.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.remedialucp2.room.BukuFisik
import kotlinx.coroutines.flow.Flow

@Dao
interface BukuDao {


    @Query("SELECT * FROM `buku-fisik` WHERE isDeleted = 0")
    fun getAll(): Flow<List<BukuFisik>>

    @Insert
    suspend fun insert(buku: BukuFisik)

    @Update
    suspend fun update(buku: BukuFisik)


    @Query("""
        SELECT COUNT(*) FROM `buku-fisik` bf
        JOIN judul_buku jb ON bf.idJudul = jb.idJudul
        WHERE jb.idKategori = :kategoriId
        AND bf.status = 'DIPINJAM'
        AND bf.isDeleted = 0
    """)
    suspend fun countDipinjamByKategori(kategoriId: Int): Int


    @Query("""
        UPDATE `buku-fisik`
        SET isDeleted = 1
        WHERE idJudul IN (
            SELECT idJudul FROM judul_buku
            WHERE idKategori IN (:kategoriIds)
        )
    """)
    suspend fun softDeleteByKategori(kategoriIds: List<Int>)


    @Query("""
        UPDATE judul_buku
        SET idKategori = NULL
        WHERE idKategori IN (:kategoriIds)
    """)
    suspend fun moveToUncategorized(kategoriIds: List<Int>)
}
