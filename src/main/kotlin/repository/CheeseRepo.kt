package org.example.repository

import Cheese
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

class CheeseRepo {
    private val cheeses = mutableListOf<Cheese>()
    private val file = File("cheeses.json")
    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
    }

    init {
        loadFromFile()
    }

    fun add(cheese: Cheese) {
        cheeses.add(cheese)
        saveToFile()
    }

    fun getAll() = cheeses.toList()
    fun findByType(type: String) = cheeses.filter {
        it.type.contains(type, ignoreCase = true)
    }

    fun saveToFile() {
        file.writeText(json.encodeToString(cheeses))
        println("💾 Сохранено: ${cheeses.size} сыров")
    }

    private fun loadFromFile() {
        if (file.exists()) {
            try {
                val jsonString = file.readText()
                val loaded = json.decodeFromString<List<Cheese>>(jsonString)
                cheeses.clear()
                cheeses.addAll(loaded)
                println("📂 Загружено: ${cheeses.size} сыров")
            } catch (e: Exception) {
                println("⚠️ Ошибка загрузки: ${e.message}")
            }
        }
    }
}