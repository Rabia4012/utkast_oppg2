package com.example.utkast_oppg2.ui.screens.list

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.utkast_oppg2.data.Person
import com.example.utkast_oppg2.ui.screens.list.PersonListItem


@Composable
fun PersonListScreen(
    persons: List<Person>,
    onPersonClick: (Person) -> Unit,
    onAddSampleData: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Personer") })
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddSampleData,
                icon = { Icon(Icons.Default.Add, "Legg til data") },
                text = { Text("Legg til testdata") }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            if (persons.isEmpty()) {
                Text("Ingen personer lagt til", modifier = Modifier.padding(16.dp))
            } else {
                LazyColumn {
                    items(persons) { person ->
                        PersonListItem(
                            person = person,
                            onItemClick = onPersonClick
                        )
                    }
                }
            }
        }
    }
}