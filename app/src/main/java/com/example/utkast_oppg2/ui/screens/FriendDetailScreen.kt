package com.example.utkast_oppg2.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.utkast_oppg2.data.Friend
import com.example.utkast_oppg2.viewmodels.FriendViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FriendDetailScreen(
    friendId: Int?,
    onEdit: () -> Unit,
    onBack: () -> Unit,
    viewModel: FriendViewModel = viewModel()
) {
    // Last vennen basert på ID
    LaunchedEffect(friendId) {
        if (friendId != null) {
            viewModel.loadFriend(friendId)
        }
    }

    val currentFriend by viewModel.currentFriend.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Venn detaljer") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Tilbake")
                    }
                },
                actions = {
                    IconButton(onClick = onEdit) {
                        Icon(Icons.Default.Edit, contentDescription = "Rediger")
                    }
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Slett")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            currentFriend?.let { friend ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Navn: ${friend.name}",
                            modifier = Modifier.padding(4.dp)
                        )
                        Text(
                            text = "Telefon: ${friend.phone}",
                            modifier = Modifier.padding(4.dp)
                        )
                        Text(
                            text = "Fødselsdag: ${friend.birthday}",
                            modifier = Modifier.padding(4.dp)
                        )
                    }
                }
            } ?: run {
                Text("Venn ikke funnet")
            }
        }

        if (showDeleteDialog) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = false },
                title = { Text("Slett venn") },
                text = { Text("Er du sikker på at du vil slette denne vennen?") },
                confirmButton = {
                    Button(
                        onClick = {
                            currentFriend?.let { viewModel.deleteFriend(it) }
                            showDeleteDialog = false
                            onBack()
                        }
                    ) {
                        Text("Slett")
                    }
                },
                dismissButton = {
                    Button(
                        onClick = { showDeleteDialog = false }
                    ) {
                        Text("Avbryt")
                    }
                }
            )
        }
    }
}