package Library

abstract class Material(
    val id: Int,
    val title: String,
    val basePrice: Double,
    val state: State = State.AVAILABLE
) {
    override fun toString(): String {
        return "Identificador: $id Titulo: $title Precio base: $basePrice Estado: $state"
    }
}