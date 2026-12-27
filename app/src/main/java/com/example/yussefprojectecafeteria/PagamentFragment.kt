package com.example.yussefprojectecafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.yussefprojectecafeteria.databinding.FragmentPagamentBinding

class PagamentFragment : Fragment() {

    private lateinit var binding: FragmentPagamentBinding
    private val viewModel: PagamentViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPagamentBinding.inflate(inflater, container, false)
        binding.lifecycleOwner = viewLifecycleOwner
        binding.viewModel = viewModel
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = CarritoAdapter(
            onMas = viewModel::agregar,
            onMenos = viewModel::quitar
        )
        binding.rvCarrito.adapter = adapter
        binding.btnPagar.setOnClickListener {
            viewModel.pagar((requireActivity() as MenuActivity).usuario)
        }

        viewModel.lineas.observe(viewLifecycleOwner) { adapter.actualizar(it) }
        viewModel.estado.observe(viewLifecycleOwner) { estado ->
            if (estado != null) {
                viewModel.estadoMostrado()
                mostrarEstado(estado)
            }
        }
    }

    private fun mostrarEstado(estado: EstadoPago) {
        when (estado) {
            EstadoPago.PAGADO ->
                Toast.makeText(requireContext(), R.string.pago_ok, Toast.LENGTH_SHORT).show()

            EstadoPago.SIN_SESION -> {
                Toast.makeText(
                    requireContext(),
                    R.string.pago_sin_sesion,
                    Toast.LENGTH_SHORT
                ).show()
                requireActivity().finish()
            }
        }
    }
}