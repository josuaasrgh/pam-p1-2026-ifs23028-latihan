package Lanjutan

class LambdaExpressions {

    // ===============================
    // LAMBDA WITH RECEIVER - BASIC
    // ===============================

    val listAction: MutableList<Int>.() -> Unit = {
        add(10)
        add(20)
        add(30)
    }

    // ===============================
    // CANVAS + RENDER DSL
    // ===============================

    class Canvas {
        fun drawCircle() = println("🟠 Drawing a circle")
        fun drawSquare() = println("🟥 Drawing a square")
    }

    fun render(block: Canvas.() -> Unit): Canvas {
        val canvas = Canvas()
        canvas.block()
        return canvas
    }

    // ===============================
    // MENU DSL EXAMPLE
    // ===============================

    class MenuItem(val name: String)

    class Menu(val name: String) {
        val items = mutableListOf<MenuItem>()

        fun item(name: String) {
            items.add(MenuItem(name))
        }
    }

    fun menu(name: String, init: Menu.() -> Unit): Menu {
        val menu = Menu(name)
        menu.init()
        return menu
    }

    fun printMenu(menu: Menu) {
        println("Menu: ${menu.name}")
        menu.items.forEach {
            println("  Item: ${it.name}")
        }
    }
}

// ===============================
// MAIN DI LUAR CLASS
// ===============================
fun main() {

    val lambda = LambdaExpressions()

    println("=== Lambda with Receiver (MutableList) ===")
    val numbers = mutableListOf<Int>()
    with(lambda) {
        numbers.listAction()
    }
    println(numbers)

    println("\n=== Canvas DSL Example ===")
    with(lambda) {
        render {
            drawCircle()
            drawSquare()
        }
    }

    println("\n=== Menu DSL Example ===")
    val mainMenu = with(lambda) {
        menu("Main Menu") {
            item("Home")
            item("Settings")
            item("Exit")
        }
    }

    lambda.printMenu(mainMenu)
}
