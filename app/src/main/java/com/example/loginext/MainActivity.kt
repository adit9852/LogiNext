package com.example.loginext

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.loginext.ui.navigation.AppNavigation
import com.example.loginext.ui.theme.LogiNextTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LogiNextTheme {
                AppNavigation()
            }
        }
    }
}