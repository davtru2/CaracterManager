package com.example.caractermanager.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CrearPersonaje(
    viewModel: PersonajesViewModel, modifier: Modifier = Modifier
) {
    var nombre by remember { mutableStateOf("") }
    var clase by remember { mutableStateOf("") }
    var nivel by remember { mutableStateOf("1") }
    var vida by remember { mutableStateOf("10") }
    var ac by remember { mutableStateOf("10") }

    Column(modifier.padding(16.dp)) {
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = clase,
            onValueChange = { clase = it },
            label = { Text("Clase") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = nivel,
            onValueChange = { nivel = it },
            label = { Text("Nivel") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = vida,
            onValueChange = { vida = it },
            label = { Text("Vida máxima") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = ac,
            onValueChange = { ac = it },
            label = { Text("AC") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                viewModel.crear(
                    nombre,
                    clase,
                    nivel.toIntOrNull() ?: 1,
                    vida.toIntOrNull() ?: 10,
                    ac.toIntOrNull() ?: 10
                )
                nombre = ""
                clase = ""
                nivel = "1"
                vida = "10"
                ac = "10"
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) { Text("Crear") }
    }
}