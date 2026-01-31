package com.example.remedialucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpustakaan.repositori.RepositoriPerpustakaan
import com.example.remedialucp2.room.Pengarang
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class PengarangViewModel(
    private val repo: RepositoriPerpustakaan
) : ViewModel() {

    val listPengarang: StateFlow<List<Pengarang>> =
        repo.getAllPengarang()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun insertPengarang(nama: String): Boolean {
        if (nama.isBlank()) return false

        viewModelScope.launch {
            repo.insertPengarang(
                Pengarang(
                    nama = nama
                )
            )
        }
        return true
    }
}
