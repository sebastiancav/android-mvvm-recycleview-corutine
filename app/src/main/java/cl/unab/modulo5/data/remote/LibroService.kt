package cl.unab.modulo5.data.remote

import cl.unab.modulo5.data.model.Libro
import retrofit2.http.GET

interface LibroService {
    @GET("https://mocki.io/v1/bbe19e0d-640f-4b04-a202-f36208c81228")
    suspend fun obtenerLibros(): List<Libro>
}