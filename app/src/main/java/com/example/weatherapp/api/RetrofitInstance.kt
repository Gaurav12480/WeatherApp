package com.example.weatherapp.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
const val BASE_URL = "https://api.openweathermap.org/data/2.5/"
object RetrofitInstance {
    fun getInstance() : WeatherAPI {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        return retrofit.create(WeatherAPI::class.java)  //create: Create an implementation of the API endpoints
    }
}
