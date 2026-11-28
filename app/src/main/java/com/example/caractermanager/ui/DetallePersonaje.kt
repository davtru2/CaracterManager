package com.example.caractermanager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetallePersonaje(modifier: Modifier = Modifier) {
    var vidaMax by remember { mutableIntStateOf(20) }
    var vidaActual by remember { mutableIntStateOf(20) }
    var vidaExtra by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(8.dp)
    ) {
        CenterAlignedTopAppBar(
            title = { Text("NOMBRE") },
            modifier = modifier.border(2.dp, Color.Black),
            windowInsets = WindowInsets(0.dp),
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Red,
                titleContentColor = Color.White,
            )
        )

        //FOTO
        Box(
            Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Color.DarkGray)
        )

        //BARRA DE VIDA
        Row(
            Modifier
                .padding(8.dp)
                .border(2.dp, Color.Black)
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.weight(2f)) {
                Text(
                    if (vidaExtra == 0) {
                        "$vidaActual/$vidaMax"
                    } else {
                        "$vidaActual/$vidaMax + $vidaExtra"
                    },
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    textAlign = TextAlign.Center
                )
            }
            Button(
                onClick = {
                    if (vidaActual == vidaMax) {
                        vidaExtra++
                    } else {
                        vidaActual++
                    }
                }, Modifier.weight(1f), colors = ButtonColors(
                    containerColor = Color(0xFF2E7D32),
                    contentColor = Color.White,
                    disabledContainerColor = Color.Gray,
                    disabledContentColor = Color.Gray
                )
            ) { Text("+") }
            Button(
                onClick = {
                    if (vidaExtra > 0) {
                        vidaExtra--
                    } else {
                        vidaActual--
                    }
                }, Modifier.weight(1f), colors = ButtonColors(
                    containerColor = Color(0xFFC62828),
                    contentColor = Color.White,
                    disabledContainerColor = Color.Gray,
                    disabledContentColor = Color.Gray
                )
            ) { Text("-") }
        }

        //STATS
        Column {
            Text(
                "Stats",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                textAlign = TextAlign.Center
            )

            Row {
                listOf("AC", "INICIATIVE", "SPEED").forEach {
                    Text(
                        text = it,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .weight(1f)
                            .border(2.dp, Color.Black)
                            .padding(8.dp)
                    )
                }
            }
            Row {
                listOf("12", "-1", "30").forEach {
                    Text(
                        text = it,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .weight(1f)
                            .border(2.dp, Color.Black)
                            .padding(8.dp)
                    )
                }
            }

            Row(Modifier.padding(8.dp)) {}

            Row {
                listOf("STR", "DEX", "CON", "INT", "WIS", "CHA").forEach {
                    Text(
                        text = it,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .weight(1f)
                            .border(2.dp, Color.Black)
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
                            .border(2.dp, Color.Black)
                            .padding(8.dp)
                    )
                }
            }
            Row {
                listOf("1", "1", "1", "1", "1", "1").forEach {
                    Text(
                        text = it,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .weight(1f)
                            .border(2.dp, Color.Black)
                            .padding(8.dp)
                    )
                }
            }
        }

        //SKILLS
        Column(Modifier.padding(top = 8.dp).border(2.dp, Color.Black)) {
            Text(
                "Skills",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                textAlign = TextAlign.Center
            )
            Row() {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = "Strength",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(8.dp)
                    )
                    SubSkills("+2", "Athletics")

                    Text(
                        text = "Dexterity",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(8.dp)
                    )
                    SubSkills("+2", "Acrobatics")
                    SubSkills("+2", "Sleight of Hand")
                    SubSkills("+2", "Stealth")

                    Text(
                        text = "Charisma",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(8.dp)
                    )
                    SubSkills("+2", "Deception")
                    SubSkills("+2", "Intimidation")
                    SubSkills("+2", "Performance")
                    SubSkills("+2", "Persuasion")
                }
                Column(Modifier.weight(1f)) {
                    Text(
                        text = "Intelligence",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(8.dp)
                    )
                    SubSkills("+2", "Arcana")
                    SubSkills("+2", "History")
                    SubSkills("+2", "Investigation")
                    SubSkills("+2", "Nature")
                    SubSkills("+2", "Religion")

                    Text(
                        text = "Wisdom",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(8.dp)
                    )
                    SubSkills("+2", "Animal Handling")
                    SubSkills("+2", "Insight")
                    SubSkills("+2", "Medicine")
                    SubSkills("+2", "Perception")
                    SubSkills("+2", "Survival")
                }
            }
        }

        //HECHIZOS
        Text(
            "Spells",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            textAlign = TextAlign.Center
        )

        //EQUIPAMIENTO
        Text(
            "Equipment",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            textAlign = TextAlign.Center
        )

        //INVENTARIO GENERAL
        Text(
            "Inventory",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            textAlign = TextAlign.Center
        )

        //PROFICIENCIES
        Text(
            "Proficiencies",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun SubSkills(valor: String, nombre: String) {
    Row {
        Text(
            text = valor, fontSize = 18.sp, modifier = Modifier.weight(1f)
        )
        Text(
            text = nombre, fontSize = 18.sp, modifier = Modifier.weight(5f)
        )
    }
}