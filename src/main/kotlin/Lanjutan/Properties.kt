package Lanjutan

import kotlin.properties.Delegates

class Properties {

    class Contact(val id: Int, var email: String) {
        var category: String = ""
    }

    class Person {
        var name: String = ""
            set(value) {
                field = value.replaceFirstChar { it.uppercase() }
            }
    }

    data class PersonName(val firstName: String, val lastName: String)

    val PersonName.fullName: String
        get() = "$firstName $lastName"

    class CachedStringDelegate {
        private var cachedValue: String? = null

        operator fun getValue(thisRef: User, property: Any?): String {
            if (cachedValue == null) {
                cachedValue = "${thisRef.firstName} ${thisRef.lastName}"
                println("Computed and cached: $cachedValue")
            } else {
                println("Accessed from cache: $cachedValue")
            }
            return cachedValue!!
        }
    }

    class User(val firstName: String, val lastName: String) {
        val displayName: String by CachedStringDelegate()
    }

    class Database {
        fun connect() {
            println("Connecting to the database...")
        }

        fun query(sql: String): List<String> {
            return listOf("Data1", "Data2", "Data3")
        }
    }

    class Thermostat {
        var temperature: Double by Delegates.observable(20.0) { _, old, new ->
            if (new > 25) {
                println("Warning: Temperature too high! ($old°C -> $new°C)")
            } else {
                println("Temperature updated: $old°C -> $new°C")
            }
        }
    }
}

val databaseConnection: Properties.Database by lazy {
    val db = Properties.Database()
    db.connect()
    db
}

fun fetchData() {
    val data = databaseConnection.query("SELECT * FROM data")
    println("Data: $data")
}

fun main() {

    println("=== Contact Property ===")
    val contact = Properties.Contact(1, "test@gmail.com")
    contact.category = "Work"
    println("Contact email: ${contact.email}, category: ${contact.category}")

    println("\n=== Custom Setter ===")
    val person = Properties.Person()
    person.name = "kodee"
    println("Person name: ${person.name}")

    println("\n=== Extension Property ===")
    val personName = Properties.PersonName("John", "Doe")
    println("Full name: $personName.")

    println("\n=== Delegated Property (Cache) ===")
    val user = Properties.User("Alice", "Smith")
    println(user.displayName)
    println(user.displayName)

    println("\n=== Lazy Delegation ===")
    fetchData()
    fetchData()

    println("\n=== Observable Delegation ===")
    val thermostat = Properties.Thermostat()
    thermostat.temperature = 22.5
    thermostat.temperature = 27.0
}
