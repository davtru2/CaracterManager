package com.example.caractermanager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.caractermanager.R
import com.example.caractermanager.datos.objetos.Spell

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaSpells(
    spellsViewModel: SpellsViewModel, modifier: Modifier = Modifier, onAnadir: (Spell) -> Unit
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        TopAppBar(
            navigationIcon = {
                IconButton(onClick = { spellsViewModel.cerrarLista() }) {
                    Icon(
                        painter = painterResource(R.drawable.outline_arrow_back_24),
                        contentDescription = "Volver"
                    )
                }
            },
            title = { Text("Spells") },
            modifier = modifier.border(2.dp, Color.Black),
            windowInsets = WindowInsets(0.dp),
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Red,
                titleContentColor = Color.White,
            )
        )
        if (spellsViewModel.carregant) {
            Text("Cargando hechizos...")
        } else if (spellsViewModel.missatgeError != null) {
            Text(spellsViewModel.missatgeError ?: "")
        } else {
            LazyColumn {
                items(spellsViewModel.spells) { spell ->
                    BoxSpellLista(spell, onAnadir = { onAnadir(spell) })
                }
            }
        }
    }
}

@Composable
fun BoxSpellLista(spell: Spell, onAnadir: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(Color.LightGray, RoundedCornerShape(16.dp))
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
            Button(onClick = onAnadir) { Text("Añadir") }
        }
    }
}

