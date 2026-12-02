package com.example.caractermanager.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.caractermanager.datos.ApiService
import com.example.caractermanager.datos.objetos.Spell
import kotlinx.coroutines.launch

class SpellsViewModel : ViewModel() {
    private val api = ApiService.create()
    private var iniciat = false

    var spells by mutableStateOf(emptyList<Spell>())
        private set
    var carregant by mutableStateOf(true)
        private set
    var missatgeError by mutableStateOf<String?>(null)
        private set
    var listaSpellsAbierta by mutableStateOf(false)
        private set
    var spellsPersonaje = mutableStateListOf<Spell>()
        private set

    fun iniciar() {
        if (iniciat) return
        iniciat = true
        carregarSpells()
    }

    fun carregarSpells() {
        viewModelScope.launch {
            carregant = true
            missatgeError = null

            try {
                val lista = api.getSpells().results
                val resultado = mutableListOf<Spell>()

                for (item in lista) {
                    resultado.add(api.getSpell(item.index))
                }
                spells = resultado
            } catch (e: Exception) {
                missatgeError = "No se han podido cargar los hechizos."
            } finally {
                carregant = false
            }
        }
    }

    fun abrirLista() {
        listaSpellsAbierta = true
    }
    fun cerrarLista() {
        listaSpellsAbierta = false
    }

    fun anadirSpell(spell: Spell) {
        spellsPersonaje += spell
    }
}