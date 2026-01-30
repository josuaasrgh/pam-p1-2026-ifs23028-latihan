package Dasar

class NullSafety {

    // ===== FUNCTION WITH NON-NULL PARAMETER =====
    fun strLength(notNull: String): Int {
        return notNull.length
    }

    // ===== FUNCTION WITH NULLABLE PARAMETER =====
    fun describeString(maybeString: String?): String {
        return if (maybeString != null && maybeString.length > 0) {
            "String of length ${maybeString.length}"
        } else {
            "Empty or null string"
        }
    }

    // Safe call example
    fun lengthString(maybeString: String?): Int? = maybeString?.length
}

// ===== MAIN DI LUAR CLASS =====
fun main() {

    val ns = NullSafety()

    // ===== NON-NULLABLE =====
    var neverNull: String = "This can't be null"
    println(neverNull)

    // ===== NULLABLE =====
    var nullable: String? = "You can keep a null here"
    nullable = null
    println(nullable)

    // ===== TYPE INFERENCE =====
    var inferredNonNull = "The compiler assumes non-nullable"
    println(inferredNonNull)

    println("================================")

    // ===== FUNCTION CALL =====
    println(ns.strLength("Kotlin"))

    println("================================")

    // ===== NULL CHECK =====
    val nullString: String? = null
    println(ns.describeString(nullString))

    println("================================")

    // ===== SAFE CALL =====
    println(ns.lengthString(nullString))
    println(nullString?.uppercase())

    println("================================")

    // ===== ELVIS OPERATOR =====
    println(nullString?.length ?: 0)
}
