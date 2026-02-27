fun normalizeName(input: String?): String =
    input?.takeIf { it.isNotBlank() }?.run {
        trim().replaceFirstChar { it.uppercase() }.lowercase()
    } ?: "Unknown"

class AppConfig(
    var baseUrl: String = "",
    var timeoutMs: Long = 0,
    var retries: Int = 0,
    var debug: Boolean = false
)

fun defaultConfig(): AppConfig = AppConfig().apply {
    baseUrl = "https://api.example.com"
    timeoutMs = 5000
    retries = 3
    debug = true
}

fun printConfig(config: AppConfig) = with(config) {
    println("Base URL: $baseUrl")
    println("Timeout: $timeoutMs ms")
    println("Retries: $retries")
    println("Debug mode: $debug")
}