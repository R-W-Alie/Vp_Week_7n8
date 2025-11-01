package com.example.week7n8.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week7n8.data.repository.WeatherRepository
import com.example.week7n8.ui.model.WeatherModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()
    private val apiKey = "55d3b95ab7ed8969e85a79b1ed9e671b"

    private val _weather = MutableStateFlow<WeatherModel?>(null)
    val weather: StateFlow<WeatherModel?> = _weather

    init {
        fetchWeather("Surabaya")
    }

    private fun fetchWeather(city: String) {
        viewModelScope.launch {
            try {
                val data = repository.getWeather(city, apiKey)
                _weather.value = WeatherModel(
                    cityName = data.name,
                    temperature = "${data.main.temp}°C",
                    description = data.weather[0].description.replaceFirstChar { it.uppercase() },
                    humidity = "${data.main.humidity}%",
                    windSpeed = "${data.wind.speed} m/s",
                    cloudiness = "${data.clouds.all}%"
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
