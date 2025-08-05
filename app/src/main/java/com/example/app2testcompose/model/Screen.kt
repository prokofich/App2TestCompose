package com.example.app2testcompose.model

const val LOGIN_SCREEN = "all completed tasks"
const val REGISTRATION_SCREEN = "all pending tasks"
const val ALL_NOTES_SCREEN = "details task"
const val DETAILS_NOTE_SCREEN = "details task"
const val SETTINGS_SCREEN = "details task"

sealed class Screen(val route: String) {
    data object LoginScreen: Screen(LOGIN_SCREEN)
    data object RegistrationScreen: Screen(REGISTRATION_SCREEN)
    data object AllNotesScreen: Screen(ALL_NOTES_SCREEN)
    data object DetailsNoteScreen: Screen(DETAILS_NOTE_SCREEN)
    data object SettingsScreen: Screen(SETTINGS_SCREEN)
}