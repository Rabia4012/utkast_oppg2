package com.example.utkast_oppg2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.utkast_oppg2.ui.screens.detail.PersonDetailViewModel
import com.example.utkast_oppg2.ui.screens.list.PersonListViewModel
import com.example.utkast_oppg2.ui.screens.preferences.PreferencesViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.utkast_oppg2.ui.screens.detail.PersonDetailScreen
import com.example.utkast_oppg2.ui.screens.list.PersonListScreen
import com.example.utkast_oppg2.ui.screens.preferences.PreferencesScreen


@Composable
fun PersonNavHost() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "list") {
        composable("list") {
            val viewModel: PersonListViewModel = viewModel()
            PersonListScreen(
                persons = viewModel.persons.collectAsState().value,
                onPersonClick = { person ->
                    navController.navigate("detail/${person.id}")
                },
                onAddSampleData = { viewModel.addSampleData() }
            )
        }

        composable(
            route = "detail/{personId}",
            arguments = listOf(navArgument("personId") { type = NavType.IntType })
        ) { backStackEntry ->
            val personId = backStackEntry.arguments?.getInt("personId")
            val viewModel: PersonDetailViewModel = viewModel()
            val person = viewModel.getPerson(personId ?: 0).collectAsState(initial = null).value

            person?.let {
                PersonDetailScreen(person = it)
            }
        }

        composable("preferences") {
            val viewModel: PreferencesViewModel = viewModel()
            PreferencesScreen(
                defaultSmsText = viewModel.defaultSmsText.value,
                serviceEnabled = viewModel.serviceEnabled.value,
                onSmsTextChange = { viewModel.updateSmsText(it) },
                onServiceToggle = { viewModel.toggleService() }
            )
        }
    }
}