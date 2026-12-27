package com.example.yussefprojectecafeteria

import kotlinx.coroutines.flow.Flow

class ComandaRepository(private val dao: ComandaDao) {

    fun deUsuario(user: String): Flow<List<Comanda>> = dao.deUsuario(user)

    suspend fun insertar(comanda: Comanda) = dao.insertar(comanda)

    suspend fun actualizar(comanda: Comanda) = dao.actualizar(comanda)

    suspend fun borrar(comanda: Comanda) = dao.borrar(comanda)
}