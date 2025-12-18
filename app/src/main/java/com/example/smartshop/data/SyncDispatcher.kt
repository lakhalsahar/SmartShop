package com.example.smartshop.data

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object SyncDispatcher {
    private val scope = CoroutineScope(Dispatchers.IO)

    fun run(block: suspend () -> Unit) {
        scope.launch { block() }
    }
}
