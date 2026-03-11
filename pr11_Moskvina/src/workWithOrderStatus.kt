fun workWithOrderStatus() {
    println("\n--- СТАТУСЫ ЗАКАЗА ---")
    print("1. Статусы: ")
    OrderStatus.values().forEach { print("$it ") }
    println()
    println("2. Всего статусов: ${enumValues<OrderStatus>().size}")
    val shipped = OrderStatus.valueOf("SHIPPED")
    println("3. Статус SHIPPED существует: $shipped")
    println("4. Детальная информация:")
    OrderStatus.values().forEach {
        println(" ${it.name} - позиция ${it.ordinal}")
    }
    println("\nВыберите статус по номеру (0-4):")
    val values = OrderStatus.values()
    values.forEachIndexed { i, v -> println("$i - $v") }
    try {
        val choice = readLine()?.toInt()
        if (choice != null && choice in values.indices) {
            val selected = values[choice]
            println("Вы выбрали: ${selected.name}")
            when (selected) {
                OrderStatus.PENDING -> println("Заказ ожидает")
                OrderStatus.PROCESSING -> println("Заказ готовится")
                OrderStatus.SHIPPED -> println("Заказ отправлен")
                OrderStatus.DELIVERED -> println("Заказ доставлен")
                OrderStatus.CANCELLED -> println("Заказ отменен")
            }
        }
    } catch (e: Exception) {
        println("Ошибка ввода")
    }
    println("\nНажмите Enter...")
    readLine()
}