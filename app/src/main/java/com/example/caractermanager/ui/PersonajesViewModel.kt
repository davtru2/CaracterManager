package com.example.caractermanager.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.caractermanager.datos.Personaje

class PersonajesViewModel : ViewModel() {
    val personajes = mutableStateListOf<Personaje>()

    var creando by mutableStateOf(false)
        private set
    var seleccionado by mutableStateOf<Personaje?>(null)
        private set

    fun abrirCrear() {
        creando = true
    }

    fun seleccionar(personaje: Personaje) {
        seleccionado = personaje
    }

    fun volver() {
        creando = false
        seleccionado = null
    }

    fun crear(nombre: String, clase: String, nivel: Int, vidaMax: Int, ac: Int, stats: List<Int>) {
        personajes += Personaje(
            nombre = nombre,
            clase = clase,
            nivel = nivel,
            vidaMax = vidaMax,
            vidaActual = vidaMax,
            vidaExtra = 0,
            ac = ac,
            stats = stats,
            skills = emptyList(),
            spells = emptyList(),
        )
        creando = false
    }
}