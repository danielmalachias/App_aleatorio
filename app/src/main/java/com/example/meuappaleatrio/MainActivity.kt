package com.example.meuappaleatrio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.meuappaleatrio.ui.theme.MeuAppAleatórioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            MeuAppAleatórioTheme {
                AppNavigation()
            }
        }
    }
}
