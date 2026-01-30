package Lanjutan

class ObjectDemo {

    // ===============================
    // OBJECT DECLARATION
    // ===============================

    object DoAuth {
        fun takeParams(username: String, password: String) {
            println("input Auth parameters = $username:$password")
        }
    }

    // ===============================
    // OBJECT IMPLEMENTING INTERFACE
    // ===============================

    interface Auth {
        fun takeParams(username: String, password: String)
    }

    object DoAuthWithInterface : Auth {
        override fun takeParams(username: String, password: String) {
            println("input Auth parameters (interface) = $username:$password")
        }
    }

    // ===============================
    // DATA OBJECT
    // ===============================

    data object AppConfig {
        var appName: String = "My Application"
        var version: String = "1.0.0"
    }

    // ===============================
    // COMPANION OBJECT
    // ===============================

    class BigBen {
        companion object Bonger {
            fun getBongs(nTimes: Int) {
                repeat(nTimes) {
                    print("BONG ")
                }
                println()
            }
        }
    }
}

// ===============================
// MAIN DI LUAR CLASS
// ===============================
fun main() {

    println("=== Object Declaration ===")
    ObjectDemo.DoAuth.takeParams("coding_ninja", "N1njaC0ding!")

    println("\n=== Object with Interface ===")
    ObjectDemo.DoAuthWithInterface.takeParams("admin", "securePass123")

    println("\n=== Data Object ===")
    println(ObjectDemo.AppConfig)
    println(ObjectDemo.AppConfig.appName)
    println("Version: ${ObjectDemo.AppConfig.version}")

    println("\n=== Companion Object ===")
    ObjectDemo.BigBen.getBongs(12)
}
