package com.racoonko.zpcruiser

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DecoyCalculatorScreen(onClose: () -> Unit) {
    var display by remember { mutableStateOf("0") }
    var stored by remember { mutableStateOf<Double?>(null) }
    var pendingOp by remember { mutableStateOf<String?>(null) }
    var fresh by remember { mutableStateOf(true) }

    fun applyOp(next: String) {
        val current = display.toDoubleOrNull() ?: 0.0
        val left = stored
        val op = pendingOp
        val result = if (left != null && op != null) {
            when (op) {
                "+" -> left + current
                "−" -> left - current
                "×" -> left * current
                "÷" -> if (current == 0.0) left else left / current
                else -> current
            }
        } else {
            current
        }
        stored = result
        pendingOp = next
        display = trimNumber(result)
        fresh = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Kalkulačka", style = MaterialTheme.typography.headlineMedium)
        Text(
            display,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp),
            style = MaterialTheme.typography.displaySmall,
        )
        val keys = listOf(
            listOf("7", "8", "9", "÷"),
            listOf("4", "5", "6", "×"),
            listOf("1", "2", "3", "−"),
            listOf("C", "0", "=", "+"),
        )
        keys.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                row.forEach { key ->
                    Button(
                        onClick = {
                            when (key) {
                                "C" -> {
                                    display = "0"
                                    stored = null
                                    pendingOp = null
                                    fresh = true
                                }
                                "+", "−", "×", "÷" -> applyOp(key)
                                "=" -> {
                                    applyOp(pendingOp ?: "+")
                                    pendingOp = null
                                }
                                else -> {
                                    display = if (fresh || display == "0") key else display + key
                                    fresh = false
                                }
                            }
                        },
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(key)
                    }
                }
            }
        }
        OutlinedButton(
            onClick = onClose,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.CenterHorizontally),
        ) {
            Text("Späť do appky")
        }
    }
}

private fun trimNumber(value: Double): String {
    return if (value % 1.0 == 0.0) value.toInt().toString() else value.toString()
}
