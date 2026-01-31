package com.example.remedialucp2.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface JudulBukuDao {

    @Query("SELECT * FROM judul_buku WHERE isDeleted = 0")
    fun getAll(): Flow<List<JudulBuku>>

    @Query("SELECT * FROM judul_buku WHERE idJudul = :id AND isDeleted = 0")
    fun getById(id: Int): Flow<JudulBuku?>

    @Insert
    suspend fun insert(judul: JudulBuku)

    @Update
    suspend fun update(judul: JudulBuku)

    @Query("UPDATE judul_buku SET isDeleted = 1 WHERE idJudul = :id")
    suspend fun softDelete(id: Int)

    // READ MODEL (JOIN)
    @Query("""
        SELECT * FROM judul_buku
        WHERE isDeleted = 0
    """)
    fun getJudulBukuDenganPengarang():
            Flow<List<JudulBukuDenganPengarang>>
}
