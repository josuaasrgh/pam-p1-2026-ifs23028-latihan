package Dasar

class Functions {

    // ===== BASIC FUNCTIONS =====
    fun hello() {
        println("Hello, world!")
    }

    fun sum(x: Int, y: Int) = x + y

    fun printMessage(message: String) {
        println(message)
    }

    fun printMessageWithPrefix(message: String, prefix: String = "Info") {
        println("[$prefix] $message")
    }

    fun uppercaseString(text: String): String {
        return text.uppercase()
    }

    // ===== EARLY RETURN EXAMPLE =====
    val registeredUsernames = mutableListOf("john_doe", "jane_smith")
    val registeredEmails = mutableListOf("john@example.com", "jane@example.com")

    fun registerUser(username: String, email: String): String {
        if (username in registeredUsernames) {
            return "Username already taken."
        }
        if (email in registeredEmails) {
            return "Email already registered."
        }
        registeredUsernames.add(username)
        registeredEmails.add(email)
        return "User registered successfully: $username"
    }

    // ===== HIGHER-ORDER FUNCTION =====
    fun toSeconds(time: String): (Int) -> Int = when (time) {
        "hour" -> { value -> value * 3600 }
        "minute" -> { value -> value * 60 }
        else -> { value -> value }
    }
}

// ===== MAIN HARUS DI LUAR CLASS =====
fun main() {

    val f = Functions()

    f.hello()
    println(f.sum(1, 2))

    f.printMessage("Hello")
    f.printMessageWithPrefix("Hello", "Log")
    f.printMessageWithPrefix("Hello")

    println(f.uppercaseString("hello"))

    val upperCaseLambda = { text: String -> text.uppercase() }
    println(upperCaseLambda("hello"))

    println(f.registerUser("john_doe", "newjohn@example.com"))
    println(f.registerUser("new_user", "newuser@example.com"))

    println("================================")

    val numbers = listOf(1, -2, 3, -4, 5, -6)

    val positives = numbers.filter { it > 0 }
    val negatives = numbers.filter { it < 0 }

    println(positives)
    println(negatives)

    val doubled = numbers.map { it * 2 }
    val tripled = numbers.map { it * 3 }

    println(doubled)
    println(tripled)

    println("================================")

    val timesInMinutes = listOf(2, 10, 15, 1)
    val minToSec = f.toSeconds("minute")
    val totalSeconds = timesInMinutes.map(minToSec).sum()

    println("Total time is $totalSeconds secs")

    println("================================")

    println({ text: String -> text.uppercase() }("hello"))

    println(listOf(1, 2, 3).fold(0) { acc, item -> acc + item })
}
