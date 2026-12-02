package com.example.caractermanager.datos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.caractermanager.datos.objetos.Spell

@Dao
interface SpellDao {
    @Query("SELECT * FROM spells ORDER BY name")
    suspend fun leerTodos(): List<Spell>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarTodos(spells: List<Spell>)
}