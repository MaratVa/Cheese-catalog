package org.example

import Cheese
import CheeseRepo
import org.example.services.StatsService

fun main() {
    val repo = CheeseRepo()
    val menu = ConsoleMenu(repo)
    menu.run()
}

class ConsoleMenu(private val repo: CheeseRepo) {
    fun run() {
        while (true) {
            println("\n=== Каталог сыров ===")
            println("1. Добавить сыр")
            println("2. Показать все")
            println("3. Статистика")
            println("4. Поиск по типу")
            println("5. Выход")

            when (readlnOrNull()?.toIntOrNull()) {
                1 -> addCheese()
                2 -> repo.getAll().forEach { println(it) }
                3 -> println(StatsService(repo).getStats())
                4 -> {
                    print("Тип сыра: ")
                    val type = readlnOrNull() ?: ""
                    repo.findByType(type).forEach { println(it) }
                }
                5 -> {
                    repo.saveToFile()
                    return
                }
                else -> println("Неверный выбор")
            }
        }
    }

    private fun addCheese() {
        print("Название: "); val name = readlnOrNull() ?: return
        print("Вес (г): "); val weight = readlnOrNull()?.toDoubleOrNull() ?: return
        print("Тип (мягкий/твёрдый): "); val type = readlnOrNull() ?: return
        print("Оценка (1-10): "); val rating = readlnOrNull()?.toIntOrNull()?.coerceIn(1, 10) ?: return

        val cheese = Cheese(name, weight, type, rating)
        repo.add(cheese)
        println("✅ Сыр '$name' добавлен!")
    }
}