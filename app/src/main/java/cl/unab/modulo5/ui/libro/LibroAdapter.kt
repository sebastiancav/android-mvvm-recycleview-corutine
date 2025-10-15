package cl.unab.modulo5.ui.libro

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import cl.unab.modulo5.data.model.Libro
import cl.unab.modulo5.databinding.LibroItemBinding

class LibroAdapter(
    private val items: MutableList<Libro> = mutableListOf(),
    private val onVerClick: (Libro) -> Unit
) : RecyclerView.Adapter<LibroAdapter.VH>() {

    class VH(val b: LibroItemBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = LibroItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val libro = items[position]
        holder.b.txtTitulo.text = libro.titulo
        holder.b.txtCategoria.text = libro.categoria
        holder.b.btnVer.setOnClickListener { onVerClick(libro) }
    }

    override fun getItemCount(): Int = items.size

    fun actualizar(lista: List<Libro>) {
        items.clear()
        items.addAll(lista)
        notifyDataSetChanged()
    }
}