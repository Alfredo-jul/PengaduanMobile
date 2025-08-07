package com.example.pengaduan.ui.screen


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pengaduan.data.model.Pengaduan
import com.example.pengaduan.viewmodel.PengaduanViewModel

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun FormPengaduanScreen(
    navController: NavController,
    viewModel: PengaduanViewModel,
    pengaduanId: Int? = null // null untuk tambah, isi untuk edit
) {
    val isEdit = pengaduanId != null
    var nama by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var tanggal by remember { mutableStateOf("") }

    // Jika edit, isi data awal
    LaunchedEffect(key1 = pengaduanId) {
        if (isEdit) {
            val item = viewModel.pengaduanList.value.find { it.id == pengaduanId }
            item?.let {
                nama = it.nama
                deskripsi = it.deskripsi
                status = it.status
                tanggal = it.tanggal
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEdit) "Edit Pengaduan" else "Tambah Pengaduan") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("Judul") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = deskripsi,
                onValueChange = { deskripsi = it },
                label = { Text("Deskripsi") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = status,
                onValueChange = { status = it },
                label = { Text("Status") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = tanggal,
                onValueChange = { tanggal = it },
                label = { Text("Tanggal") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val newItem = Pengaduan(
                        id = pengaduanId ?: 0,
                        nama = nama,
                        deskripsi = deskripsi,
                        status = status,
                        tanggal = tanggal
                    )

                    if (isEdit) {
                        viewModel.update(newItem)
                    } else {
                        viewModel.insert(newItem)
                    }

                    navController.popBackStack()
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(if (isEdit) "Update" else "Simpan")
            }
        }
    }
}
