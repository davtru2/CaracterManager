package com.example.caractermanager.datos

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.example.caractermanager.datos.objetos.Spell
import kotlinx.serialization.Serializable

@Entity(tableName = "personajes")
@Serializable
data class Personaje(
    @PrimaryKey val nombre: String,
    val clase: String,
    val nivel: Int,

    val vidaMax: Int,
    val vidaActual: Int,
    val vidaExtra: Int,
    val ac: Int,

    val initiative: Int = 0,
    val speed: Int = 30,

    val stats: List<Int>,
    val skills: List<String>,
    val spells: List<Spell>,
    val equipment: List<String>,
    val inventory: List<String>,
    val proficiencies: List<String>
)