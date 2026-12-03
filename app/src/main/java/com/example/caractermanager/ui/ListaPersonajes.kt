package com.example.caractermanager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.caractermanager.datos.Personaje

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaPersonajes(modifier: Modifier = Modifier) {
    val viewModel: PersonajesViewModel = viewModel()
    val seleccionado = viewModel.seleccionado

    if (viewModel.creando) {
        CrearPersonaje(viewModel, modifier)
    } else if (seleccionado != null) {
        DetallePersonaje(seleccionado, modifier)
    } else {
        Column(modifier = modifier) {
            CenterAlignedTopAppBar(
                title = { Text("Lista de personajes") },
                modifier = modifier.border(2.dp, Color.Black),
                windowInsets = WindowInsets(0.dp),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Red,
                    titleContentColor = Color.White,
                )
            )

            Button(
                onClick = { viewModel.abrirCrear() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) { Text("Crear personaje") }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(viewModel.personajes) { personaje ->
                    FichaPersona(
                        personaje,
                        Modifier.clickable { viewModel.seleccionar(personaje) }
                    )
                }
            }
        }
    }
}

@Composable
fun FichaPersona(personaje: Personaje, modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .background(color = Color.LightGray)
            .padding(8.dp)
    ) {
        Column {
            Row {
                Column(
                    modifier = Modifier
                        .weight(3f)
                        .padding(start = 8.dp),
                ) {
                    Text(personaje.nombre)
                    Row {
                        Text("Clase: ${personaje.clase}")
                    }
                    Row {
                        Text("Lvl: ${personaje.nivel}", modifier = Modifier.weight(1f))
                        Text(
                            "HP: ${personaje.vidaActual}/${personaje.vidaMax}",
                            modifier = Modifier.weight(1f)
                        )
                        Text("AC: ${personaje.ac}", modifier = Modifier.weight(1f))
                    }
                }

                Box(
                    Modifier
                        .weight(1f)
                        .size(100.dp)
                        .background(color = Color.DarkGray)
                ) {}
            }

            Row {
                Column {
                    Row {
                        listOf("STR", "DEX", "CON", "INT", "WIS", "CHA").forEach {
                            Text(
                                text = it,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .weight(1f)
                                    .border(1.dp, Color.Black)
                                    .padding(8.dp)
                            )
                        }
                    }

                    Row {
                        personaje.stats.forEach {
                            Text(
                                text = it.toString(),
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .weight(1f)
                                    .border(1.dp, Color.Black)
                                    .padding(8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
