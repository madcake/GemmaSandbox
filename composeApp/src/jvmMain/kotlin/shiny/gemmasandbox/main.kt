package shiny.gemmasandbox

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import shiny.gemmasandbox.di.initKoin

fun main() = application {
    initKoin {  }
    Window(
        onCloseRequest = ::exitApplication,
        title = "GemmaSandbox",
    ) {
        App()
    }
}