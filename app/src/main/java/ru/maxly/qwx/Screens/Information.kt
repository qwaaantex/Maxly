package ru.maxly.qwx.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import ru.maxly.qwx.Bars.Information.InformationTopAppBar
import ru.maxly.qwx.Widgets.Information.InformationAppInformation
import ru.maxly.qwx.Widgets.Information.InformationAskQuestion
import ru.maxly.qwx.Widgets.Information.InformationHelp
import ru.maxly.qwx.Widgets.Information.InformationNeedAnswer
import ru.maxly.qwx.Widgets.Information.InformationNeedHelp
import ru.maxly.qwx.Widgets.Information.InformationSendHelpButton
import ru.maxly.qwx.Widgets.Information.InformationSendQuestionButton

@Composable
fun InformationScreen(navController: NavController) {
    Scaffold(
        topBar = {
            InformationTopAppBar(navController)
        }
    ) { padding ->
        val context = LocalContext.current
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            InformationAppInformation("Maxly", context)
            Spacer(
                modifier = Modifier.height(6.dp)
            )
            InformationNeedHelp()
            Spacer(
                modifier = Modifier.height(8.dp)
            )
            InformationHelp()
            Spacer(
                modifier = Modifier.height(6.dp)
            )
            InformationSendHelpButton {  }
            Spacer(
                modifier = Modifier.height(6.dp)
            )
            InformationNeedAnswer()
            Spacer(
                modifier = Modifier.height(8.dp)
            )
            InformationAskQuestion()
            Spacer(
                modifier = Modifier.height(6.dp)
            )
            InformationSendQuestionButton { }
        }
    }
}