package com.racoonko.zpcruiser

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.racoonko.zpcruiser.data.BeachZones

@Composable
fun MapScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Zóny na Zlatých Pieskoch", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Mapa bez API kľúča. Každá zóna sa otvorí v tvojej mapovej aplikácii.",
            style = MaterialTheme.typography.bodyMedium,
        )
        Button(
            onClick = {
                val uri = Uri.parse("geo:48.1847,17.1894?q=48.1847,17.1894(Zlaté Piesky)")
                context.startActivity(Intent(Intent.ACTION_VIEW, uri))
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Otvoriť celé jazero v mapách")
        }
        BeachZones.all.forEach { zone ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(zone.name, style = MaterialTheme.typography.titleLarge)
                    Text(zone.description)
                    Text(zone.safetyNote, style = MaterialTheme.typography.bodySmall)
                    OutlinedButton(
                        onClick = {
                            val uri = Uri.parse(
                                "geo:${zone.latitude},${zone.longitude}?q=${zone.latitude},${zone.longitude}(${Uri.encode(zone.name)})",
                            )
                            context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                        },
                    ) {
                        Text("Ukázať na mape")
                    }
                }
            }
        }
    }
}
