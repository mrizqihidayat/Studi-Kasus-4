package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.ui.theme.MyCV2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyCV2Theme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "login") {
                    composable("login") { LoginScreen(navController) }
                    composable("daftar") { DaftarScreen(navController) }
                    composable("detail/{nama}/{nim}/{email}/{alamat}") { backStackEntry ->
                        val nama = backStackEntry.arguments?.getString("nama") ?: "-"
                        val nim = backStackEntry.arguments?.getString("nim") ?: "-"
                        val email = backStackEntry.arguments?.getString("email") ?: "-"
                        val alamat = backStackEntry.arguments?.getString("alamat") ?: "-"
                        DetailScreen(navController, nama, nim, email, alamat)
                    }
                }
            }
        }
    }
}
