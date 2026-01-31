package com.example.remedialucp2.room

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class JudulBukuDenganPengarang(
    @Embedded val judul: JudulBuku,
    @Relation(
        parentColumn = "idJudul",
        entityColumn = "idPengarang",
        associateBy = Junction(BukuPengarang::class)
    )
    val pengarang: List<Pengarang>
)

