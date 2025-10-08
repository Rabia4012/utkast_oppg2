package com.example.utkast_oppg2.ui.screens.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.utkast_oppg2.data.Person
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier

@OptIn (ExperimentalMaterial3Api::class)
@Composable
fun PersonDetailScreen(person: Person) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Person detaljer") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Navn: ${person.name}", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Alder: ${person.age}")
            Text("E-post: ${person.email}")
            Text("Telefon: ${person.phone}")
        }
    }
}