import kotlin.system.exitProcess
fun main() {

    while (true) {
        println("\n1 - Дни недели")
        println("2 - Цвета")
        println("3 - Статусы заказа")
        println("0 - Выход")
        print("Выберите: ")

        when (readLine()) {
            "1" -> workWithDayOfWeek()
            "2" -> workWithColor()
            "3" -> workWithOrderStatus()
            "0" -> {
                println("Программа завершена")
                break
            }
            else -> println("Неверный ввод")
        }
    }
}