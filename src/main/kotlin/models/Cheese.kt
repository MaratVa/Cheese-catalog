import kotlinx.serialization.Serializable


@Serializable
data class Cheese(
    val name: String,
    val weight: Double,
    val type: String,
    val rating: Int,
    val date: String = "2026-03-18"
) {
    override fun toString() = "Сыр: $name ($type, ${weight}г, оценка $rating) | $date"
}