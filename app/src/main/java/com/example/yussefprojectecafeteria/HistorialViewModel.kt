package com.example.yussefprojectecafeteria

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class HistorialViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio =
        ComandaRepository(CafeteriaDatabase.obtener(application).comandaDao())

    fun comandas(usuario: String): LiveData<List<Comanda>> =
        repositorio.deUsuario(usuario).asLiveData()

    fun actualizarTotal(comanda: Comanda, texto: String): Boolean {
        val total = texto.replace(',', '.').toDoubleOrNull() ?: return false
        viewModelScope.launch { repositorio.actualizar(comanda.copy(total = total)) }
        return true
    }

    fun borrar(comanda: Comanda) {
        viewModelScope.launch { repositorio.borrar(comanda) }
    }
}