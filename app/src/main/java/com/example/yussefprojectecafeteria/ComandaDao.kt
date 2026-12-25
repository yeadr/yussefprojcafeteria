package com.example.yussefprojectecafeteria

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ComandaDao {

    @Insert
    suspend fun insertar(comanda: Comanda)

    @Update
    suspend fun actualizar(comanda: Comanda)

    @Delete
    suspend fun borrar(comanda: Comanda)

    @Query("SELECT * FROM comandas WHERE user = :user ORDER BY id DESC")
    fun deUsuario(user: String): Flow<List<Comanda>>
}