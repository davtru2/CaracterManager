package com.example.caractermanager.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.caractermanager.datos.ApiService
import com.example.caractermanager.datos.PersonajesDatabase
import com.example.caractermanager.datos.objetos.Spell
import kotlinx.coroutines.launch
import kotlin.jvm.java

class SpellsViewModel(application: Application) : AndroidViewModel(application) {
    private val api = ApiService.create()
    private val spellDao = Room.databaseBuilder(
        application,
        PersonajesDatabase::class.java,
        "personajes.db"
    ).build().spellDao()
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
        carregarSpellsGuardados()
    }

    private fun carregarSpellsGuardados() {
        viewModelScope.launch {
            carregant = true
            missatgeError = null

            try {
                spells = spellDao.leerTodos()
            } catch (e: Exception) {
                missatgeError = "No se han podido leer los hechizos guardados."
            } finally {
                carregant = false
            }

            if (spells.isEmpty()) carregarSpells()
        }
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