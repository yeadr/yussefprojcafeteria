package com.example.yussefprojectecafeteria

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PagamentViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio =
        ComandaRepository(CafeteriaDatabase.obtener(application).comandaDao())

    private var pagando = false

    private val _estado = MutableLiveData<EstadoPago?>()
    val estado: LiveData<EstadoPago?> = _estado

    fun pagar(usuario: String?) {
        if (usuario == null) {
            _estado.value = EstadoPago.SIN_SESION
            return
        }
        if (pagando) return
        pagando = true

        viewModelScope.launch {
            withContext(NonCancellable) {
                repositorio.insertar(Comanda(user = usuario, total = Carrito.total()))
                Carrito.vaciar()
            }
            pagando = false
            _estado.value = EstadoPago.PAGADO
        }
    }

    fun estadoMostrado() {
        _estado.value = null
    }
}