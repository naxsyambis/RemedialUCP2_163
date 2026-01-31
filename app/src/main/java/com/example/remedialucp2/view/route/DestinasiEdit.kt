package com.example.remedialucp2.view.route

import com.example.remedialucp2.R

object DestinasiEdit : DestinasiNavigasi {

    override val route = "edit/{idJudul}"
    override val title = "Edit Judul Buku"

    const val ID_JUDUL = "idJudul"

    fun createRoute(idJudul: Int): String {
        return "edit/$idJudul"
    }
}
