package org.example.services

import org.example.repository.CheeseRepo

class StatsService(private val repo: CheeseRepo) {
    fun getStats(): String {
        val all = repo.getAll()
        if (all.isEmpty()) return "Каталог пуст"

        val avgWeight = all.map { it.weight }.average()
        val topRating = all.maxOfOrNull { it.rating } ?: 0
        val byType = all.groupingBy { it.type }.eachCount()

        return """
            📊 Статистика:
            - Всего сыров: ${all.size}
            - Средний вес: ${"%.0f".format(avgWeight)}г
            - Топ оценка: $topRating
            - По типам: $byType
        """.trimIndent()
    }
}