package com.darktales.app.ui.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun timeAgo(at: Long): String {
    val diff = System.currentTimeMillis() - at
    val minutes = diff / 60000
    return when {
        minutes < 1 -> "همین حالا"
        minutes < 60 -> "$minutes دقیقه پیش"
        minutes < 60 * 24 -> "${minutes / 60} ساعت پیش"
        minutes < 60 * 24 * 30 -> "${minutes / (60 * 24)} روز پیش"
        else -> SimpleDateFormat("yyyy/MM/dd", Locale.getDefault()).format(Date(at))
    }
}
