package org.example

import org.example.repository.CheeseRepo
import org.example.utils.ConsoleMenu


fun main() {
    val repo = CheeseRepo()
    val menu = ConsoleMenu(repo)
    menu.run()
}