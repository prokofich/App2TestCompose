package com.example.app2testcompose.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.app2testcompose.model.Screen
import com.example.app2testcompose.modelEntity.Note
import com.example.app2testcompose.screens.allNotes.AllNotesScreen
import com.example.app2testcompose.screens.detailsNote.DetailsNoteScreen
import com.example.app2testcompose.screens.login.LoginScreen
import com.example.app2testcompose.screens.registration.RegistrationScreen
import com.example.app2testcompose.screens.settings.SettingsScreen

@Composable
fun AppNavigation(){

    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ){  contentPadding ->
        NavHost(modifier = Modifier.padding(contentPadding),navController = navController, startDestination = Screen.LoginScreen.route){
            composable(Screen.LoginScreen.route){ LoginScreen(navController) }
            composable(Screen.RegistrationScreen.route){ RegistrationScreen(navController = navController, snackbarHostState = snackbarHostState) }
            composable(Screen.AllNotesScreen.route){ AllNotesScreen(navController) }
            composable(
                route = Screen.DetailsNoteScreen.route + "/{noteJson}",
                arguments = listOf(
                    navArgument("noteJson") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    }
                )){
                val noteJson = it.arguments?.getString("noteJson") ?: ""
                val note = .fromJson(noteJson, Note::class.java)
                DetailsNoteScreen(navController)
            }
            composable(Screen.SettingsScreen.route){ SettingsScreen(navController) }
        }
    }

}