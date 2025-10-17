package com.example.utkast_oppg2.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.utkast_oppg2.data.Friend
import com.example.utkast_oppg2.ui.components.FriendList
import com.example.utkast_oppg2.viewmodels.FriendViewModel

@Composable
fun FriendListScreen(
    navController: NavHostController,
    viewModel: FriendViewModel = viewModel()
) {
    val friends by viewModel.friends.collectAsState(initial = emptyList())
    var friendToDelete by remember { mutableStateOf<Friend?>(null) }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.clearCurrentFriend()
    }

    Scaffold(
        floatingActionButton = {
            Column {
                ExtendedFloatingActionButton(
                    onClick = {
                        navController.navigate("preferences")
                    },
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Icon(Icons.Default.Settings, contentDescription = "Innstillinger")
                    Text("Innstillinger")
                }
                ExtendedFloatingActionButton(
                    onClick = {
                        navController.navigate("addFriend")
                    }
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Legg til venn")
                    Text("Legg til venn")
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            FriendList(
                friends = friends,
                onEditFriend = { friend ->
                    viewModel.loadFriend(friend.id)
                    navController.navigate("editFriend/${friend.id}")
                },
                onDeleteFriend = { friend ->
                    friendToDelete = friend
                },
                modifier = Modifier.fillMaxSize()
            )
        }
    }

    // Delete confirmation dialog
    friendToDelete?.let { friend ->
        AlertDialog(
            onDismissRequest = { friendToDelete = null },
            title = { Text("Slett venn") },
            text = { Text("Er du sikker på at du vil slette ${friend.name}?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteFriend(friend)
                        friendToDelete = null
                    }
                ) {
                    Text("Slett")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { friendToDelete = null }
                ) {
                    Text("Avbryt")
                }
            }
        )
    }
}