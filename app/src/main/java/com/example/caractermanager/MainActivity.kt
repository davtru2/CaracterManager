package com.example.caractermanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.caractermanager.ui.DetallePersonaje
import com.example.caractermanager.ui.ListaPersonajes
import com.example.caractermanager.ui.theme.CaracterManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CaracterManagerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    ListaPersonajes(
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    DetallePersonaje(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}