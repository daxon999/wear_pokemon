package com.dxn.wearpoke.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun PokeballBackground() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val canvasWidth = size.width
        val canvasHeight = size.height
        val radius = canvasWidth / 2

        // Top Red Half
        drawArc(
            color = Color(0xFFEF5350),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = true
        )

        // Bottom White Half
        drawArc(
            color = Color.White,
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = true
        )

        // Middle Black Line
        drawLine(
            color = Color.Black,
            start = Offset(0f, canvasHeight / 2),
            end = Offset(canvasWidth, canvasHeight / 2),
            strokeWidth = 10f
        )

        // Outer Circle (Outline)
        drawCircle(
            color = Color.Black,
            radius = radius,
            center = Offset(canvasWidth / 2, canvasHeight / 2),
            style = Stroke(width = 4f)
        )

        // Center Circle (Outer Black)
        drawCircle(
            color = Color.Black,
            radius = radius / 4,
            center = Offset(canvasWidth / 2, canvasHeight / 2)
        )

        // Center Circle (Inner White)
        drawCircle(
            color = Color.White,
            radius = radius / 6,
            center = Offset(canvasWidth / 2, canvasHeight / 2)
        )
    }
}
