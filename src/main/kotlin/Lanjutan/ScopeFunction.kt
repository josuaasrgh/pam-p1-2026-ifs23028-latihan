package Lanjutan

class ScopeFunction {

    // ===============================
    // EXTENSION FUNCTION - STRING
    // ===============================

    fun String.shout(): String {
        return this.uppercase() + "!"
    }

    fun String?.safeLength(): Int {
        return this?.length ?: 0
    }

    // ===============================
    // EXTENSION FUNCTION - CLASS
    // ===============================

    class HttpClient {
        fun request(method: String, url: String): String {
            return "Request $method to $url"
        }
    }

    fun HttpClient.delete(url: String): String {
        return request("DELETE", url)
    }

    // ===============================
    // BONUS - EXTENSION FUNCTION LIST
    // ===============================

    fun List<Int>.averageValue(): Double {
        return this.average()
    }
}

// ===============================
// MAIN DI LUAR CLASS
// ===============================
fun main() {

    val scope = ScopeFunction()

    println("=== Exercise 1: String Extension ===")
    with(scope) {
        val text = "kotlin is fun"
        println(text.shout())
    }

    println("\n=== Exercise 2: Class Extension ===")
    val client = ScopeFunction.HttpClient()
    with(scope) {
        val response = client.delete("https://example.com/users/1")
        println(response)
    }

    println("\n=== Exercise 3: Nullable Extension ===")
    with(scope) {
        val name: String? = "Kotlin"
        val empty: String? = null
        println(name.safeLength())
        println(empty.safeLength())
    }

    println("\n=== Bonus: List Extension ===")
    with(scope) {
        val numbers = listOf(10, 20, 30)
        println(numbers.averageValue())
    }
}
