package com.example.yussefprojectecafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.yussefprojectecafeteria.databinding.FragmentPagamentBinding
import kotlinx.coroutines.launch

class PagamentFragment : Fragment() {

    private lateinit var binding: FragmentPagamentBinding
    private lateinit var adapter: CarritoAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPagamentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = CarritoAdapter(
            onMas = {
                Carrito.agregar(it)
                refrescar()
            },
            onMenos = {
                Carrito.quitar(it)
                refrescar()
            }
        )
        binding.rvCarrito.adapter = adapter
        binding.btnPagar.setOnClickListener { pagar() }
        refrescar()
    }

    private fun refrescar() {
        val lineas = Carrito.lineas()
        adapter.actualizar(lineas)
        binding.tvVacio.isVisible = lineas.isEmpty()
        binding.btnPagar.isEnabled = lineas.isNotEmpty()
        binding.tvTotal.text = getString(R.string.total, Carrito.total())
    }

    private fun pagar() {
        val activity = requireActivity() as MenuActivity
        val contexto = activity.applicationContext
        val usuario = activity.usuario

        if (usuario == null) {
            Toast.makeText(contexto, R.string.pago_sin_sesion, Toast.LENGTH_SHORT).show()
            activity.finish()
            return
        }

        val comanda = Comanda(user = usuario, total = Carrito.total())
        Carrito.vaciar()
        refrescar()

        activity.lifecycleScope.launch {
            CafeteriaDatabase.obtener(contexto).comandaDao().insertar(comanda)
            Toast.makeText(contexto, R.string.pago_ok, Toast.LENGTH_SHORT).show()
        }
    }
}