package com.example.remedialucp2.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remedialucp2.R
import com.example.remedialucp2.view.route.DestinasiDetail
import com.example.remedialucp2.viewmodel.DetailJudulBukuViewModel
import com.example.remedialucp2.viewmodel.provider.PenyediaViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HalamanDetail(
    onEdit: (Int) -> Unit,
    onBack: () -> Unit,
    viewModel: DetailJudulBukuViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val data by viewModel.judulBuku.collectAsState()

    data?.let {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(it.judul, style = MaterialTheme.typography.headlineSmall)
            Text("ISBN: ${it.isbn}")
            Text("Tahun: ${it.tahunTerbit}")

            Spacer(Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { onEdit(it.idJudul) }) {
                    Text("Edit")
                }
                Button(onClick = {
                    viewModel.hapusJudulBuku(it)
                    onBack()
                }) {
                    Text("Hapus")
                }
            }
        }
    }
}