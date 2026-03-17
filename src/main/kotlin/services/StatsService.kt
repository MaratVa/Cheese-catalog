package org.example.services

import CheeseRepo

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
            - Средний вес: %.0fг [%.0f]
            - Топ оценка: $topRating
            - По типам: $byType
        """.trimIndent()
    }
}