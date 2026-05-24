/**
 * Interfície genèrica per a l'accés a dades.
 */
interface Repository<T> {
    /**
     * Retorna tots els elements disponibles.
     */
    suspend fun findAll(): List<T>
}
