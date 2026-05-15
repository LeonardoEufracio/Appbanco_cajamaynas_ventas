package com.example.appbanco_cajamaynas_ventas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.appbanco_cajamaynas_ventas.navigation.NavGraph
import com.example.appbanco_cajamaynas_ventas.ui.theme.Appbanco_cajamaynas_ventasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Appbanco_cajamaynas_ventasTheme {
                NavGraph()
            }
        }
    }
}