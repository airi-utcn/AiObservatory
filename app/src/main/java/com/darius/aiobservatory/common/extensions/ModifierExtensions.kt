package com.darius.aiobservatory.common.extensions

import androidx.compose.ui.Modifier

fun Modifier.conditional(
    condition: Boolean,
    modifier: () -> Modifier
): Modifier {
    return if (condition) {
        this.then(modifier())
    } else {
        this
    }
}