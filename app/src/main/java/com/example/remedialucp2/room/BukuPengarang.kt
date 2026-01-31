package com.example.remedialucp2.room

import androidx.room.Entity

@Entity(
    tableName = "buku_pengarang",
    primaryKeys = ["idJudul", "idPengarang"]
)
data class BukuPengarang(
    val idJudul: Int,
    val idPengarang: Int
)
