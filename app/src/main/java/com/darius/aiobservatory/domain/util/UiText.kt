package com.darius.aiobservatory.domain.util

/**
 * Localizable text that Domain and Data layers can produce without an Android Context.
 * Resolved in the presentation layer (see presentation/util/UiTextCompose.kt).
 */
sealed interface UiText {
    data class DynamicString(val value: String) : UiText

    class StringResource(
        val resId: Int,
        vararg val args: Any
    ) : UiText
}
