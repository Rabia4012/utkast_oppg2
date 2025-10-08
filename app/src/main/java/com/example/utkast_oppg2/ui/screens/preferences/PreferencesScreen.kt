package com.example.utkast_oppg2.ui.screens.preferences

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.utkast_oppg2.ui.screens.preferences.PreferencesViewModel



@Composable
fun PreferencesScreen(
    defaultSmsText: String,
    serviceEnabled: Boolean,
    onSmsTextChange: (String) -> Unit,
    onServiceToggle: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Innstillinger") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Standard SMS-tekst:", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = defaultSmsText,
                onValueChange = onSmsTextChange,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Tjeneste aktivert:")
                Switch(
                    checked = serviceEnabled,
                    onCheckedChange = { onServiceToggle() }
                )
            }
        }
    }
}