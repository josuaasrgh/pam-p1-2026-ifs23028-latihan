package Lanjutan

class OpenandSpecialClasses {

    // ===============================
    // INHERITANCE & OVERRIDE
    // ===============================

    open class Vehicle(val make: String, val model: String) {
        open fun displayInfo() {
            println("Vehicle Info: Make - $make, Model - $model")
        }

        open val transmissionType: String = "Manual"
    }

    open class Car(
        make: String,
        model: String,
        val numberOfDoors: Int
    ) : Vehicle(make, model) {

        override val transmissionType: String = "Automatic"

        override fun displayInfo() {
            println(
                "Car Info: Make - $make, Model - $model, Doors - $numberOfDoors, Transmission - $transmissionType"
            )
        }
    }

    // ===============================
    // INTERFACES
    // ===============================

    interface EcoFriendly {
        val emissionLevel: String
    }

    interface ElectricVehicle {
        val batteryCapacity: Double
    }

    class ElectricCar(
        make: String,
        model: String,
        numberOfDoors: Int,
        override val batteryCapacity: Double,
        override val emissionLevel: String
    ) : Car(make, model, numberOfDoors), EcoFriendly, ElectricVehicle {

        fun electricInfo() {
            println(
                "Electric Car Info: Battery - $batteryCapacity kWh, Emission - $emissionLevel"
            )
        }
    }

    // ===============================
    // SEALED CLASS
    // ===============================

    sealed class Mammal(val name: String)

    class Cat(name: String) : Mammal(name)
    class Human(name: String, val job: String) : Mammal(name)

    fun greetMammal(mammal: Mammal): String =
        when (mammal) {
            is Human -> "Hello ${mammal.name}, you're working as a ${mammal.job}"
            is Cat -> "Hello ${mammal.name}"
        }

    // ===============================
    // ENUM CLASS
    // ===============================

    enum class State {
        IDLE, RUNNING, FINISHED
    }

    enum class Color(val rgb: Int) {
        RED(0xFF0000),
        GREEN(0x00FF00),
        BLUE(0x0000FF),
        YELLOW(0xFFFF00);

        fun containsRed(): Boolean = (rgb and 0xFF0000) != 0
    }

    // ===============================
    // VALUE CLASS
    // ===============================

    @JvmInline
    value class Email(val address: String)

    fun sendEmail(email: Email) {
        println("Sending email to ${email.address}")
    }
}

// ===============================
// MAIN DI LUAR CLASS (WAJIB)
// ===============================
fun main() {

    println("=== Inheritance & Override ===")
    val car1 = OpenandSpecialClasses.Car("Toyota", "Corolla", 4)
    val car2 = OpenandSpecialClasses.Car("Honda", "Civic", 2)

    car1.displayInfo()
    car2.displayInfo()

    println("\n=== Interface Implementation ===")
    val tesla = OpenandSpecialClasses.ElectricCar(
        make = "Tesla",
        model = "Model 3",
        numberOfDoors = 4,
        batteryCapacity = 75.0,
        emissionLevel = "Zero"
    )

    tesla.displayInfo()
    tesla.electricInfo()

    println("\n=== Sealed Class ===")
    val demo = OpenandSpecialClasses()
    println(demo.greetMammal(OpenandSpecialClasses.Cat("Snowy")))
    println(demo.greetMammal(OpenandSpecialClasses.Human("Alex", "Engineer")))

    println("\n=== Enum State ===")
    val state = OpenandSpecialClasses.State.RUNNING
    val message = when (state) {
        OpenandSpecialClasses.State.IDLE -> "It's idle"
        OpenandSpecialClasses.State.RUNNING -> "It's running"
        OpenandSpecialClasses.State.FINISHED -> "It's finished"
    }
    println(message)

    println("\n=== Enum Function ===")
    println("RED contains red? ${OpenandSpecialClasses.Color.RED.containsRed()}")
    println("BLUE contains red? ${OpenandSpecialClasses.Color.BLUE.containsRed()}")
    println("YELLOW contains red? ${OpenandSpecialClasses.Color.YELLOW.containsRed()}")

    println("\n=== Value Class ===")
    val myEmail = OpenandSpecialClasses.Email("example@example.com")
    demo.sendEmail(myEmail)
}
