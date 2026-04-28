package shiny.gemmasandbox.features.receipt_recognizer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import shiny.gemmasandbox.LiteRMLM
import kotlin.time.Duration.Companion.seconds

class ReceiptRecognizerViewModel(
    private val port: LiteRMLM = LiteRMLM()
) : ViewModel() {

    val isModelInit =
        flow {
            emit(false)
            port.initEngine()
            emit(true)
        }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5.seconds), false)

    val result = MutableStateFlow(emptyList<String>());

    fun onStart() {
        viewModelScope.launch {
            val answer = port.request(
                input = """
                    Receipt on language: ru, from: "Магнит". Do not include any explanations, markdown, or chatty text.
                    Format: {
                          "receipt": {
                            "receipt_date": "string",
                            "receipt_total": "number",
                            "receipt_items": [
                              {"item_name": "string", "item_price": "number", "item_quantity": "number", "item_total": "number"}
                            ]
                          }
                        }
                    }
                """.trimIndent(),
//                "OCR image receipt and return only json." +
//                        "json format: {items: {item_name: String,price: Number,discount_price:Number,count:Number, total}}, total: {discount:Number, total:number, total_with_discount:number}." +
//                        "Do not include any explanations, markdown, or chatty text.",
                "/Users/madcake/Downloads/PXL_20260427_085237036.jpg"
            )
            result.update { it.toMutableList().apply { add(answer) } }
        }
    }
}