fun workWithDayOfWeek() {
    println("\n--- ДНИ НЕДЕЛИ ---")
    println("1. Все дни: ${DayOfWeek.values().joinToString()}")
    val friday = DayOfWeek.valueOf("FRIDAY")
    println("2. Пятница: $friday")
    println("3. Имя первого дня: ${DayOfWeek.MONDAY.name}")
    println("4. Позиция воскресенья: ${DayOfWeek.SUNDAY.ordinal}")
    println("\nВыберите день по номеру (0-6):")
    val values = DayOfWeek.values()
    values.forEachIndexed { i, v -> println("$i - $v") }
    try {
        val choice = readLine()?.toInt()
        if (choice != null && choice in values.indices) {
            val selected = values[choice]
            println("Вы выбрали: ${selected.name}")
            println("Позиция: ${selected.ordinal}")
        }
    } catch (e: Exception) {
        println("Ошибка ввода")
    }
    println("\nНажмите Enter...")
    readLine()
}