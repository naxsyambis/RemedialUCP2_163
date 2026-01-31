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
import com.example.remedialucp2.view.route.DestinasiEdit
import com.example.remedialucp2.viewmodel.EditJudulBukuViewModel
import com.example.remedialucp2.viewmodel.provider.PenyediaViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HalamanEdit(
    onBack: () -> Unit,
    viewModel: EditJudulBukuViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val data by viewModel.judulBuku.collectAsState()

    var isbn by remember { mutableStateOf("") }
    var judul by remember { mutableStateOf("") }
    var tahun by remember { mutableStateOf("") }

    LaunchedEffect(data) {
        data?.let {
            isbn = it.isbn
            judul = it.judul
            tahun = it.tahunTerbit.toString()
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(isbn, { isbn = it }, label = { Text("ISBN") })
        OutlinedTextField(judul, { judul = it }, label = { Text("Judul") })
        OutlinedTextField(tahun, { tahun = it }, label = { Text("Tahun") })

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            val sukses = viewModel.updateJudulBuku(
                isbn, judul, tahun.toIntOrNull() ?: 0, null
            )
            if (sukses) onBack()
        }) {
            Text("Update")
        }
    }
}