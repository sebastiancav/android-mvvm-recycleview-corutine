package cl.unab.modulo5.data.remote

import cl.unab.modulo5.data.remote.LibroService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://mocki.io/v1/bbe19e0d-640f-4b04-a202-f36208c81228/"

    val api: LibroService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(LibroService::class.java)
    }
}