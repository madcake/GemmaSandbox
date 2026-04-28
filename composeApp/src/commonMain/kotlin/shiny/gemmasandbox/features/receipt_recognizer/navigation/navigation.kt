package shiny.gemmasandbox.features.receipt_recognizer.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import shiny.gemmasandbox.features.receipt_recognizer.ReceiptRecognizerNavScreen

fun EntryProviderScope<NavKey>.receiptRecognition(
    onCancel: () -> Unit,
) {
    entry<ReceiptRecognitionNavKey> {
        ReceiptRecognizerNavScreen(
            onCancel = onCancel
        )
    }
}