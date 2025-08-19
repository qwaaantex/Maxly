import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import ru.maxly.qwx.Graphs.Objects.Information
import ru.maxly.qwx.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopAppBar(
    onAdding: () -> Unit,
    navController: NavController
) {
    TopAppBar(
        modifier = Modifier.fillMaxWidth(),
        title = {
        },
        navigationIcon = {
            IconButton(onClick = {
                navController.navigate(Information)
            }) {
                Icon(
                    painter = painterResource(R.drawable.information_logo),
                    contentDescription = "Информация"
                )
            }
        },
        actions = {
            IconButton(onClick = onAdding) {
                Icon(
                    painter = painterResource(R.drawable.bot_add),
                    contentDescription = "Добавить"
                )
            }
        }
    )
}