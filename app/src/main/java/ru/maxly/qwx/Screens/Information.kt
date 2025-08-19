package ru.maxly.qwx.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import ru.maxly.qwx.Bars.Information.InformationTopAppBar

@Composable
fun InformationScreen(navController: NavController) {
    Scaffold(
        topBar = {
            InformationTopAppBar(navController)
        }
    ) { padding ->
        Column(modifier = Modifier
            .padding(padding)
            .fillMaxSize()) { }
    }
}