package shiny.gemmasandbox.di

import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.koin.core.logger.Logger
import org.koin.core.logger.MESSAGE
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module
import org.koin.plugin.module.dsl.viewModel
import shiny.gemmasandbox.features.receipt_recognizer.ReceiptRecognizerViewModel

val viewModelModule = module {
    viewModel<ReceiptRecognizerViewModel>()
}

fun initKoin(appDeclaration: KoinAppDeclaration = {}) = startKoin {
    appDeclaration()
    logger(object : Logger() {
        override fun display(level: Level, msg: MESSAGE) {
            println("${level.name.uppercase()}: $msg")
        }
    })
    modules(
        viewModelModule,
    )
}