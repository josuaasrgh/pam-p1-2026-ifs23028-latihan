package Dasar

class KontrolFlow

// ===== MAIN DI LUAR CLASS (PEMANGGIL) =====
fun main() {

    // ===== IF EXPRESSION =====
    val check = true
    val d: Int

    if (check) {
        d = 1
    } else {
        d = 2
    }

    println(d)

    val a = 1
    val b = 2
    println(if (a > b) a else b)

    println("================================")

    // ===== WHEN STATEMENT =====
    val obj = "Hello"

    when (obj) {
        "1" -> println("One")
        "Hello" -> println("Greeting")
        else -> println("Unknown")
    }

    println("================================")

    // ===== WHEN AS EXPRESSION =====
    val result = when (obj) {
        "1" -> "One"
        "Hello" -> "Greeting"
        else -> "Unknown"
    }

    println(result)

    println("================================")

    // ===== WHEN WITHOUT ARGUMENT =====
    val trafficLightState = "Red"

    val trafficAction1 = when {
        trafficLightState == "Green" -> "Go"
        trafficLightState == "Yellow" -> "Slow down"
        trafficLightState == "Red" -> "Stop"
        else -> "Malfunction"
    }

    println(trafficAction1)

    println("================================")

    // ===== WHEN WITH ARGUMENT =====
    val trafficAction2 = when (trafficLightState) {
        "Green" -> "Go"
        "Yellow" -> "Slow down"
        "Red" -> "Stop"
        else -> "Malfunction"
    }

    println(trafficAction2)

    println("================================")

    // ===== FOR LOOP (RANGE) =====
    for (number in 1..5) {
        print(number)
    }
    println()

    println("================================")

    // ===== FOR LOOP (COLLECTION) =====
    val cakes = listOf("carrot", "cheese", "chocolate")

    for (cake in cakes) {
        println("Yummy, it's a $cake cake!")
    }

    println("================================")

    // ===== WHILE LOOP =====
    var cakesEaten = 0
    while (cakesEaten < 3) {
        println("Eat a cake")
        cakesEaten++
    }

    println("================================")

    // ===== DO-WHILE LOOP =====
    var cakesBaked = 0
    do {
        println("Bake a cake")
        cakesBaked++
    } while (cakesBaked < cakesEaten)
}
