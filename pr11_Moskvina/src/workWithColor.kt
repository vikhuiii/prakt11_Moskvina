fun workWithColor() {
    println("\n--- ЦВЕТА ---")
    println("1. Все цвета: ${Color.values().asList()}")
    println("2. Цвета (enumValues): ${enumValues<Color>().joinToString()}")
    val red = Color.valueOf("RED")
    println("3. Красный: $red")
    println("4. Позиции цветов:")
    Color.values().forEach { println(" ${it.name} = ${it.ordinal}") }
    println("\nВведите название цвета (RED, GREEN и т.д.):")
    try {
        val input = readLine()?.uppercase()
        if (input != null) {
            val color = Color.valueOf(input)
            println("Вы выбрали: ${color.name}")
            println("Позиция: ${color.ordinal}")
        }
    } catch (e: IllegalArgumentException) {
        println("Такого цвета нет")
    }

    println("\nНажмите Enter...")
    readLine()
}