package com.darktales.app.ui.utils

import android.content.Context
import com.darktales.app.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun timeAgo(context: Context, at: Long): String {
    val diff = System.currentTimeMillis() - at
    val minutes = (diff / 60000).toInt()
    return when {
        minutes < 1 -> context.getString(R.string.just_now)
        minutes < 60 -> context.getString(R.string.minutes_ago, minutes)
        minutes < 60 * 24 -> context.getString(R.string.hours_ago, minutes / 60)
        minutes < 60 * 24 * 30 -> context.getString(R.string.days_ago, minutes / (60 * 24))
        else -> SimpleDateFormat("yyyy/MM/dd", Locale.getDefault()).format(Date(at))
    }
}
