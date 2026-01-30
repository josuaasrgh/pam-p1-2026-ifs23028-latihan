package Dasar

class Classes {

    // ===== BASIC CLASS =====
    class Customer

    class Contact(
        val id: Int,
        var email: String = "example@gmail.com"
    ) {
        val category: String = "work"

        fun printId() {
            println(id)
        }
    }

    // ===== DATA CLASS =====
    data class User(val name: String, val id: Int)
}

// ===== MAIN DI LUAR CLASS (PEMANGGIL) =====
fun main() {

    // ===== CLASS OBJECT =====
    val contact = Classes.Contact(1, "novy@gmail.com")

    println(contact.email)
    contact.email = "josuu@gmail.com"
    println(contact.email)

    contact.printId()
    println(contact.category)

    println("================================")

    // ===== DATA CLASS =====
    val user = Classes.User("Novy", 1)
    val secondUser = Classes.User("Novy", 1)
    val thirdUser = Classes.User("Novy", 2)

    println(user)

    println("user == secondUser: ${user == secondUser}")
    println("user == thirdUser: ${user == thirdUser}")

    println("================================")

    println(user.copy())
    println(user.copy("Novy"))
    println(user.copy(id = 3))
}
