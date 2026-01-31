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

class DetailJudulBukuViewModel(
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


    fun hapusJudulBuku(judul: JudulBuku) {
        viewModelScope.launch {
            repo.softDeleteJudulBuku(judul)
        }
    }
}