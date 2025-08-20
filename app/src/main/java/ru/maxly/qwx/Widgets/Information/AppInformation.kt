package ru.maxly.qwx.Widgets.Information

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.maxly.qwx.R
import ru.maxly.qwx.ui.theme.mainBlue

@Composable
fun InformationAppInformation(nameApp: String, context: Context) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            modifier = Modifier.size(40.dp),
            painter = painterResource(R.drawable.app_icon_information),
            contentDescription = null
        )
        Text(nameApp,
            color = mainBlue,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
        val ver = context.packageManager.getPackageInfo(context.packageName, 0)
        Text(ver.versionName.toString(), fontSize = 18.sp)
    }
}