package com.example.remedialucp2.repositori

import android.app.Application
import android.content.Context
import com.example.perpustakaan.repositori.OfflineRepositoriPerpustakaan
import com.example.perpustakaan.repositori.RepositoriPerpustakaan

interface ContainerApp {
    val repositoriPerpustakaan: RepositoriPerpustakaan
}

class ContainerDataApp(
    private val context: Context
) : ContainerApp {

    override val repositoriPerpustakaan: RepositoriPerpustakaan by lazy {
        val db = DatabasePerpustakaan.getDatabase(context)
        OfflineRepositoriPerpustakaan(
            bukuDao = db.bukuDao(),
            judulDao = db.judulBukuDao(),
            pengarangDao = db.pengarangDao(),
            kategoriDao = db.kategoriDao()
        )
    }
}
