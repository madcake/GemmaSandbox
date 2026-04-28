package shiny.gemmasandbox

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import shiny.gemmasandbox.navigation.NavGraph

@Composable
@Preview
fun App() {
    MaterialTheme {
        NavGraph()
    }
}

//    var engine by remember { mutableStateOf<LiteRMLM?>(null) }
//    val messageTextState = rememberTextFieldState()
//    var message by remember {
//        mutableStateOf("")
//    }
//    val answer by remember {
//        derivedStateOf {
//            engine?.startConversation(message)
//        }
//    }
//    val output = answer?.collectAsState("")
//
//    val coroutineScope = rememberCoroutineScope()
//
//    LaunchedEffect(Unit) {
//        coroutineScope.launch(Dispatchers.Default) {
//            engine = LiteRMLM().apply {
//                initEngine()
//            }
//        }
//    }
//
//    MaterialTheme {
//        Column(
//            modifier = Modifier
//                .background(MaterialTheme.colorScheme.primaryContainer)
//                .safeContentPadding()
//                .fillMaxSize(),
//            horizontalAlignment = Alignment.CenterHorizontally,
//        ) {
//
//            Column {
//                if (engine == null) {
//                    CircularProgressIndicator()
//                }
//                OutlinedTextField(
//                    state = messageTextState,
//                    trailingIcon = {
//                        Button(
//                            onClick = { message = messageTextState.text.toString() }
//                        ) {
//                            Text("Send")
//                        }
//                    }
//                )
//                Text(
//                    text = output?.value ?: "Input query"
//                )
//            }
//        }
//    }
//}