package Lanjutan

class ExtensionFunction {

    // ===== EXTENSION FUNCTION FOR STRING =====
    fun String.bold(): String = "<b>$this</b>"

    // ===== SIMPLE RESPONSE CLASS =====
    class HttpResponse(val body: String)

    // ===== HTTP CLIENT CLASS =====
    class HttpClient {
        fun request(
            method: String,
            url: String,
            headers: Map<String, String>
        ): HttpResponse {
            println("Requesting $method to $url with headers: $headers")
            return HttpResponse("Response from $url")
        }
    }

    // ===== EXTENSION FUNCTIONS FOR HTTPCLIENT =====
    fun HttpClient.get(url: String): HttpResponse =
        request("GET", url, emptyMap())

    fun HttpClient.post(url: String): HttpResponse =
        request("POST", url, emptyMap())
}

// ===== MAIN DI LUAR CLASS =====
fun main() {

    val ext = ExtensionFunction()

    // ===== STRING EXTENSION =====
    with(ext) {
        println("hello".bold())
    }

    println("================================")

    // ===== HTTP CLIENT EXTENSION =====
    val client = ExtensionFunction.HttpClient()

    val response1 = client.request(
        "GET",
        "https://example.com",
        emptyMap()
    )
    println(response1.body)

    println("================================")

    // Call extension function (via scope ext)
    with(ext) {
        val response2 = client.get("https://example.com")
        println(response2.body)

        val response3 = client.post("https://example.com")
        println(response3.body)
    }
}
