package com.example.weatherapp.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.weatherapp.BuildConfig
import com.example.weatherapp.R
import com.example.weatherapp.data.WeatherOtherDetail
import com.sillydevices.compose.ui.AutoSizeText


@Composable
fun WeatherScreen(modifier: Modifier = Modifier, weatherViewModel: WeatherViewModel = viewModel()) {
    val uiState by weatherViewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .safeContentPadding()
            .padding(8.dp),
    ) {

        WeatherSearchBar(onSearch = { location -> weatherViewModel.getWeather(location)})
        uiState?.let {
            val otherDetails =  listOf(
                WeatherOtherDetail("Precipitation", it.rain.`1h`.toString() ?: "0", "mm/h"),
                WeatherOtherDetail("Humidity", it.main.humidity.toString(),"%"),
                WeatherOtherDetail("Wind Speed", it.wind.speed.toString(), "m/s"),
                WeatherOtherDetail("Pressure", it.main.pressure.toString(), "hPa"),
                WeatherOtherDetail("Cloudiness", it.clouds.all.toString(), "%"),
                WeatherOtherDetail("Visibility", it.visibility.toString(), "m")
            )
            WeatherLocation(location = it.name)
            WeatherTempDetails(
                iconURL = "https://openweathermap.org/img/wn/${it.weather[0].icon}@4x.png",
                weatherCondition = it.weather[0].description,
                temperature = it.main.temp,
                maxTemp = it.main.temp_max,
                minTemp = it.main.temp_min,
                feelsLikeTemp = it.main.feels_like,
            )
            WeatherOtherDetailsGrid(
                modifier = Modifier.weight(1f),
                otherDetails = otherDetails
            )
        }
    }
}

@Composable
fun WeatherOtherDetailsGrid(modifier: Modifier = Modifier, otherDetails: List<WeatherOtherDetail>) {
    Card(
        shape = CardDefaults.outlinedShape,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.outline),
        modifier = modifier
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 16.dp),

        ) {
            items(otherDetails) {
                item ->
                OtherDetailElement(
                    label = item.label,
                    value = item.value,
                    unit = item.unit
                    )
            }
        }
    }
}

@Composable
fun OtherDetailElement(label: String, value: String, unit: String) {
    AutoSizeText(
        text = "$label: $value$unit",
        maxFontSize = 16.sp,
        minFontSize = 4.sp,
        maxLines = 1,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
    )
}

@Composable
fun WeatherTempDetails(
    iconURL: String,
    weatherCondition: String,
    temperature: Double,
    maxTemp: Double,
    minTemp: Double,
    feelsLikeTemp: Double,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AsyncImage(
            model = iconURL,
            contentDescription = null,
            modifier = Modifier
                .size(240.dp),
            contentScale = ContentScale.Fit,

        )
        Text(
            text = weatherCondition.uppercase(),
            fontSize = 32.sp,
            lineHeight = 34.sp,
            textAlign = TextAlign.Center,
            style = TextStyle(
                brush = Brush.linearGradient(colors = getWeatherGradient(condition = weatherCondition)),
            )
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
            modifier = Modifier.padding(horizontal = 4.dp),
            lineHeight = 36.sp
        )
    }
}

@Composable
fun WeatherSearchBar(
    modifier: Modifier = Modifier,
    onSearch: (String) -> Unit
) {
    var location by rememberSaveable { mutableStateOf("") }
    OutlinedTextField(
        leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null) },
        value = location,
        onValueChange = { location = it },
        placeholder = { Text(text = "Search") },
        modifier = modifier
            .fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            autoCorrectEnabled = true,
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(
            onSearch = { onSearch(location) }
        )
    )
}

fun getWeatherGradient(condition: String): List<Color> {
    return when {
        condition.contains("clear", ignoreCase = true) ->
            listOf(Color(0xFFFFD54F), Color(0xFFFFB300)) // sunny

        condition.contains("cloud", ignoreCase = true) ->
            listOf(Color(0xFFB0BEC5), Color(0xFF90A4AE)) // cloudy

        condition.contains("rain", ignoreCase = true) ->
            listOf(Color(0xFF4FC3F7), Color(0xFF01579B)) // rainy

        condition.contains("thunder", ignoreCase = true) ->
            listOf(Color(0xFF37474F), Color(0xFFFFD600)) // thunderstorm

        condition.contains("snow", ignoreCase = true) ->
            listOf(Color(0xFFE1F5FE), Color(0xFFB3E5FC)) // snow

        condition.contains("mist", ignoreCase = true) || condition.contains("fog", ignoreCase = true) ->
            listOf(Color(0xFFCFD8DC), Color(0xFFB0BEC5)) // mist/fog

        else ->
            listOf(Color(0xFF90CAF9), Color(0xFF1565C0)) // default sky blue
    }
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
