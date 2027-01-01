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
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.racoonko.zpcruiser.data.BeachInfo

@Composable
fun SafetyScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Bezpečnosť pri vode", style = MaterialTheme.typography.headlineMedium)
        Text(
            "V núdzi volajte tiesňovú linku. Tlačidlo otvorí vytáčanie čísla 112, hovor spustíte v telefóne.",
            style = MaterialTheme.typography.bodyLarge,
        )

        Button(
            onClick = { dialNumber(context, "112") },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB3261E), contentColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp),
        ) {
            Text("SOS – vytočiť 112", style = MaterialTheme.typography.headlineSmall)
        }

        OutlinedButton(
            onClick = { dialNumber(context, "155") },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Záchranná zdravotná služba 155")
        }
        OutlinedButton(
            onClick = { dialNumber(context, BeachInfo.RECEPTION_PHONE) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Recepcia areálu ${BeachInfo.RECEPTION_PHONE_DISPLAY}")
        }
        OutlinedButton(
            onClick = { shareBeachLocation(context) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Zdieľať polohu areálu")
        }
        Text(
            "Aplikácia nezisťuje GPS polohu telefónu. Zdieľa sa adresa a mapa areálu Zlaté Piesky, aby ste ju mohli poslať blízkym alebo záchranárom.",
            style = MaterialTheme.typography.bodySmall,
        )

        InfoCard(title = "Pravidlá jazera") {
            BeachInfo.lakeSafety.forEach { rule ->
                Text("• $rule")
                Spacer(Modifier.height(6.dp))
            }
        }

        InfoCard(title = "Upozornenie pre dospelých") {
            Text(BeachInfo.naturistNotice)
        }

        InfoCard(title = "Súkromie") {
            Text(
                "Aplikácia nežiada polohu, kontakty ani telefón. Tiesňové volanie používa vytáčanie, nie automatický hovor. " +
                    "Počasie sa sťahuje pre súradnice jazera zo služby Open-Meteo.",
            )
        }
    }
}
