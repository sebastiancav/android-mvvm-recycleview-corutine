package cl.unab.modulo5.ui.libro

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import cl.unab.modulo5.databinding.FragmentLibroDetalleBinding

class LibroDetalleFragment : Fragment() {

    private var _b: FragmentLibroDetalleBinding? = null
    private val b get() = _b!!

    companion object {
        private const val ARG_TITULO = "arg_titulo"
        private const val ARG_CATEGORIA = "arg_categoria"
        private const val ARG_DESCRIPCION = "arg_descripcion"

        fun newInstance(titulo: String, categoria: String, descripcion: String) =
            LibroDetalleFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITULO, titulo)
                    putString(ARG_CATEGORIA, categoria)
                    putString(ARG_DESCRIPCION, descripcion)
                }
            }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _b = FragmentLibroDetalleBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val titulo = arguments?.getString(ARG_TITULO).orEmpty()
        val categoria = arguments?.getString(ARG_CATEGORIA).orEmpty()
        val descripcion = arguments?.getString(ARG_DESCRIPCION).orEmpty()

        b.txtTitulo.text = titulo
        b.txtCategoria.text = categoria
        b.txtDescripcion.text = descripcion

        b.btnVolver.setOnClickListener { requireActivity().onBackPressedDispatcher.onBackPressed() }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}