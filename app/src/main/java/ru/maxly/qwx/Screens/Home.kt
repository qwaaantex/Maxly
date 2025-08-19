package ru.maxly.qwx.Screens

import HomeTopAppBar
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import ru.maxly.qwx.Menus.Home.HomeAdd

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val isOpenAdding = remember {
        mutableStateOf(false)
    }
    Scaffold(
        topBar = {
            HomeTopAppBar(navController = navController, onAdding = {
                isOpenAdding.value = true
            })
        }
    ) { padding ->
        Column(modifier = Modifier
            .padding(padding)
            .fillMaxSize()) {
            if (isOpenAdding.value) {
                HomeAdd {
                    isOpenAdding.value = false
                }
            }
        }
    }
}