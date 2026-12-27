package com.heptapod.anamorphic

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AnamorphicHud(
    mode: Int,
    onModeChange: (Int) -> Unit,
    strength: Float,
    onStrengthChange: (Float) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "AnamorphicSuite — Mode: ${listOf("Planar", "Cylindrical", "Conical")[mode]}",
            style = MaterialTheme.typography.titleMedium
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Planar", "Cylindrical", "Conical").forEachIndexed { idx, label ->
                FilterChip(
                    selected = mode == idx,
                    onClick = { onModeChange(idx) },
                    label = { Text(label) }
                )
            }
        }
        Text(text = "Warp strength: ${"%.2f".format(strength)}")
        Slider(
            value = strength,
            onValueChange = onStrengthChange,
            valueRange = 0.5f..2.5f
        )
    }
}
