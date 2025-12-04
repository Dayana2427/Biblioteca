package Library

import java.io.File

class LibraryManager {

    private val inventory: MutableList<Material> = mutableListOf()

    fun addMaterial(material: Material) {
        inventory.add(material)
    }

    fun searchMaterialById(id: Int): Material? {
        for (material in inventory) {
            if (material.id == id) {
                return material
            }
        }
        return null
    }

    fun showSpecialDetails(material: Material) {
        if (material is Book) {
            println("Es un libro del autor ${material.author}")
        } else if (material is Movie) {
            println("Es una película dirigida por  ${material.director}")
        }
    }
    fun saveInventory() {
        val fileName = File("inventory.txt")
        val lines = mutableListOf<String>()

        for (material in inventory) {
            val line: String = if (material is Book) {
                "BOOK,${material.id},${material.title},${material.basePrice},${material.author},${material.numberOfPages},${material.state}"
            } else if (material is Movie) {
                // Serialización de la Película. Usamos is para acceder a propiedades de Movie.
                "MOVIE,${material.id},${material.title},${material.basePrice},${material.director},${material.durationInMinutes},${material.state}"
            } else {
                continue
            }
            lines.add(line)
        }

        try {
            fileName.writeText(lines.joinToString("\n"))
            println("Inventario guardado con éxito en $fileName. Total de ${lines.size} materiales.")
        } catch (e: Exception) {
            println("Error al guardar el inventario: ${e.message}")
        }
    }
}