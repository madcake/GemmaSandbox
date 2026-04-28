package shiny.gemmasandbox

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform