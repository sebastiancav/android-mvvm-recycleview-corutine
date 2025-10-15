package cl.unab.modulo5.data.repository

import cl.unab.modulo5.data.model.Libro
import cl.unab.modulo5.data.remote.LibroService
import cl.unab.modulo5.data.remote.RetrofitClient

class LibroRepository(private val api: LibroService = RetrofitClient.api) {
    suspend fun obtenerLibros(): List<Libro> = api.obtenerLibros()
}