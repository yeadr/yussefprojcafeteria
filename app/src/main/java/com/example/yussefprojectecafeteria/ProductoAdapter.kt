package com.example.yussefprojectecafeteria

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.yussefprojectecafeteria.databinding.ItemProductoBinding

class ProductoAdapter(
    private val productos: List<Producto>,
    private val onAnadir: (Producto) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {

    class ProductoViewHolder(val binding: ItemProductoBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return ProductoViewHolder(ItemProductoBinding.inflate(inflater, parent, false))
    }

    override fun getItemCount(): Int = productos.size

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = productos[position]
        holder.binding.producto = producto
        holder.binding.btnAnadir.setOnClickListener { onAnadir(producto) }
        holder.binding.executePendingBindings()
    }
}