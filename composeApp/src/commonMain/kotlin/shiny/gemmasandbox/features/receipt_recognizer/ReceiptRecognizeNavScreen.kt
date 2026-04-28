package shiny.gemmasandbox.features.receipt_recognizer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ReceiptRecognizerNavScreen(
    onCancel: () -> Unit,
    viewModel: ReceiptRecognizerViewModel = koinViewModel(),
) {
    val isModelInit by viewModel.isModelInit.collectAsStateWithLifecycle()
    val items by viewModel.result.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Receipt Recognizer") },
                navigationIcon = { IconButton(onCancel) { Icon(Icons.Default.ArrowBackIosNew, "") } }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                if (isModelInit) {
                    Button(viewModel::onStart) {
                        Text("Start")
                    }
                } else {
                    CircularProgressIndicator()
                }
            }
            items(items) { item ->
                Text(
                    item
                )
            }
        }
    }
}