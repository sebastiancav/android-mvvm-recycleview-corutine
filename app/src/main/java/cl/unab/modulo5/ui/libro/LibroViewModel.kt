package cl.unab.modulo5.ui.libro

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.unab.modulo5.data.repository.LibroRepository
import cl.unab.modulo5.data.model.Libro
import cl.unab.modulo5.data.remote.LibroService
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LibroViewModel(
    private val repo: LibroRepository = LibroRepository()
) : ViewModel() {

    private val _libros = MutableLiveData<List<Libro>>()
    val libros: LiveData<List<Libro>> = _libros

    private val _cargando = MutableLiveData(false)
    val cargando: LiveData<Boolean> = _cargando

    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    fun cargarLibros() {
        if (_libros.value?.isNotEmpty() == true) return
        _cargando.value = true
        viewModelScope.launch {
            try {
                _libros.value = repo.obtenerLibros()
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _cargando.value = false
            }

        }
    }
}