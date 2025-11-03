package com.example.weatherapp.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.weatherapp.R
import com.example.weatherapp.data.OtherDetailsList


@Composable
fun WeatherScreen(weatherViewModel: WeatherViewModel = viewModel()) {
    val uiState by weatherViewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .safeContentPadding(),
    ) {
        WeatherSearchBar(
            onLocation = {}
        )
        WeatherLocation(
            location = uiState.location,
        )
        WeatherTempDetails(
            imageURL = "https://cdn4.iconfinder.com/data/icons/the-weather-is-nice-today/64/weather_39-512.png",
            weatherCondition = "Haze",
            temperature = 30,
            maxTemp = 32,
            minTemp = 28,
            feelsLikeTemp = 29,
        )
        WeatherOtherDetailsGrid(
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun WeatherOtherDetailsGrid(modifier: Modifier = Modifier) {
    Card(
        shape = CardDefaults.outlinedShape,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.outline),
        modifier = modifier.wrapContentSize(),
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 16.dp),

        ) {
            items(OtherDetailsList.otherDetailsList.size) {
                element ->
                BasicText(
                    text = OtherDetailsList.otherDetailsList[element],
                    autoSize = TextAutoSize.StepBased(
                        maxFontSize = 16.sp,
                        minFontSize = 4.sp,
                    ),
                    maxLines = 1,
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
fun WeatherTempDetails(
    imageURL: String,
    weatherCondition: String,
    temperature: Int,
    maxTemp: Int,
    minTemp: Int,
    feelsLikeTemp: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AsyncImage(
            model = imageURL,
            contentDescription = null
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = weatherCondition,
            fontSize = 40.sp,
        )
        Text(
            text = stringResource(R.string.degreeCelsius, temperature),
            fontSize = 32.sp
        )
        Text(
            text = stringResource(R.string.tempDescription, maxTemp, minTemp, feelsLikeTemp),
            fontStyle = FontStyle.Italic
        )
    }
}

@Composable
fun WeatherLocation(location: String, modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.padding(vertical = 12.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.LocationOn,
            contentDescription = null,
            modifier = Modifier.size(36.dp)
        )
        Text(
            text = location,
            fontSize = 36.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
    }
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
            imeAction = ImeAction.Done),
    )
}

@Composable
@Preview
fun WeatherScreenPreview() {
    WeatherScreen()
}

@Composable
@Preview(device = Devices.TABLET)
fun WeatherScreenPreviewTab() {
    WeatherScreen()
}
