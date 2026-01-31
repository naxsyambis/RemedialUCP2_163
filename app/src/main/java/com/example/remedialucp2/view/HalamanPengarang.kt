package com.example.remedialucp2.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remedialucp2.viewmodel.PengarangViewModel
import com.example.remedialucp2.viewmodel.provider.PenyediaViewModel

@Composable
fun HalamanPengarang(
    onBack: () -> Unit,
    viewModel: PengarangViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val list by viewModel.listPengarang.collectAsState()
    var nama by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        OutlinedTextField(nama, { nama = it }, label = { Text("Nama Pengarang") })
        Button(onClick = {
            viewModel.insertPengarang(nama)
            nama = ""
        }) {
            Text("Tambah")
        }

        Spacer(Modifier.height(16.dp))

        list.forEach {
            Text("- ${it.nama}")
        }
    }
}