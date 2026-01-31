package com.example.remedialucp2.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remedialucp2.R
import com.example.remedialucp2.room.Kategori
import com.example.remedialucp2.view.route.DestinasiEntry
import com.example.remedialucp2.viewmodel.EntryJudulBukuViewModel
import com.example.remedialucp2.viewmodel.provider.PenyediaViewModel

@Composable
fun HalamanEntry(
    onBack: () -> Unit,
    viewModel: EntryJudulBukuViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    var isbn by remember { mutableStateOf("") }
    var judul by remember { mutableStateOf("") }
    var tahun by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        OutlinedTextField(isbn, { isbn = it }, label = { Text("ISBN") })
        OutlinedTextField(judul, { judul = it }, label = { Text("Judul Buku") })
        OutlinedTextField(tahun, { tahun = it }, label = { Text("Tahun Terbit") })

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            val sukses = viewModel.simpanJudulBuku(
                isbn, judul, tahun.toIntOrNull() ?: 0, null
            )
            if (sukses) onBack()
        }) {
            Text("Simpan")
        }
    }
}