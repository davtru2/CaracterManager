package com.example.caractermanager.datos

import androidx.room.RoomDatabase
import androidx.room3.Database

@Database(entities = [Personaje::class], version = 1)
abstract class PersonajesDatabase : RoomDatabase() {
    abstract fun personajeDao(): PersonajeDao
    abstract fun spellDao(): SpellDao
}