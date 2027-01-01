package com.racoonko.zpcruiser

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.racoonko.zpcruiser.ui.theme.ZPCruiserTheme

@Composable
private fun PreviewSurface(content: @Composable () -> Unit) {
    ZPCruiserTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
            content = content,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212)
@Composable
private fun AgeGatePreview() {
    PreviewSurface { AgeGateScreen(onConfirm = {}) }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212)
@Composable
private fun TodayPreview() {
    PreviewSurface {
        TodayScreen(
            vulgarMode = false,
            huntingToday = true,
            onToggleHunting = {},
            onOpenJournal = {},
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212)
@Composable
private fun MapPreview() {
    PreviewSurface { MapScreen() }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212)
@Composable
private fun SafetyPreview() {
    PreviewSurface { SafetyScreen(onQuickExit = {}) }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212)
@Composable
private fun SettingsPreview() {
    PreviewSurface {
        SettingsScreen(
            vulgarMode = true,
            reminderEnabled = false,
            onVulgarModeChange = {},
            onReminderEnabledChange = {},
            onClearJournal = {},
            onBack = {},
        )
    }
}
