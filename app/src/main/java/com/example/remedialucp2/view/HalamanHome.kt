package com.example.remedialucp2.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.remedialucp2.viewmodel.HomeViewModel
import com.example.remedialucp2.viewmodel.provider.PenyediaViewModel

@Composable
fun HalamanHome(
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    onKategori: () -> Unit,
    onPengarang: () -> Unit,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val list by viewModel.listJudulBuku.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onTambah) { Text("Tambah Buku") }
            Button(onClick = onKategori) { Text("Kategori") }
            Button(onClick = onPengarang) { Text("Pengarang") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(list) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onDetail(item.judul.idJudul) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(item.judul.judul, style = MaterialTheme.typography.titleMedium)
                        Text("ISBN: ${item.judul.isbn}")
                        Text(
                            "Pengarang: ${
                                item.pengarang.joinToString { it.nama }
                            }"
                        )
                    }
                }
            }
        }
    }
}
