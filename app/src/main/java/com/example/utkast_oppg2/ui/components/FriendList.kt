package com.example.utkast_oppg2.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.utkast_oppg2.data.Friend

@Composable
fun FriendList(
    friends: List<Friend>,
    onEditFriend: (Friend) -> Unit,
    onDeleteFriend: (Friend) -> Unit,
    modifier: Modifier = Modifier
) {
    if (friends.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Ingen venner registrert",
                style = androidx.compose.material3.MaterialTheme.typography.bodyLarge
            )
        }
    } else {
        LazyColumn(
            modifier = modifier.padding(8.dp)
        ) {
            items(friends) { friend ->
                FriendCard(
                    friend = friend,
                    onEditClick = onEditFriend,
                    onDeleteClick = onDeleteFriend,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}