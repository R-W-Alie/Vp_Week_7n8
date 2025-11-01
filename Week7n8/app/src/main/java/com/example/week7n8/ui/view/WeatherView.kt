package com.example.week7n8.ui.view

// Semua import penting
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.week7n8.R
import com.example.week7n8.ui.viewmodel.WeatherViewModel

@Composable
fun WeatherView(
    vm: WeatherViewModel = viewModel()
) {
    // ambil data dari ViewModel (pakai Flow)
    val weather = vm.weather.collectAsState().value

    // background utama
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFB3E5FC)), // biru muda
        contentAlignment = Alignment.Center
    ) {
        if (weather == null) {
            Text(
                text = "Loading...",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        } else {
            // card utama
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .background(Color.White.copy(alpha = 0.7f))
                    .padding(24.dp)
                    .fillMaxWidth(0.9f)
            ) {
                // icon cuaca — kamu bisa ganti sesuai drawable asset
                Image(
                    painter = painterResource(id = R.drawable.blue_and_black_bold_typography_quote_poster_3), // ubah sesuai asset kamu
                    contentDescription = "Weather Icon",
                    modifier = Modifier.size(100.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // nama kota
                Text(
                    text = weather.cityName,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                )

                // suhu
                Text(
                    text = weather.temperature,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = Color.DarkGray,
                        fontSize = 24.sp
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                // deskripsi cuaca
                Text(
                    text = weather.description,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = Color.Gray,
                        fontSize = 20.sp
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // info tambahan
                Text(
                    text = "Humidity: ${weather.humidity}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Wind: ${weather.windSpeed}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Clouds: ${weather.cloudiness}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
