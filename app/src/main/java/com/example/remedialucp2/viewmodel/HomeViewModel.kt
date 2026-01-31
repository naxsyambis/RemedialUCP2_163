package com.example.remedialucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpustakaan.repositori.RepositoriPerpustakaan
import com.example.remedialucp2.room.JudulBukuDenganPengarang
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
    private val repo: RepositoriPerpustakaan
) : ViewModel() {

    private val query = MutableStateFlow("")


    val listJudulBuku: StateFlow<List<JudulBukuDenganPengarang>> =
        combine(
            repo.getJudulBukuDenganPengarang(),
            query
        ) { list, q ->
            if (q.isBlank()) {
                list
            } else {
                list.filter {
                    it.judul.judul.contains(q, ignoreCase = true) ||
                            it.judul.isbn.contains(q, ignoreCase = true)
                }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )


    fun updateQuery(newQuery: String) {
        query.value = newQuery
    }
}