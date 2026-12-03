package com.fwhyn.app.deandro.feature.presentation.learnnav

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import com.fwhyn.app.deandro.common.ui.config.MyTheme

class MainActivityNav : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            MyTheme {
                Column {
//                    Spacer(Modifier.height(100.dp))
                    AppNavigation()
                }
            }
        }
    }
}