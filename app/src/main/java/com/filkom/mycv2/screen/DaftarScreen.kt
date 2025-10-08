package com.filkom.mycv2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DaftarScreen(navController: NavController) {
    var nama by remember { mutableStateOf("") }
    var nim by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Halaman Daftar", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama") })
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(value = nim, onValueChange = { nim = it }, label = { Text("NIM") })
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(value = alamat, onValueChange = { alamat = it }, label = { Text("Alamat") })
            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    // Kirim data ke halaman detail
                    navController.navigate("detail/$nama/$nim/$email/$alamat")
                }
            ) {
                Text("SIMPAN")
            }
        }
    }
}
