package com.example.remedialucp2.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpustakaan.repositori.RepositoriPerpustakaan
import com.example.remedialucp2.room.JudulBuku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EditJudulBukuViewModel(
    savedStateHandle: SavedStateHandle,
    private val repo: RepositoriPerpustakaan
) : ViewModel() {

    private val idJudul: Int =
        checkNotNull(savedStateHandle["idJudul"])


    val judulBuku: StateFlow<JudulBuku?> =
        repo.getJudulBuku(idJudul)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = null
            )

    fun updateJudulBuku(
        isbn: String,
        judul: String,
        tahunTerbit: Int,
        idKategori: Int?
    ): Boolean {

        if (isbn.isBlank()) return false
        if (judul.isBlank()) return false
        if (tahunTerbit < 1500) return false

        viewModelScope.launch {
            judulBuku.value?.let { existing ->
                repo.updateJudulBuku(
                    existing.copy(
                        isbn = isbn,
                        judul = judul,
                        tahunTerbit = tahunTerbit,
                        idKategori = idKategori
                    )
                )
            }
        }
        return true
    }
}