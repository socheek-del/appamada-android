package org.appamada.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.appamada.android.ui.AppamadaApp
import org.appamada.android.ui.theme.AppamadaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppamadaTheme {
                AppamadaApp()
            }
        }
    }
}
