package com.example.utkast_oppg2.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.utkast_oppg2.data.AppPreferences
import com.example.utkast_oppg2.ui.components.PreferenceItem
import com.example.utkast_oppg2.viewmodels.PreferencesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PreferencesScreen(
    navController: NavHostController,
    viewModel: PreferencesViewModel = viewModel()
) {
    val preferences by viewModel.appPreferences.collectAsState(
        initial = AppPreferences() // Legg til initial verdi her
    )

    var smsMessage by remember { mutableStateOf("") }

    // Oppdater SMS-melding når preferences lastes
    LaunchedEffect(preferences.defaultSmsMessage) {
        smsMessage = preferences.defaultSmsMessage
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Innstillinger") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Tilbake")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            PreferenceItem(
                title = "SMS-tjeneste",
                description = "Send automatiske SMS-er på fødselsdager",
                checked = preferences.isSmsServiceEnabled,
                onCheckedChange = { enabled ->
                    viewModel.updateSmsServiceEnabled(enabled)
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = smsMessage,
                onValueChange = { smsMessage = it },
                label = { Text("Standard SMS-melding") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            Button(
                onClick = {
                    viewModel.updateDefaultSmsMessage(smsMessage)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Lagre melding")
            }
        }
    }
}