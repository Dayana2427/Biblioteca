package Library

class Movie(
    id: Int,
    title: String,
    basePrice: Double,
    val durationInMinutes: Int,
    val director: String,
    state: State = State.AVAILABLE
): Material(id = id, title = title, basePrice = basePrice, state = state), AvailableForRent, Salable {

    override fun toString(): String {
        return "Identificador: $id Titulo: $title Precio base: $basePrice Duración en minutos: $durationInMinutes Director: $director Estado: $state"
    }

    override fun calculateRentalPrice(days: Int): Double {
        return basePrice * days
    }

    override fun calculateSellingPrice(): Double {
        return basePrice
    }
}