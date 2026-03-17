data class Cheese(
    val name: String,
    val weight: Double,
    val type: String,
    val rating: Int,
    val date: String = java.time.LocalDate.now().toString()
) {
    override fun toString() = "Сыр: $name ($type, ${weight}г, оценка $rating) | $date"
}