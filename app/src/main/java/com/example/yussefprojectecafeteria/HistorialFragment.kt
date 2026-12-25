package com.example.yussefprojectecafeteria

import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.yussefprojectecafeteria.databinding.FragmentHistorialBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class HistorialFragment : Fragment() {

    private lateinit var binding: FragmentHistorialBinding
    private lateinit var dao: ComandaDao

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHistorialBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dao = CafeteriaDatabase.obtener(requireContext()).comandaDao()

        val usuario = (requireActivity() as MenuActivity).usuario
        if (usuario == null) {
            binding.tvMensaje.setText(R.string.historial_sin_sesion)
            binding.tvMensaje.isVisible = true
            return
        }

        val adapter = ComandaAdapter(onEditar = ::editar, onBorrar = ::borrar)
        binding.rvComandas.adapter = adapter
        binding.tvMensaje.setText(R.string.historial_vacio)

        viewLifecycleOwner.lifecycleScope.launch {
            dao.deUsuario(usuario).collect { comandas ->
                adapter.actualizar(comandas)
                binding.tvMensaje.isVisible = comandas.isEmpty()
            }
        }
    }

    private fun editar(comanda: Comanda) {
        val campo = EditText(requireContext()).apply {
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
            setText(comanda.total.toString())
        }

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.editar_precio)
            .setView(campo)
            .setNegativeButton(R.string.cancelar, null)
            .setPositiveButton(R.string.guardar) { _, _ ->
                val total = campo.text.toString().replace(',', '.').toDoubleOrNull()
                if (total == null) {
                    Toast.makeText(
                        requireContext(),
                        R.string.precio_no_valido,
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    lifecycleScope.launch { dao.actualizar(comanda.copy(total = total)) }
                }
            }
            .show()
    }

    private fun borrar(comanda: Comanda) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.borrar_pedido)
            .setNegativeButton(R.string.cancelar, null)
            .setPositiveButton(R.string.borrar) { _, _ ->
                lifecycleScope.launch { dao.borrar(comanda) }
            }
            .show()
    }
}