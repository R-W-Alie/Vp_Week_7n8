package com.example.week7n8.data.repository

import com.example.week7n8.data.dto.DataWeather
import com.example.week7n8.data.service.WeatherService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class WeatherRepository {

    // Base URL dari OpenWeatherMap API
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.openweathermap.org/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // Menghubungkan ke interface service
    private val service = retrofit.create(WeatherService::class.java)

    // Fungsi untuk ambil data cuaca
    suspend fun getWeather(city: String, apiKey: String): DataWeather {
        return service.getWeather(city, apiKey)
    }
}
