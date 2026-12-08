package io.github.by_koy.floater

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    var flightNum by remember { mutableStateOf(0) }

    FlowColumn (Modifier.background(Color.White)) {
//        TextField(
//            field,
//            value = TextFieldValue,
//            label = { Text("Flight number")},
//            onValueChange = { TextFieldValue -> Unit }
//        );
        Text(Main.getFlight());
        Button(onClick = {}, enabled = true) {}
    }
}