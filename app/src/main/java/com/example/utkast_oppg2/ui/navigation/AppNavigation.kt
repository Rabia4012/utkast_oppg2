package com.example.utkast_oppg2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.utkast_oppg2.ui.screens.AddEditFriendScreen
import com.example.utkast_oppg2.ui.screens.FriendListScreen
import com.example.utkast_oppg2.ui.screens.PreferencesScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "friends"
    ) {
        composable("friends") {
            FriendListScreen(navController = navController)
        }

        composable("addFriend") {
            AddEditFriendScreen(navController = navController)
        }

        composable("editFriend/{friendId}") { backStackEntry ->
            val friendId = backStackEntry.arguments?.getString("friendId")?.toIntOrNull()
            AddEditFriendScreen(
                navController = navController,
                friendId = friendId
            )
        }

        composable("preferences") {
            PreferencesScreen(navController = navController)
        }
    }
}