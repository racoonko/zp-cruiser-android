package com.racoonko.zpcruiser

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.racoonko.zpcruiser.data.AgePolicy

@Composable
fun AgeGateScreen(onConfirm: () -> Unit) {
    var ageText by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Len pre dospelých", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        Text(
            "ZP Cruiser je denný sprievodca pre Zlaté Piesky. Obsah je určený ľuďom od ${AgePolicy.MIN_AGE} rokov. Súhlas je povinný.",
            style = MaterialTheme.typography.bodyLarge,
        )
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = ageText,
            onValueChange = {
                ageText = it.filter { ch -> ch.isDigit() }.take(3)
                error = null
            },
            label = { Text("Tvoj vek") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        error?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                val age = ageText.toIntOrNull()
                if (age != null && AgePolicy.isOldEnough(age)) {
                    onConfirm()
                } else {
                    error = "Aplikáciu môžeš používať až od ${AgePolicy.MIN_AGE} rokov."
                }
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Vstúpiť")
        }
    }
}
