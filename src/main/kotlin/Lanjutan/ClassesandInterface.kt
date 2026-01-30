package Lanjutan

class ClassesandInterface {

    // ===============================
    // BASIC CLASS
    // ===============================

    class Car(val make: String, val model: String, val numberOfDoors: Int)

    // ===============================
    // ABSTRACT CLASS
    // ===============================

    abstract class Animal {
        abstract val sound: String
        abstract fun makeSound()
    }

    // ===============================
    // ABSTRACT PRODUCT EXAMPLE
    // ===============================

    abstract class Product(val name: String, var price: Double) {
        abstract val category: String

        fun productInfo(): String {
            return "Product: $name, Category: $category, Price: $price"
        }
    }

    class Electronic(name: String, price: Double, val warranty: Int) : Product(name, price) {
        override val category: String = "Electronic"
    }

    // ===============================
    // INTERFACE EXAMPLE
    // ===============================

    interface PaymentMethod {
        fun initiatePayment(amount: Double): String
    }

    interface PaymentType {
        val paymentType: String
    }

    class CreditCardPayment(
        val cardNumber: String,
        val cardHolderName: String,
        val expiryDate: String
    ) : PaymentMethod, PaymentType {

        override fun initiatePayment(amount: Double): String {
            return "Payment of $$amount initiated using Credit Card ending in ${cardNumber.takeLast(4)}."
        }

        override val paymentType: String = "Credit Card"
    }

    // ===============================
    // INTERFACE + DELEGATION
    // ===============================

    interface DrawingTool {
        val color: String
        fun draw(shape: String)
        fun erase(area: String)
        fun getToolInfo(): String
    }

    class PenTool : DrawingTool {
        override val color: String = "black"

        override fun draw(shape: String) {
            println("Drawing $shape using a pen in $color")
        }

        override fun erase(area: String) {
            println("Erasing $area with pen tool")
        }

        override fun getToolInfo(): String {
            return "PenTool(color=$color)"
        }
    }

    class CanvasSession(val tool: DrawingTool) : DrawingTool by tool {
        override val color: String = "blue"
    }
}

// ===============================
// MAIN DI LUAR CLASS
// ===============================
fun main() {

    println("=== Class Example ===")
    val car1 = ClassesandInterface.Car("Toyota", "Corolla", 4)
    println("Car1: make=${car1.make}, model=${car1.model}, numberOfDoors=${car1.numberOfDoors}")

    println("\n=== Abstract Class Example ===")
    val laptop = ClassesandInterface.Electronic("Laptop", 1000.0, 2)
    println(laptop.productInfo())

    println("\n=== Interface Example ===")
    val payment = ClassesandInterface.CreditCardPayment(
        "1234 5678 9012 3456",
        "John Doe",
        "12/25"
    )
    println(payment.initiatePayment(100.0))
    println("Payment is by ${payment.paymentType}")

    println("\n=== Interface Delegation Example ===")
    val pen = ClassesandInterface.PenTool()
    val session = ClassesandInterface.CanvasSession(pen)

    session.draw("Circle")
    session.erase("Canvas")
    println(session.getToolInfo())
}
