package com.racoonko.zpcruiser.data

import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import kotlin.math.roundToInt

data class BeachWeather(
    val temperatureC: Int,
    val feelsLikeC: Int,
    val windKmh: Int,
    val humidityPercent: Int,
    val summary: String,
    val observedAt: String,
)

object WeatherRepository {
    private const val ENDPOINT =
        "https://api.open-meteo.com/v1/forecast" +
            "?latitude=${BeachInfo.LATITUDE}" +
            "&longitude=${BeachInfo.LONGITUDE}" +
            "&current=temperature_2m,apparent_temperature,relative_humidity_2m,weather_code,wind_speed_10m" +
            "&timezone=Europe%2FBratislava"

    fun fetchCurrent(): BeachWeather {
        val connection = (URL(ENDPOINT).openConnection() as HttpURLConnection).apply {
            connectTimeout = 8_000
            readTimeout = 8_000
            requestMethod = "GET"
            setRequestProperty("Accept", "application/json")
        }
        try {
            val code = connection.responseCode
            if (code !in 200..299) {
                error("Počasie sa nepodarilo načítať ($code).")
            }
            val body = connection.inputStream.bufferedReader().use { it.readText() }
            val current = JSONObject(body).getJSONObject("current")
            val weatherCode = current.getInt("weather_code")
            return BeachWeather(
                temperatureC = current.getDouble("temperature_2m").roundToInt(),
                feelsLikeC = current.getDouble("apparent_temperature").roundToInt(),
                windKmh = current.getDouble("wind_speed_10m").roundToInt(),
                humidityPercent = current.getInt("relative_humidity_2m"),
                summary = weatherSummary(weatherCode),
                observedAt = current.getString("time").replace('T', ' '),
            )
        } finally {
            connection.disconnect()
        }
    }

    private fun weatherSummary(code: Int): String = when (code) {
        0 -> "Jasno"
        1 -> "Prevažne jasno"
        2 -> "Polooblačno"
        3 -> "Oblačno"
        45, 48 -> "Hmla"
        51, 53, 55 -> "Mrholenie"
        61, 63, 65 -> "Dážď"
        71, 73, 75 -> "Sneženie"
        80, 81, 82 -> "Prehánky"
        95, 96, 99 -> "Búrka"
        else -> "Aktuálne počasie"
    }
}
