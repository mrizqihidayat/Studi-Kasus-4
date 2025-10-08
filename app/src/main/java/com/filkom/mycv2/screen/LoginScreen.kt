package com.filkom.mycv2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun LoginScreen(navController: NavController) {
    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Halaman Login", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = nim,
                onValueChange = { nim = it },
                label = { Text("NIM") }
            )
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("Nama") }
            )
            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    // Hardcode email & alamat kosong karena dari login
                    navController.navigate("detail/$nama/$nim/-/-")
                }
            ) {
                Text("Login")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(onClick = { navController.navigate("daftar") }) {
                Text("Daftar")
            }
        }
    }
}
