package com.example.caractermanager.datos.objetos

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity(tableName = "spells")
@Serializable
data class Spell(
    val description: String,
    val level: Int,
    @PrimaryKey val name: String,
    val range: String,
    val school: School
)

@Serializable
data class ListaSpell(
    val index: String,
    val level: Int,
    val name: String,
    val url: String
)

@Serializable
data class SpellsResposta(
    val count: Int,
    val results: List<ListaSpell>
)

@Serializable
class School(
    val name: String
)