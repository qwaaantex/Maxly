package ru.maxly.qwx.Widgets.Information

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ru.maxly.qwx.ui.theme.mainBlue

@Composable
fun InformationHelp() {
    var text by remember {
        mutableStateOf("")
    }
    TextField(
        placeholder = {
            Text("Укажите причину...", color = Color.LightGray)
        },
        trailingIcon = {
            IconButton(onClick = {
                text = ""
            }) {
                Icon(
                    tint = mainBlue,
                    imageVector = Icons.Default.Clear,
                    contentDescription = "Очистить"
                )
            }
        },
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(
            disabledContainerColor = Color.LightGray,
            disabledIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        value = text, onValueChange = { value ->
            text = value
        })
}