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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.racoonko.zpcruiser.data.BeachInfo

@Composable
fun FacilitiesScreen() {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Služby a zázemie", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Prehľad vybavenia Areálu zdravia Zlaté Piesky. Rozsah služieb závisí od sezóny a počasia.",
            style = MaterialTheme.typography.bodyLarge,
        )

        BeachInfo.facilities.forEach { facility ->
            InfoCard(title = facility.title) {
                Text(facility.detail)
            }
        }

        InfoCard(title = "Kontakt na areál") {
            Text(BeachInfo.OPERATOR)
            Text(BeachInfo.ADDRESS)
            Spacer(Modifier.height(4.dp))
            Text("Recepcia: ${BeachInfo.RECEPTION_PHONE_DISPLAY}")
            Text(BeachInfo.EMAIL)
        }

        OutlinedButton(
            onClick = { dialNumber(context, BeachInfo.RECEPTION_PHONE) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Zavolať na recepciu")
        }
        OutlinedButton(
            onClick = { openWeb(context, BeachInfo.OFFICIAL_URL) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Cenník a dokumenty na webe STaRZ")
        }
    }
}
