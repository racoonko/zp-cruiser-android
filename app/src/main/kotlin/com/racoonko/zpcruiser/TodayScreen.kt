package com.racoonko.zpcruiser

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.racoonko.zpcruiser.data.BeachInfo
import com.racoonko.zpcruiser.data.BeachWeather
import com.racoonko.zpcruiser.data.WeatherRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun TodayScreen(onOpenMap: () -> Unit) {
    val context = LocalContext.current
    val today = remember { BeachInfo.today() }
    val dateLabel = remember(today) {
        today.format(DateTimeFormatter.ofPattern("EEEE d. MMMM yyyy", Locale.forLanguageTag("sk-SK")))
            .replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.forLanguageTag("sk-SK")) else it.toString() }
    }

    var weather by remember { mutableStateOf<BeachWeather?>(null) }
    var weatherError by remember { mutableStateOf<String?>(null) }
    var weatherLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        weatherLoading = true
        weatherError = null
        runCatching {
            withContext(Dispatchers.IO) { WeatherRepository.fetchCurrent() }
        }.onSuccess {
            weather = it
        }.onFailure {
            weatherError = "Počasie sa teraz nepodarilo načítať. Skontrolujte pripojenie a skúste to znova neskôr."
        }
        weatherLoading = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Dnes na Zlatých pieskoch", style = MaterialTheme.typography.headlineMedium)
        Text(dateLabel, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        Text(BeachInfo.placeDescription, style = MaterialTheme.typography.bodyLarge)

        InfoCard(title = "Otváracie hodiny a sezóna") {
            Text(BeachInfo.areaHoursLabel(today))
            Spacer(Modifier.height(8.dp))
            Text(BeachInfo.bathingLabel(today))
            Spacer(Modifier.height(8.dp))
            Text(
                "Hodiny môže správca zmeniť. Pred cestou si ich overte na recepcii ${BeachInfo.RECEPTION_PHONE_DISPLAY}.",
                style = MaterialTheme.typography.bodyMedium,
            )
        }

        InfoCard(title = "Počasie pri jazere") {
            when {
                weatherLoading -> CircularProgressIndicator()
                weather != null -> {
                    val current = weather!!
                    Text("${current.summary}, ${current.temperatureC} °C", style = MaterialTheme.typography.titleLarge)
                    Text("Pocitovo ${current.feelsLikeC} °C · vietor ${current.windKmh} km/h · vlhkosť ${current.humidityPercent} %")
                    Text("Aktualizované: ${current.observedAt}", style = MaterialTheme.typography.bodySmall)
                    Text(
                        "Predpoveď je pre súradnice jazera, nie pre polohu telefónu.",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
                else -> {
                    Text(weatherError ?: "Počasie nie je k dispozícii.")
                    Text("Bez pripojenia ostáva aspoň sezóna a zoznam vecí so sebou.", style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        InfoCard(title = "Čo si zbaliť") {
            BeachInfo.whatToBring.forEach { item ->
                Text("• $item")
            }
        }

        InfoCard(title = "Ako sa dostať") {
            Text(BeachInfo.ADDRESS)
            Spacer(Modifier.height(8.dp))
            Text(BeachInfo.transport)
        }

        Button(
            onClick = { openDirections(context) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Navigovať na Zlaté Piesky")
        }
        OutlinedButton(
            onClick = onOpenMap,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Otvoriť mapu areálu")
        }
        OutlinedButton(
            onClick = { openWeb(context, BeachInfo.OFFICIAL_URL) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Oficiálna stránka STaRZ")
        }
    }
}

@Composable
internal fun InfoCard(
    title: String,
    content: @Composable () -> Unit,
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            content()
        }
    }
}
