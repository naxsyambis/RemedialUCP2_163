package com.example.perpustakaan.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.remedialucp2.room.Kategori
import kotlinx.coroutines.flow.Flow

@Dao
interface KategoriDao {

    @Query("SELECT * FROM kategori WHERE isDeleted = 0")
    fun getAll(): Flow<List<Kategori>>

    @Insert
    suspend fun insert(kategori: Kategori)

    @Update
    suspend fun update(kategori: Kategori)


    @Query("""
        WITH RECURSIVE kategori_tree AS (
            SELECT idKategori FROM kategori WHERE idKategori = :rootId
            UNION ALL
            SELECT k.idKategori
            FROM kategori k
            JOIN kategori_tree kt ON k.parentId = kt.idKategori
        )
        SELECT idKategori FROM kategori_tree
    """)
    suspend fun getAllChildKategori(rootId: Int): List<Int>


    @Query("""
        UPDATE kategori
        SET isDeleted = 1
        WHERE idKategori = :id
    """)
    suspend fun softDelete(id: Int)
}
