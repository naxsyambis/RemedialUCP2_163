package com.example.remedialucp2.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.perpustakaan.repositori.DeleteMode
import com.example.remedialucp2.R
import com.example.remedialucp2.room.Kategori
import com.example.remedialucp2.viewmodel.KategoriViewModel
import com.example.remedialucp2.viewmodel.provider.PenyediaViewModel
import com.example.remedialucp2.view.route.DestinasiKategori

@Composable
fun HalamanKategori(
    onBack: () -> Unit,
    viewModel: KategoriViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val list by viewModel.listKategori.collectAsState()
    var nama by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        OutlinedTextField(nama, { nama = it }, label = { Text("Nama Kategori") })
        Button(onClick = {
            viewModel.insertKategori(nama, null)
            nama = ""
        }) {
            Text("Tambah")
        }

        Spacer(Modifier.height(16.dp))

        list.forEach {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(it.nama)
                Button(onClick = {
                    viewModel.deleteKategori(
                        it.idKategori,
                        DeleteMode.SOFT_DELETE
                    ) {}
                }) {
                    Text("Hapus")
                }
            }
        }
    }
}