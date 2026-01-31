package com.example.remedialucp2.view.route

import com.example.remedialucp2.R

object DestinasiDetail : DestinasiNavigasi {

    override val route = "detail/{idJudul}"
    override val title = "Detail Judul Buku"

    const val ID_JUDUL = "idJudul"

    fun createRoute(idJudul: Int): String {
        return "detail/$idJudul"
    }
}
