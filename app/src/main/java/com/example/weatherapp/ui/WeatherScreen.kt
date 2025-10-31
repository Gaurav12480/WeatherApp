package com.example.weatherapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DatePicker
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import java.util.Date

@Composable
fun WeatherScreen(weatherViewModel: WeatherViewModel = viewModel()) {
    val uiState by weatherViewModel.uiState.collectAsState()

    Column {
        WeatherSearchBar(
            onLocation = {}
        )
        WeatherLocationAndDate(
            location = uiState.location,
            date = Date(1726660758)
        )
        WeatherTempDetails(

        )
        WeatherOtherDetailsGrid(

        )
    }
}

@Composable
fun WeatherOtherDetailsGrid() {
    TODO("Not yet implemented")
}

@Composable
fun WeatherTempDetails() {
    TODO("Not yet implemented")
}

@Composable
fun WeatherLocationAndDate(location: String, date: Date) {

}

@Composable
fun WeatherSearchBar(
    modifier: Modifier = Modifier,
    location: String = "",
    onLocation: (String) -> Unit

) {
    OutlinedTextField(
        leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null) },
        value = location,
        onValueChange = { onLocation },
        placeholder = { Text(text = "Search") },
        modifier = modifier
            .fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            autoCorrectEnabled = true,
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Done
        )
    )
}

@Composable
@Preview
fun WeatherScreenPreview() {
    WeatherSearchBar(location = "", onLocation = {})
}
