package com.example.utkast_oppg2.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.utkast_oppg2.data.Friend

@Composable
fun FriendCard(
    friend: Friend,
    onEditClick: (Friend) -> Unit,
    onDeleteClick: (Friend) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = friend.name,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "Telefon: ${friend.phone}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Fødselsdag: ${friend.birthday}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Row {
                IconButton(
                    onClick = { onEditClick(friend) }
                ) {
                    Icon(Icons.Default.Edit, contentDescription = "Rediger")
                }
                IconButton(
                    onClick = { onDeleteClick(friend) }
                ) {
                    Icon(Icons.Default.Delete, contentDescription = "Slett")
                }
            }
        }
    }
}