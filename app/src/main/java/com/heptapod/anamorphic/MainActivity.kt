package com.heptapod.anamorphic

import android.opengl.GLSurfaceView
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val renderer = AnamorphicRenderer(this)

        setContent {
            var mode by remember { mutableIntStateOf(0) }
            var strength by remember { mutableFloatStateOf(1.0f) }

            LaunchedEffect(mode, strength) {
                renderer.mode = mode
                renderer.strength = strength
            }

            MaterialTheme {
                Column(modifier = Modifier.fillMaxSize()) {
                    AndroidView(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        factory = { ctx ->
                            GLSurfaceView(ctx).apply {
                                setEGLContextClientVersion(3)
                                setRenderer(renderer)
                            }
                        }
                    )
                    AnamorphicHud(
                        mode = mode,
                        onModeChange = { mode = it },
                        strength = strength,
                        onStrengthChange = { strength = it }
                    )
                }
            }
        }
    }
}
