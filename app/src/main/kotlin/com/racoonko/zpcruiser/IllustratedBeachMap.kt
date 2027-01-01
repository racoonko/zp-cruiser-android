package com.racoonko.zpcruiser

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun IllustratedBeachMap(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(Color(0xFFE7D7B1), RoundedCornerShape(16.dp)),
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(12.dp)) {
            val lake = Path().apply {
                moveTo(size.width * 0.18f, size.height * 0.42f)
                cubicTo(
                    size.width * 0.12f, size.height * 0.18f,
                    size.width * 0.42f, size.height * 0.08f,
                    size.width * 0.62f, size.height * 0.22f,
                )
                cubicTo(
                    size.width * 0.88f, size.height * 0.38f,
                    size.width * 0.90f, size.height * 0.72f,
                    size.width * 0.58f, size.height * 0.82f,
                )
                cubicTo(
                    size.width * 0.30f, size.height * 0.90f,
                    size.width * 0.22f, size.height * 0.62f,
                    size.width * 0.18f, size.height * 0.42f,
                )
                close()
            }
            drawPath(lake, Color(0xFF1F8AAB))
            drawPath(lake, Color(0xFF0B6E8A), style = Stroke(width = 6f))

            // Main paid beach on the south-west shore.
            drawOval(
                color = Color(0xFFF4E4B8),
                topLeft = Offset(size.width * 0.22f, size.height * 0.62f),
                size = Size(size.width * 0.28f, size.height * 0.16f),
            )

            val pin = Offset(size.width * 0.46f, size.height * 0.58f)
            drawCircle(Color(0xFFB3261E), radius = 16f, center = pin)
            drawCircle(Color.White, radius = 6f, center = pin)
        }
        Text(
            text = "Zlaté Piesky",
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
                .background(Color.White.copy(alpha = 0.92f), RoundedCornerShape(8.dp))
                .padding(horizontal = 10.dp, vertical = 6.dp),
            style = MaterialTheme.typography.titleMedium,
            color = Color(0xFF084E63),
        )
        Text(
            text = "Jazero a rekreačný areál",
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
                .background(Color.White.copy(alpha = 0.92f), RoundedCornerShape(8.dp))
                .padding(horizontal = 10.dp, vertical = 6.dp),
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}
