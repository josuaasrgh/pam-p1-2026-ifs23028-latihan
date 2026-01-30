package Lanjutan

class NullSafety {

    fun printObjectType(obj: Any) {
        when (obj) {
            is Int -> println("It's an Integer with value $obj")
            !is Double -> println("It's NOT a Double")
            else -> println("Unknown type")
        }
    }

    fun calculateTotalStringLength(items: List<Any>): Int {
        return items.sumOf { (it as? String)?.length ?: 0 }
    }

    data class User(
        val id: Int,
        val name: String?,
        val age: Int?,
        val friends: List<Int> = emptyList()
    )

    fun getNumberOfFriends(users: Map<Int, User>, userId: Int): Int {
        return users[userId]?.friends?.size ?: -1
    }
}

fun main() {

    val ns = NullSafety()

    println("=== TYPE CHECK ===")
    ns.printObjectType(42)
    ns.printObjectType(listOf(1, 2, 3))
    ns.printObjectType(3.14)

    println("\n=== UNSAFE CAST (AVOID) ===")
    val unsafe: String? = null
    val unsafeResult = unsafe as? String
    println("Unsafe cast result: $unsafeResult")

    println("\n=== STRING LENGTH CALCULATION ===")
    val mixedItems = listOf("Kotlin", 123, "Java", true, "Compose")
    println("Total string length: ${ns.calculateTotalStringLength(mixedItems)}")

    println("\n=== FILTER NOT NULL ===")
    val emails = listOf(
        "alice@example.com",
        null,
        "bob@example.com",
        null,
        "carol@example.com"
    )
    println(emails.filterNotNull())

    println("\n=== MAP LOOKUP ===")
    val serverConfig = mapOf(
        "appConfig.json" to "App Configuration",
        "dbConfig.json" to "Database Configuration"
    )
    println(listOfNotNull(serverConfig["appConfig.json"]))

    println("\n=== MAX / MIN OR NULL ===")
    val temperatures = listOf(15, 18, 21, 21, 19, 17, 16)
    println("Max: ${temperatures.maxOrNull()}")
    println("Min: ${temperatures.minOrNull()}")

    println("\n=== SINGLE OR NULL ===")
    println(temperatures.singleOrNull { it == 30 } ?: "None")

    println("\n=== FIRST NOT NULL ===")
    val usersList = listOf(
        NullSafety.User(1, null, 25),
        NullSafety.User(2, "Alice", null),
        NullSafety.User(3, "Bob", 30)
    )
    println(usersList.firstNotNullOfOrNull { it.name })

    println("\n=== REDUCE OR NULL ===")
    val prices = listOf(20, 35, 15, 40, 10)
    println(prices.reduceOrNull { acc, p -> acc + p })

    println("\n=== FRIEND COUNT ===")
    val user1 = NullSafety.User(1, "Alice", 25, listOf(2, 3))
    val user2 = NullSafety.User(2, "Bob", 30, listOf(1))

    val usersMap = mapOf(
        1 to user1,
        2 to user2
    )

    println(ns.getNumberOfFriends(usersMap, 1))
    println(ns.getNumberOfFriends(usersMap, 2))
    println(ns.getNumberOfFriends(usersMap, 4))
}
