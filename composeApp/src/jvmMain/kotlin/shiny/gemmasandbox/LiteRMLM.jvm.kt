package shiny.gemmasandbox

import com.google.ai.edge.litertlm.Backend
import com.google.ai.edge.litertlm.Content
import com.google.ai.edge.litertlm.Contents
import com.google.ai.edge.litertlm.Conversation
import com.google.ai.edge.litertlm.ConversationConfig
import com.google.ai.edge.litertlm.Engine
import com.google.ai.edge.litertlm.EngineConfig
import com.google.ai.edge.litertlm.LogSeverity
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlin.isInitialized

actual class LiteRMLM {
    private lateinit var engineConfig: EngineConfig
    private lateinit var engine: Engine
    private lateinit var conversation: Conversation

    actual suspend fun initEngine() {
        Engine.setNativeMinLogSeverity(LogSeverity.ERROR)
        engineConfig = EngineConfig(
//            modelPath = "/Users/madcake/Downloads/gemma-4-E4B-it.litertlm",
            modelPath = "/Users/madcake/Downloads/gemma-4-E2B-it.litertlm",
            backend = Backend.GPU(),
            visionBackend = Backend.GPU(),
        )
        engine = Engine(engineConfig)
        engine.initialize()
    }

    actual fun close() {
        engine.close()
        if (::conversation.isInitialized) {
            conversation.close()
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    actual fun startConversation(input: String): Flow<String> {
        if (!::conversation.isInitialized || input.isEmpty()) {
            conversation = engine.createConversation(
                ConversationConfig(
                    systemInstruction = Contents.of("You are POS receipt data expert, parse, detect, recognize and convert following receipt OCR image result into structure receipt data object." +
                        "Don't make up value not in the Input. Output must be a well-formed JSON object."),
                )
            )
            return emptyFlow()
        }
        return flow {
            val buffer = StringBuffer()
            conversation.sendMessageAsync(input).collect {
                buffer.append(it.toString())
                emit(buffer.toString())
            }
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    actual suspend fun request(input: String, imagePath: String): String {
        if (!::conversation.isInitialized || input.isEmpty()) {
            conversation = engine.createConversation()
        }
        return conversation.sendMessage(
            Contents.of(
                Content.ImageFile(imagePath),
                Content.Text(input)
            )
        ).toString()
    }
}