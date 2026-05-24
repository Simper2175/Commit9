/**
 * ViewModel que gestiona la lògica dels productes.
 */
class ProductesViewModel(
    private val repository: Repository<Producte>
) {

    /**
     * Carrega els productes des del Repository.
     */
    suspend fun carregarProductes(): List<Producte> {
        return repository.findAll()
    }
}
