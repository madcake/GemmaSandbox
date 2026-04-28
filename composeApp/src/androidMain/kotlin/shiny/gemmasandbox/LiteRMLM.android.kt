package shiny.gemmasandbox

import kotlinx.coroutines.flow.Flow

actual class LiteRMLM {
    actual suspend fun initEngine() {
    }

    actual fun startConversation(input: String): Flow<String> {
        TODO("Not yet implemented")
    }

    actual fun close() {
    }

    actual suspend fun request(input: String, imagePath: String): String {
        TODO("Not yet implemented")
    }
}