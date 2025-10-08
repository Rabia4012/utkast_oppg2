package com.example.utkast_oppg2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.room.Room
import com.example.utkast_oppg2.data.AppDatabase
import com.example.utkast_oppg2.ui.theme.Utkast_oppg2Theme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialiser database
        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "person_database"
        ).build()

        setContent {
            YourAppTheme {
                val navController = rememberNavController()

                Scaffold(
                    bottomBar = {
                        BottomNavigation {
                            val currentRoute = navController.currentDestination?.route

                            BottomNavigationItem(
                                icon = { Icon(Icons.Default.List, "Liste") },
                                label = { Text("Personer") },
                                selected = currentRoute == "list",
                                onClick = { navController.navigate("list") }
                            )

                            BottomNavigationItem(
                                icon = { Icon(Icons.Default.Settings, "Innstillinger") },
                                label = { Text("Innstillinger") },
                                selected = currentRoute == "preferences",
                                onClick = { navController.navigate("preferences") }
                            )
                        }
                    }
                ) { padding ->
                    NavHost(
                        navController = navController,
                        startDestination = "list",
                        modifier = Modifier.padding(padding)
                    ) {
                        // ... samme navigasjonsgraf som tidligere
                    }
                }
            }
        }
    }
}