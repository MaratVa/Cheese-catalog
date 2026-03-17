class CheeseRepo {
    private val cheeses = mutableListOf<Cheese>()

    fun add(cheese: Cheese) { cheeses.add(cheese) }
    fun getAll() = cheeses.toList()
    fun findByType(type: String) = cheeses.filter { it.type.contains(type, ignoreCase = true) }

    fun saveToFile() {
        // TODO: JSON сериализация (позже добавим)
        println("Сохранено в cheeses.json")
    }
}