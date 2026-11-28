package com.example.caractermanager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaPersonajes(modifier: Modifier = Modifier) {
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
        FichaPersona(modifier)
    }
}

@Composable
fun FichaPersona(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .background(color = Color.LightGray)
            .padding(8.dp)
    ) {
        Column {
            Row {
                //EXTRAS
                Column(
                    modifier = modifier
                        .weight(3f)
                        .padding(start = 8.dp),
                ) {
                    Text("NOMBRE")
                    Row {
                        Text("Clase: CLASE")
                    }
                    Row {
                        Text("Lvl: LVL", modifier = Modifier.weight(1f))
                        Text("HP: HP", modifier = Modifier.weight(1f))
                        Text("AC: AC", modifier = Modifier.weight(1f))
                    }
                }

                //RESERVO ESTE HUECO PARA FUTURA FOTO
                Box(
                    Modifier
                        .weight(1f)
                        .size(100.dp)
                        .background(color = Color.DarkGray)
                ) {}
            }

            //STATS
            Row() {
                Column() {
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
                        listOf("12", "12", "12", "12", "12", "12").forEach {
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
                }
            }
        }
    }
}
