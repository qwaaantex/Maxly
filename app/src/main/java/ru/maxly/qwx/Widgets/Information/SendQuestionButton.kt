package ru.maxly.qwx.Widgets.Information

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import ru.maxly.qwx.ui.theme.mainBlue


@Composable
fun InformationSendQuestionButton(onSend: () -> Unit) {
    Button(
        onClick = onSend,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = mainBlue
        )
    ) {
        Text("Отправить")
    }
}