package com.example.remedialucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpustakaan.repositori.DeleteMode
import com.example.perpustakaan.repositori.RepositoriPerpustakaan
import com.example.remedialucp2.room.Kategori
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class KategoriViewModel(
    private val repo: RepositoriPerpustakaan
) : ViewModel() {

    val listKategori: StateFlow<List<Kategori>> =
        repo.getAllKategori()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )


    fun insertKategori(
        nama: String,
        parentId: Int?
    ): Boolean {
        if (nama.isBlank()) return false

        viewModelScope.launch {
            repo.insertKategori(
                Kategori(
                    nama = nama,
                    parentId = parentId,
                    isDeleted = false
                )
            )
        }
        return true
    }


    fun updateKategori(
        kategori: Kategori,
        namaBaru: String,
        parentIdBaru: Int?
    ): Boolean {
        if (namaBaru.isBlank()) return false

        viewModelScope.launch {
            repo.updateKategori(
                kategori.copy(
                    nama = namaBaru,
                    parentId = parentIdBaru
                )
            )
        }
        return true
    }

    fun deleteKategori(
        kategoriId: Int,
        deleteMode: DeleteMode,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                repo.deleteKategoriWithRule(
                    kategoriId = kategoriId,
                    deleteMode = deleteMode
                )
            } catch (e: IllegalStateException) {
                // rollback terjadi otomatis oleh Room
                onError(e.message ?: "Gagal menghapus kategori")
            }
        }
    }
}