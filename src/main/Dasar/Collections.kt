package Dasar

fun main() {

    // ===== LIST =====
    val readOnlyShapes = listOf("triangle", "square", "circle")
    println(readOnlyShapes)

    val shapes = mutableListOf("triangle", "square", "circle")
    println(shapes)

    println("The first item in the list is: ${readOnlyShapes[0]}")
    println("The first item in the list is: ${readOnlyShapes.first()}")
    println("This list has ${readOnlyShapes.count()} items")
    println("circle" in readOnlyShapes)

    shapes.add("pentagon")
    println(shapes)

    shapes.remove("pentagon")
    println(shapes)

    println("================================")

    // ===== SET =====
    val readOnlyFruit = setOf("apple", "banana", "cherry", "cherry")
    println(readOnlyFruit)
    println("This set has ${readOnlyFruit.count()} items")
    println("banana" in readOnlyFruit)

    val fruit = mutableSetOf("apple", "banana", "cherry", "cherry")
    fruit.add("dragonfruit")
    println(fruit)

    fruit.remove("dragonfruit")
    println(fruit)

    println("================================")

    // ===== MAP =====
    val readOnlyJuiceMenu = mapOf(
        "apple" to 100,
        "kiwi" to 190,
        "orange" to 100
    )

    println(readOnlyJuiceMenu)
    println("The value of apple juice is: ${readOnlyJuiceMenu["apple"]}")
    println("The value of pineapple juice is: ${readOnlyJuiceMenu["pineapple"]}")
    println("This map has ${readOnlyJuiceMenu.count()} key-value pairs")
    println(readOnlyJuiceMenu.containsKey("kiwi"))

    println(readOnlyJuiceMenu.keys)
    println(readOnlyJuiceMenu.values)

    println("orange" in readOnlyJuiceMenu)
    println(200 in readOnlyJuiceMenu.values)

    val juiceMenu = mutableMapOf(
        "apple" to 100,
        "kiwi" to 190,
        "orange" to 100
    )

    juiceMenu["coconut"] = 150
    println(juiceMenu)

    juiceMenu.remove("orange")
    println(juiceMenu)
}
