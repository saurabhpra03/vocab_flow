package com.vocab.flow.presentation.utils

sealed class Screens(val route: String) {
    data object Home : Screens("home")
    data object History : Screens("history")
}