package com.example.remedialucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpustakaan.repositori.RepositoriPerpustakaan
import com.example.remedialucp2.room.JudulBuku

import kotlinx.coroutines.launch

class EntryJudulBukuViewModel(
    private val repo: RepositoriPerpustakaan
) : ViewModel() {


    fun simpanJudulBuku(
        isbn: String,
        judul: String,
        tahunTerbit: Int,
        idKategori: Int?
    ): Boolean {


        if (isbn.isBlank()) return false
        if (judul.isBlank()) return false
        if (tahunTerbit < 1500) return false


        viewModelScope.launch {
            repo.insertJudulBuku(
                JudulBuku(
                    isbn = isbn,
                    judul = judul,
                    tahunTerbit = tahunTerbit,
                    idKategori = idKategori,
                    isDeleted = false
                )
            )
        }

        return true
    }
}
