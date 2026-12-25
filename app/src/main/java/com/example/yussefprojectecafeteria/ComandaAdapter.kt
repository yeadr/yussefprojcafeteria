package com.example.yussefprojectecafeteria

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.yussefprojectecafeteria.databinding.ItemComandaBinding

class ComandaAdapter(
    private val onEditar: (Comanda) -> Unit,
    private val onBorrar: (Comanda) -> Unit
) : ListAdapter<Comanda, ComandaAdapter.ComandaViewHolder>(ComandaDiff) {

    class ComandaViewHolder(val binding: ItemComandaBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun actualizar(nuevas: List<Comanda>) {
        submitList(nuevas)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComandaViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return ComandaViewHolder(ItemComandaBinding.inflate(inflater, parent, false))
    }

    override fun onBindViewHolder(holder: ComandaViewHolder, position: Int) {
        val comanda = getItem(position)
        holder.binding.comanda = comanda
        holder.binding.btnEditar.setOnClickListener { onEditar(comanda) }
        holder.binding.btnBorrar.setOnClickListener { onBorrar(comanda) }
        holder.binding.executePendingBindings()
    }

    private object ComandaDiff : DiffUtil.ItemCallback<Comanda>() {
        override fun areItemsTheSame(oldItem: Comanda, newItem: Comanda): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Comanda, newItem: Comanda): Boolean =
            oldItem == newItem
    }
}