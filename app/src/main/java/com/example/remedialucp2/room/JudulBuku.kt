package com.example.remedialucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "judul_buku")
data class JudulBuku(
    @PrimaryKey(autoGenerate = true)
    val idJudul: Int = 0,
    val isbn: String,
    val judul: String,
    val tahunTerbit: Int,

    val idKategori: Int?,

    val isDeleted: Boolean = false
)

