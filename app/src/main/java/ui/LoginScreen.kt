package ui

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button
import androidx.compose.ui.platform.LocalContext

@Composable
    fun login (registerDugme: ()-> Unit)
    {
        val context = LocalContext.current
        var textInput by remember { mutableStateOf("")}
        var passInput by remember {mutableStateOf("")}
        Text("Unesi username")
        Column(modifier = Modifier.padding(50.dp)){
            OutlinedTextField(
                value = textInput,
                onValueChange = { newValue -> textInput = newValue },
                label = { Text("Unesi nesto pederu") }

            )
            Text("Unesi password")
            OutlinedTextField(
                value = passInput,
                onValueChange = { newValue -> passInput = newValue }
            )

            Button(
                onClick = { Toast.makeText(context, "KLIKNUT SAM", Toast.LENGTH_SHORT).show()}
            )
            {
                Text("ja sam dugme")
            }
            Button(
                onClick = {registerDugme()}
            )
            {
                Text("Idemo u register thingy")
            }

        }
    }