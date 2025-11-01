package com.example.week7n8.ui.model

// Model versi UI — biar kalau API-nya berubah, UI tetap aman
data class WeatherModel(
    val cityName: String,
    val temperature: String,
    val description: String,
    val humidity: String,
    val windSpeed: String,
    val cloudiness: String
)
