package com.example.caractermanager.datos.objetos

import kotlinx.serialization.Serializable

@Serializable
data class Spell(
    val description: String,
    val level: Int,
    val name: String,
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