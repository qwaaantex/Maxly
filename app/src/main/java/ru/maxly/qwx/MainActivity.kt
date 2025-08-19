package ru.maxly.qwx

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import ru.maxly.qwx.Graphs.Graph
import ru.maxly.qwx.ui.theme.MaxlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaxlyTheme {
                val navHostController = rememberNavController()
                Graph(navHostController)
            }
        }
    }
}