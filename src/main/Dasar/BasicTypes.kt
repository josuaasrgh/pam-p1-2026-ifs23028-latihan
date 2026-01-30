package Dasar

fun main() {
    var customers = 10

    // Some customers leave the queue
    customers = 8

    customers = customers + 3 // 11
    customers += 7             // 18
    customers -= 3             // 15
    customers *= 2             // 30
    customers /= 3             // 10

    println(customers) // 10

    // Variable declared without initialization
    val d: Int
    // Variable initialized BEFORE use
    d = 3

    // Variable explicitly typed and initialized
    val e: String = "hello"

    // Safe to read variables
    println(d) // 3
    println(e) // hello
}
