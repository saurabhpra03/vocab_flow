package com.vocab.flow.presentation.ui.view.home

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vocab.flow.presentation.ui.theme.VocabFlowTheme
import com.vocab.flow.presentation.ui.view.history.HistoryScreen
import com.vocab.flow.presentation.utils.Screens
import com.vocab.flow.presentation.utils.SharedPref

@Composable
fun MainNavHost(sharedPref: SharedPref) {

    val navController = rememberNavController()

    VocabFlowTheme {
        NavHost(
            navController = navController,
            startDestination = Screens.Home.route
        ) {
            composable(Screens.Home.route) {
                HomeScreen(sharedPref, {
                    navController.navigate(Screens.History.route) {
                        popUpTo(Screens.Home.route) {
                            inclusive = false
                        }
                    }
                })
            }

            composable(Screens.History.route) {
                HistoryScreen({
                    navController.popBackStack()
                })
            }

        }
    }
}