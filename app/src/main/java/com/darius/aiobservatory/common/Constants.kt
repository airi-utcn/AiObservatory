package com.darius.aiobservatory.common

object Constants {
    /** Base URL for the remote API. Replace once a backend is defined. */
    const val BASE_URL = "https://example.com/api/"

    const val NETWORK_TIMEOUT_SECONDS = 15L

    const val DATABASE_NAME = "ai_observatory.db"
    const val PREFERENCES_NAME = "ai_observatory_prefs"

    /** Default time a cold StateFlow stays active after its last subscriber leaves. */
    const val STATE_FLOW_STOP_TIMEOUT_MS = 5_000L
}
