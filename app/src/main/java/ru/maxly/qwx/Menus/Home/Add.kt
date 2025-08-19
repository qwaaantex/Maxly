package ru.maxly.qwx.Menus.Home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ru.maxly.qwx.ui.theme.mainBlue
import ru.maxly.qwx.ui.theme.redClose

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeAdd(
    onDissmiss: () -> Unit
) {
    var name by remember {
        mutableStateOf("")
    }
    AlertDialog(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White),
        onDismissRequest = onDissmiss
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                contentAlignment = Alignment.TopEnd
            ) {
                IconButton(
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = redClose,
                    ),
                    onClick = onDissmiss
                ) {
                    Icon(
                        tint = Color.White,
                        imageVector = Icons.Default.Close,
                        contentDescription = null,
                        modifier = Modifier
                            .size(36.dp)
                            .padding(4.dp)
                    )
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.background(shape = CircleShape, color = mainBlue)
                ) {
                    Icon(
                        tint = Color.White,
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        modifier = Modifier
                            .size(60.dp)
                            .padding(4.dp)
                    )
                }
                TextField(
                    shape = RoundedCornerShape(16.dp),
                    colors = TextFieldDefaults.colors(
                        disabledContainerColor = Color.LightGray,
                        disabledIndicatorColor = Color.Transparent,
                        errorIndicatorColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    value = name,
                    placeholder = {
                        Text("Укажите имя...", color = Color.LightGray)
                    },
                    onValueChange = { text ->
                        name = text
                    }
                )
                TextField(
                    shape = RoundedCornerShape(16.dp),
                    value = name,
                    colors = TextFieldDefaults.colors(
                        disabledContainerColor = Color.LightGray,
                        disabledIndicatorColor = Color.Transparent,
                        errorIndicatorColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    placeholder = {
                        Text("Укажите айди...", color = Color.LightGray)
                    },
                    onValueChange = { text ->
                        name = text
                    }
                )
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = mainBlue
                    ),
                    onClick = {}) {
                    Text("Создать")
                }
            }
        }
    }
}