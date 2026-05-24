@Composable
fun PantallaProductes(viewModel: ProductesViewModel) {
    val scope = rememberCoroutineScope()
    var productes by remember { mutableStateOf<List<Producte>>(emptyList()) }

    LaunchedEffect(Unit) {
        productes = viewModel.carregarProductes()
    }

    Column {
        Text("Llista de productes:")
        productes.forEach {
            Text("${it.nom} - ${it.preu}€ - Stock: ${it.stock}")
        }
    }
}
