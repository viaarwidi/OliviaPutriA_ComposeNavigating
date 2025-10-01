package com.example.composenavigate

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(nim: String, nama: String, email: String, alamat: String, onDaftar: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Detail Mahasiswa", style = MaterialTheme.typography.headlineSmall)
            Text("NIM    : $nim")
            Text("Nama   : $nama")
            Text("Email  : $email")
            Text("Alamat : $alamat")

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onDaftar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("DAFTAR")
            }
        }
    }
}
