package cl.unab.modulo5.ui.libro

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import cl.unab.modulo5.ui.libro.LibroAdapter
import cl.unab.modulo5.ui.libro.LibroViewModel
import cl.unab.modulo5.R
import cl.unab.modulo5.data.model.Libro
import cl.unab.modulo5.databinding.FragmentLibrosBinding
import cl.unab.modulo5.ui.libro.LibroDetalleFragment
import cl.unab.modulo5.ui.main.MainActivity
import kotlinx.coroutines.launch

class LibrosFragment : Fragment() {

    private var _b: FragmentLibrosBinding? = null
    private val b get() = _b!!

    private val vm: LibroViewModel by viewModels()
    private lateinit var adapter: LibroAdapter

    companion object {
        fun newInstance() = LibrosFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _b = FragmentLibrosBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        //indicamos que onVerClick gatilla abrirDetalle del adaptador
        adapter = LibroAdapter(onVerClick = ::abrirDetalle)
        b.recycler.layoutManager = LinearLayoutManager(requireContext())
        b.recycler.adapter = adapter

        // Cuando el ViewModel Cambie, entonces da la orden de que actualize el adapter,
        // la vista de libros. El VM no actualiza la vista, solo el modelo
        vm.libros.observe(viewLifecycleOwner) { adapter.actualizar(it) }

        //Barra de Progreso
        vm.cargando.observe(viewLifecycleOwner) {
            b.progress.visibility = if (it) View.VISIBLE else View.GONE
        }

        //Barra de progreso cuando hay error
        vm.error.observe(viewLifecycleOwner) {
            b.txtError.visibility = if (it != null) View.VISIBLE else View.GONE
            b.txtError.text = it ?: ""
        }

        // Esto linea nos permite que el ciclo de vida este vivo solo mientras este fragmento este activo
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                vm.cargarLibros()
            }
        }
    }

    private fun abrirDetalle(libro: Libro) {
        val detalle = LibroDetalleFragment.Companion.newInstance(
            titulo = libro.titulo,
            categoria = libro.categoria,
            descripcion = libro.descripcion
        )
        parentFragmentManager.beginTransaction()
            .replace(
                (requireActivity() as MainActivity)
                    .findViewById<View>(R.id.main).id,
                detalle
            )
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}