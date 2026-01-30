package Lanjutan

import kotlin.time.Duration
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes

class LibrariesandAPIs {

    // OBJECT & INTERFACE
    interface Auth {
        fun takeParams(username: String, password: String)
    }

    object DoAuth : Auth {
        override fun takeParams(username: String, password: String) {
            println("input Auth parameters = $username:$password")
        }
    }

    // DATA OBJECT
    data object AppConfig {
        var appName: String = "My Application"
        var version: String = "1.0.0"
    }

    // COMPANION OBJECT
    class BigBen {
        companion object Bonger {
            fun getBongs(nTimes: Int) {
                repeat(nTimes) { print("BONG ") }
                println()
            }
        }
    }

    // TYPE CHECK
    fun printObjectType(obj: Any) {
        when (obj) {
            is Int -> println("It's an Integer with value $obj")
            !is Double -> println("It's NOT a Double")
            else -> println("Unknown type")
        }
    }

    // CAST
    fun castExample() {
        val a: String? = null
        val safeCast = a as? String
        println("Safe cast result: $safeCast")
    }

    // STRING LENGTH
    fun calculateTotalStringLength(items: List<Any>): Int {
        return items.sumOf { (it as? String)?.length ?: 0 }
    }

    // COLLECTION NULL SAFETY
    fun collectionExamples() {
        val emails = listOf(
            "alice@example.com",
            null,
            "bob@example.com",
            null,
            "carol@example.com"
        )
        println("Valid emails: ${emails.filterNotNull()}")

        val serverConfig = mapOf(
            "appConfig.json" to "App Configuration",
            "dbConfig.json" to "Database Configuration"
        )
        println("Config file: ${listOfNotNull(serverConfig["appConfig.json"]) }")
    }

    // COLLECTION OPS
    fun temperatureExamples() {
        val temperatures = listOf(15, 18, 21, 21, 19, 17, 16)
        println("Max temperature: ${temperatures.maxOrNull() ?: "No data"}")
        println("Min temperature: ${temperatures.minOrNull() ?: "No data"}")
        println("Single 30 degree day: ${temperatures.singleOrNull { it == 30 } ?: "None"}")
    }

    // DATA CLASS
    data class User(
        val id: Int,
        val name: String?,
        val age: Int? = null,
        val friends: List<Int> = emptyList()
    )

    fun getNumberOfFriends(users: Map<Int, User>, userId: Int): Int {
        return users[userId]?.friends?.size ?: -1
    }

    // REDUCE
    fun cartExample() {
        val itemPrices = listOf(20, 35, 15, 40, 10)
        println("Total price: ${itemPrices.reduceOrNull { a, b -> a + b }}")

        val emptyCart = listOf<Int>()
        println("Empty cart total: ${emptyCart.reduceOrNull { a, b -> a + b } ?: "No items"}")
    }

    // REVERSE STRING
    fun reverseTextExample() {
        val text = "emosewa si niltoK"
        println(text.reversed())
    }

    // DURATION
    fun durationExample() {
        val thirtyMinutes = 30.minutes
        val halfHour = 0.5.hours
        println("Duration equal: ${thirtyMinutes == halfHour}")
    }

    // UNSIGNED
    @OptIn(ExperimentalUnsignedTypes::class)
    fun unsignedArrayExample() {
        val unsignedArray = uintArrayOf(1u, 2u, 3u, 4u, 5u)
        unsignedArray[2] = 42u
        println("Unsigned array: ${unsignedArray.joinToString()}")
    }
}

fun main() {

    val lib = LibrariesandAPIs()

    LibrariesandAPIs.DoAuth.takeParams("coding_ninja", "N1njaC0ding!")

    println(LibrariesandAPIs.AppConfig)
    println(LibrariesandAPIs.AppConfig.appName)

    LibrariesandAPIs.BigBen.getBongs(5)

    lib.printObjectType(42)
    lib.printObjectType(listOf(1, 2, 3))
    lib.printObjectType(3.14)

    lib.castExample()

    println("Total string length: ${lib.calculateTotalStringLength(listOf("Hello", 123, "World"))}")

    lib.collectionExamples()
    lib.temperatureExamples()

    val users = mapOf(
        1 to LibrariesandAPIs.User(1, "Alice", friends = listOf(2, 3)),
        2 to LibrariesandAPIs.User(2, "Bob", friends = listOf(1))
    )

    println("Friends of user 1: ${lib.getNumberOfFriends(users, 1)}")
    println("Friends of user 4: ${lib.getNumberOfFriends(users, 4)}")

    lib.cartExample()
    lib.reverseTextExample()
    lib.durationExample()
    lib.unsignedArrayExample()
}
