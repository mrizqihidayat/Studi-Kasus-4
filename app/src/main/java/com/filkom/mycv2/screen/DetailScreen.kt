package com.filkom.mycv2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DetailScreen(navController: NavController, nama: String, nim: String, email: String, alamat: String) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Text("Halaman Detail", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(20.dp))

            Text("Nama   : $nama")
            Text("NIM    : $nim")
            Text("Email  : $email")
            Text("Alamat : $alamat")

            Spacer(modifier = Modifier.height(30.dp))

            Button(onClick = { navController.navigate("daftar") }) {
                Text("Daftar Lagi")
            }
        }
    }
}
