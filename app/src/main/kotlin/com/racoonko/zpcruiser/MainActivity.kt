package com.racoonko.zpcruiser

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.racoonko.zpcruiser.ui.theme.ZlatePieskyTheme

class MainActivity : ComponentActivity() {
    companion object {
        const val EXTRA_SCREEN = "screen"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val startDestination = screenFrom(intent)
        setContent {
            ZlatePieskyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    ZlatePieskyApp(startDestination = startDestination)
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        recreate()
    }

    private fun screenFrom(intent: Intent): String {
        return intent.getStringExtra(EXTRA_SCREEN)
            ?.takeIf { it in setOf("today", "map", "facilities", "safety") }
            ?: "today"
    }
}
