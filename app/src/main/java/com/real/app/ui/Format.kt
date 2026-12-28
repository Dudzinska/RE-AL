package com.real.app.ui

/** Shows minutes as "1h 12min" or "45min". */
fun formatMinutes(minutes: Int): String {
    val safe = minutes.coerceAtLeast(0)
    val hours = safe / 60
    val rest = safe % 60
    return when {
        hours > 0 && rest > 0 -> "${hours}h ${rest}min"
        hours > 0 -> "${hours}h"
        else -> "${rest}min"
    }
}
