package Library

class Book(
    id: Int,
    title: String,
    basePrice: Double,
    val numberOfPages: Int,
    val author: String,
    state: State = State.AVAILABLE
): Material(id = id, title = title, basePrice = basePrice, state = state), Salable {

    override fun toString(): String {
        return "Identificador: $id Titulo: $title Precio base: $basePrice Numero de páginas: $numberOfPages Autor: $author Estado: $state"
    }

    override fun calculateSellingPrice(): Double {
        return basePrice
    }
}