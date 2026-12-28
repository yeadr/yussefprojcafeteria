package com.example.yussefprojectecafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.yussefprojectecafeteria.databinding.FragmentProductosBinding

abstract class ProductosFragment : Fragment() {

    protected abstract val viewModel: ProductosViewModel
    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentProductosBinding.inflate(inflater, container, false)
        binding.rvProductos.adapter = ProductoAdapter(viewModel.productos) { producto ->
            sharedViewModel.agregar(producto)
            Toast.makeText(
                requireContext(),
                getString(R.string.anadido, producto.nombre),
                Toast.LENGTH_SHORT
            ).show()
        }
        return binding.root
    }
}