/**
 * Repository que obté dades des d'una API REST.
 */
class ApiRepository(
    private val endpoint: String = "http://localhost:3000/productes"
) : Repository<Producte> {

    /**
     * Fa una petició GET i retorna la llista de productes.
     */
    override suspend fun findAll(): List<Producte> = withContext(Dispatchers.IO) {
        val url = URL(endpoint)
        val conn = url.openConnection() as HttpURLConnection
        conn.requestMethod = "GET"

        val response = conn.inputStream.bufferedReader().readText()
        Json.decodeFromString(response)
    }
}
