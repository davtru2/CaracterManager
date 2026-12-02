package com.example.caractermanager.datos

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query

@Dao
interface PersonajeDao {
    @Query("SELECT * FROM personajes ORDER BY nombre")
    suspend fun leerTodos(): List<Personaje>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardar(personaje: Personaje)

}