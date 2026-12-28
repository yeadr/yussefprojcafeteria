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
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import com.example.yussefprojectecafeteria.databinding.FragmentHistorialBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class HistorialFragment : Fragment() {

    private lateinit var binding: FragmentHistorialBinding
    private val viewModel: HistorialViewModel by viewModels()
    private val sharedViewModel: SharedViewModel by activityViewModels()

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

        val usuario = sharedViewModel.usuario
        if (usuario == null) {
            binding.tvMensaje.setText(R.string.historial_sin_sesion)
            binding.tvMensaje.isVisible = true
            return
        }

        val adapter = ComandaAdapter(onEditar = ::editar, onBorrar = ::borrar)
        binding.rvComandas.adapter = adapter
        binding.tvMensaje.setText(R.string.historial_vacio)

        viewModel.comandas(usuario).observe(viewLifecycleOwner) { comandas ->
            adapter.actualizar(comandas)
            binding.tvMensaje.isVisible = comandas.isEmpty()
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
                if (!viewModel.actualizarTotal(comanda, campo.text.toString())) {
                    Toast.makeText(
                        requireContext(),
                        R.string.precio_no_valido,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .show()
    }

    private fun borrar(comanda: Comanda) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.borrar_pedido)
            .setNegativeButton(R.string.cancelar, null)
            .setPositiveButton(R.string.borrar) { _, _ ->
                viewModel.borrar(comanda)
            }
            .show()
    }
}