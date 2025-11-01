package com.example.week7n8.data.service

import com.example.week7n8.data.dto.DataWeather
import retrofit2.http.GET
import retrofit2.http.Query

// Interface Retrofit untuk memanggil API OpenWeatherMap
interface WeatherService {
    @GET("data/2.5/weather")
    suspend fun getWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): DataWeather
}
