package com.example.caractermanager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.caractermanager.R
import com.example.caractermanager.datos.objetos.Spell

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetallePersonaje(modifier: Modifier = Modifier) {

    val spellViewModel: SpellsViewModel = viewModel()
    val configuracionViewModel: SettingViewModel = viewModel()

    LaunchedEffect(spellViewModel) {
        spellViewModel.iniciar()
    }

    val temaOscuro = when (configuracionViewModel.tema) {
        "CLARO" -> false
        "OSCURO" -> true
        else -> isSystemInDarkTheme()
    }
    val colors = if (temaOscuro) darkColorScheme() else lightColorScheme()

    var vidaMax by remember { mutableIntStateOf(20) }
    var vidaActual by remember { mutableIntStateOf(20) }
    var vidaExtra by remember { mutableIntStateOf(0) }

    val pantallaAncha = LocalConfiguration.current.screenWidthDp >= 600

    MaterialTheme(colorScheme = colors) {
        Surface(color = MaterialTheme.colorScheme.background) {

            if (configuracionViewModel.configuracionAbierta) {
                ConfiguracionScreen(configuracionViewModel)
            } else if (!pantallaAncha && spellViewModel.listaSpellsAbierta) {
                ListaSpells(
                    spellViewModel,
                    modifier,
                    onAnadir = { spell -> spellViewModel.anadirSpell(spell) })
            } else {
                val borde = MaterialTheme.colorScheme.onBackground

                Row(Modifier.fillMaxSize()) {
                    Column(
                        modifier = modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState())
                            .padding(8.dp)
                    ) {
                        CenterAlignedTopAppBar(
                            title = { Text("NOMBRE") },
                            modifier = modifier.border(2.dp, borde),
                            windowInsets = WindowInsets(0.dp),
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = Color.Red,
                                titleContentColor = Color.White,
                            )
                        )

                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .background(Color.DarkGray)
                        )

                        Row(
                            Modifier
                                .padding(8.dp)
                                .border(2.dp, borde)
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
                                            .border(2.dp, borde)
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
                                            .border(2.dp, borde)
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
                                            .border(2.dp, borde)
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
                                            .border(2.dp, borde)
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
                                            .border(2.dp, borde)
                                            .padding(8.dp)
                                    )
                                }
                            }
                        }

                        Column(
                            Modifier
                                .padding(top = 8.dp)
                                .border(2.dp, borde)
                        ) {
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

                        Row {
                            Text(
                                "Spells",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp)
                                    .weight(2f),
                                textAlign = TextAlign.Center
                            )
                            Button(
                                onClick = { spellViewModel.abrirLista() },
                                modifier = Modifier.weight(1f)
                            ) { Text("+") }
                        }
                        if (spellViewModel.spellsPersonaje.isEmpty()) {
                            Text(
                                "No tienes hechizos",
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center
                            )
                        } else {
                            spellViewModel.spellsPersonaje.forEach { spell ->
                                BoxSpell(spell)
                            }
                        }

//                    Text(
//                        "Equipment",
//                        fontSize = 20.sp,
//                        fontWeight = FontWeight.Bold,
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(8.dp),
//                        textAlign = TextAlign.Center
//                    )
//
//                    Text(
//                        "Inventory",
//                        fontSize = 20.sp,
//                        fontWeight = FontWeight.Bold,
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(8.dp),
//                        textAlign = TextAlign.Center
//                    )
//
//                    Text(
//                        "Proficiencies",
//                        fontSize = 20.sp,
//                        fontWeight = FontWeight.Bold,
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(8.dp),
//                        textAlign = TextAlign.Center
//                    )

                        FloatingActionButton(onClick = { configuracionViewModel.abrirConfiguracion() }) {
                            Icon(
                                painter = painterResource(R.drawable.settings),
                                contentDescription = "Configuracion"
                            )
                        }
                    }

                    if (pantallaAncha) {
                        VerticalDivider()
                        Box(Modifier.weight(1.5f).fillMaxHeight()) {
                            if (spellViewModel.listaSpellsAbierta) {
                                ListaSpells(
                                    spellViewModel,
                                    modifier,
                                    onAnadir = { spell -> spellViewModel.anadirSpell(spell) })
                            } else {
                                Card(Modifier.fillMaxSize()) {
                                    Box(
                                        Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            "Pulsa + en Spells para añadir hechizos",
                                            style = MaterialTheme.typography.titleLarge
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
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

@Composable
fun BoxSpell(spell: Spell) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp))
            .padding(12.dp)
    ) {
        Column() {
            Row {
                Text(spell.name, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text(
                    "Lvl: ${spell.level}",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
            }
            Row {
                Text(
                    "School: ${spell.school.name}",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    "Range: ${spell.range}",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
            }
            Text(spell.description, maxLines = 3, overflow = TextOverflow.Ellipsis)
        }
    }
}