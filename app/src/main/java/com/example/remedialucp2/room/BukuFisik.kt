package com.example.remedialucp2.room

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "buku-fisik",
    foreignKeys = [
        ForeignKey(
            entity = Kategori::class,
            parentColumns = ["idTipe"],
            childColumns = ["idTipe"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)

data class BukuFisik(
    @PrimaryKey(autoGenerate = true)
    val idBuku: Int = 0,
    val idJudul: Int,
    val status: String,
    val isDeleted: Boolean = false
)
