package com.example.remedialucp2.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.remedialucp2.viewmodel.HomeViewModel
import com.example.remedialucp2.viewmodel.KategoriViewModel
import com.example.remedialucp2.viewmodel.PengarangViewModel


object PenyediaViewModel {

    val Factory = viewModelFactory {

        // ========================
        // HOME
        // ========================
        initializer {
            val app =
                this[
                    ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
                ] as AplikasiPerpustakaan

            HomeViewModel(
                repo = app.container.repositoriPerpustakaan
            )
        }

        // ========================
        // ENTRY JUDUL BUKU
        // ========================
        initializer {
            val app =
                this[
                    ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
                ] as AplikasiPerpustakaan

            EntryJudulBukuViewModel(
                repo = app.container.repositoriPerpustakaan
            )
        }

        // ========================
        // DETAIL JUDUL BUKU
        // ========================
        initializer {
            val app =
                this[
                    ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
                ] as AplikasiPerpustakaan

            DetailJudulBukuViewModel(
                savedStateHandle = this.createSavedStateHandle(),
                repo = app.container.repositoriPerpustakaan
            )
        }

        // ========================
        // EDIT JUDUL BUKU
        // ========================
        initializer {
            val app =
                this[
                    ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
                ] as AplikasiPerpustakaan

            EditJudulBukuViewModel(
                savedStateHandle = this.createSavedStateHandle(),
                repo = app.container.repositoriPerpustakaan
            )
        }

        // ========================
        // KATEGORI
        // ========================
        initializer {
            val app =
                this[
                    ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
                ] as AplikasiPerpustakaan

            KategoriViewModel(
                repo = app.container.repositoriPerpustakaan
            )
        }

        // ========================
        // PENGARANG
        // ========================
        initializer {
            val app =
                this[
                    ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
                ] as AplikasiPerpustakaan

            PengarangViewModel(
                repo = app.container.repositoriPerpustakaan
            )
        }
    }
}