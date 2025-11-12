package cl.unab.modulo5

import cl.unab.modulo5.data.model.Libro
import cl.unab.modulo5.data.remote.LibroService
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LibroServiceTest {

    // -----------------------------
    // 1️⃣ TEST REAL (usa Internet)
    // -----------------------------
    private val serviceReal: LibroService by lazy {
        Retrofit.Builder()
            .baseUrl("https://mocki.io/") // API real
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(LibroService::class.java)
    }

    @Test
    fun obtenerLibros_devuelve_un_listado_con_el_primer_libro_no_vacio() = runBlocking {
        val libros: List<Libro> = serviceReal.obtenerLibros()

        Assert.assertTrue("La lista de libros debería tener elementos", libros.isNotEmpty())

        val primero = libros.first()
        Assert.assertTrue("El título no debe estar vacío", primero.titulo.isNotBlank())
        Assert.assertTrue("La categoría no debe estar vacía", primero.categoria.isNotBlank())
        Assert.assertTrue("La descripción no debe estar vacía", primero.descripcion.isNotBlank())
    }

    @Test
    fun obtenerLibros_devuelve_un_listado_con_el_ultimo_libro_no_vacio() = runBlocking {
        val libros: List<Libro> = serviceReal.obtenerLibros()

        Assert.assertTrue("La lista de libros debería tener elementos", libros.isNotEmpty())

        val primero = libros.last()
        Assert.assertTrue("El título no debe estar vacío", primero.titulo.isNotBlank())
        Assert.assertTrue("La categoría no debe estar vacía", primero.categoria.isNotBlank())
        Assert.assertTrue("La descripción no debe estar vacía", primero.descripcion.isNotBlank())
    }


















    // -----------------------------
    // 2️⃣ TEST SIMULADO (MockWebServer)
    // -----------------------------

    private lateinit var mockServer: MockWebServer
    private lateinit var serviceMock: LibroService

    @Before
    fun setup() {
        mockServer = MockWebServer()
        mockServer.start()

        // Retrofit apuntando al MockWebServer
        val retrofit = Retrofit.Builder()
            .baseUrl(mockServer.url("/")) // base URL falsa
            .client(OkHttpClient())
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        serviceMock = retrofit.create(LibroService::class.java)
    }

    @After
    fun teardown() {
        mockServer.shutdown()
    }

    // -----------------------------
    // ✅ TEST SIMULADO
    // -----------------------------
    @Test
    fun obtenerLibros_parseaCorrectamenteElJson() = runBlocking {
        // JSON de ejemplo con 2 libros
        val jsonSimulado = """
            [
              {
                "titulo": "Libro de prueba",
                "categoria": "Ficción",
                "descripcion": "Un libro de ejemplo para test"
              },
              {
                "titulo": "Segundo libro",
                "categoria": "Ciencia",
                "descripcion": "Otro ejemplo"
              }
            ]
        """.trimIndent()

        // Configura la respuesta del servidor
        mockServer.enqueue(
            MockResponse()
                .setResponseCode(200)
                .setHeader("Content-Type", "application/json")
                .setHeader("Authorization", "Bearer ...")
                .setBody(jsonSimulado)
        )

        // Llamada al servicio
        val libros: List<Libro> = serviceMock.obtenerLibros()

        // Verificaciones
        Assert.assertEquals("Debe haber exactamente 2 libros", 2, libros.size)
        Assert.assertEquals("Libro de prueba", libros[0].titulo)
        Assert.assertEquals("Ficción", libros[0].categoria)
        Assert.assertEquals("Un libro de ejemplo para test", libros[0].descripcion)

        // Verifica que Retrofit haya hecho la solicitud al endpoint correcto
        val request = mockServer.takeRequest()
        println("➡️ Petición recibida: ${request.path}")
    }

}