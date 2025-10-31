package com.example.weatherapp

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

//https://api.openweathermap.org/data/2.5/weather?q=Jaipur&appid=7e19e127e8ef2d8245894076a51c3496&units=metric

const val BASE_URL = "https://api.openweathermap.org/data/2.5/weather"
object RetrofitInstance {
    fun getInstance() : Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}