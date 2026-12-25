package com.example.yussefprojectecafeteria

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.yussefprojectecafeteria.databinding.ItemCarritoBinding

class CarritoAdapter(
    private val onMas: (Producto) -> Unit,
    private val onMenos: (Producto) -> Unit
) : ListAdapter<LineaCarrito, CarritoAdapter.CarritoViewHolder>(LineaDiff) {

    class CarritoViewHolder(val binding: ItemCarritoBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun actualizar(nuevas: List<LineaCarrito>) {
        submitList(nuevas)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarritoViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return CarritoViewHolder(ItemCarritoBinding.inflate(inflater, parent, false))
    }

    override fun onBindViewHolder(holder: CarritoViewHolder, position: Int) {
        val linea = getItem(position)
        holder.binding.linea = linea
        holder.binding.btnMas.setOnClickListener { onMas(linea.producto) }
        holder.binding.btnMenos.setOnClickListener { onMenos(linea.producto) }
        holder.binding.executePendingBindings()
    }

    private object LineaDiff : DiffUtil.ItemCallback<LineaCarrito>() {
        override fun areItemsTheSame(oldItem: LineaCarrito, newItem: LineaCarrito): Boolean =
            oldItem.producto == newItem.producto

        override fun areContentsTheSame(oldItem: LineaCarrito, newItem: LineaCarrito): Boolean =
            oldItem == newItem
    }
}