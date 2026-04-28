package shiny.gemmasandbox.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import shiny.gemmasandbox.features.receipt_recognizer.navigation.ReceiptRecognitionNavKey
import shiny.gemmasandbox.features.receipt_recognizer.navigation.receiptRecognition

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun NavGraph() {
    val backStack = remember { mutableStateListOf<NavKey>(ReceiptRecognitionNavKey) }
    val onCancel = fun () { backStack.removeLastOrNull() }
    val sceneStrategy = rememberListDetailSceneStrategy<NavKey>()

    NavDisplay(
        modifier = Modifier.fillMaxSize().imePadding(),
        backStack = backStack,
        onBack = onCancel,
        sceneStrategies = listOf(sceneStrategy),
        entryProvider = entryProvider {
            receiptRecognition(onCancel)
        }
    )
}