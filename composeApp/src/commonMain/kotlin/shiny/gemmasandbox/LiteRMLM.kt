package shiny.gemmasandbox

import kotlinx.coroutines.flow.Flow

expect class LiteRMLM() {
    suspend fun initEngine()

    fun startConversation(input: String): Flow<String>

    suspend fun request(input: String, imagePath: String): String

    fun close()
}