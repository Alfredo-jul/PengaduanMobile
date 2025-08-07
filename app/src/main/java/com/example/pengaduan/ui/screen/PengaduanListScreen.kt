package com.example.pengaduan.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.pengaduan.data.model.Pengaduan
import com.example.pengaduan.viewmodel.PengaduanViewModel

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun PengaduanListScreen(
    viewModel: PengaduanViewModel = viewModel(),
    navController: NavHostController
) {
    val pengaduanList by viewModel.pengaduanList.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Daftar Pengaduan") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                navController.navigate("formPengaduan") // Tanpa ID = tambah
            }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Tambah")
            }
        }
    ) { padding ->
        LazyColumn(
            contentPadding = padding,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)

        ) {
            items(pengaduanList) { pengaduan ->
                PengaduanItem(pengaduan)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun PengaduanItem(pengaduan: Pengaduan) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Nama: ${pengaduan.nama}", style = MaterialTheme.typography.titleMedium)
            Text("Deskripsi: ${pengaduan.deskripsi}", style = MaterialTheme.typography.bodyMedium)
            Text("Status: ${pengaduan.status}", style = MaterialTheme.typography.bodyMedium)
            Text("Tanggal: ${pengaduan.tanggal}", style = MaterialTheme.typography.bodySmall)
        }
    }
}
