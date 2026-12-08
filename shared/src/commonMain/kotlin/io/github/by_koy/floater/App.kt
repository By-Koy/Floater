package io.github.by_koy.floater

import Floater.shared.BuildConfig.API_KEY
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

import fuel.Fuel
import fuel.get
import kotlinx.coroutines.runBlocking
import kotlin.time.Clock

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
        Text(getFlight().toString());
    }
}

fun getFlight(): Any {
    return runBlocking {
        val response = Fuel.get(url = "https://aerodatabox.p.rapidapi.com/flights/number/AS2223?withAircraftImage=true&withLocation=true&withFlightPlan=true", headers = mapOf("X-RapidAPI-Host" to "aerodatabox.p.rapidapi.com", "x-rapidapi-key" to API_KEY));
        return@runBlocking response
    }
}