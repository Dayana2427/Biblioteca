package Library

fun main() {
    val manager = LibraryManager()

    val book1 = Book(1, "Kotlin POO", 40.0, 300, "Daya")
    val movie1 = Movie(2, "El Gran Reto", 15.0, 95, "L. Gómez")

    manager.addMaterial(book1)
    manager.addMaterial(movie1)

    // Llamadas al método
    manager.showSpecialDetails(book1)
    manager.showSpecialDetails(movie1)

    // ... (Llamada a manager.saveInventory() si deseas)
}