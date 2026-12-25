package com.darktales.app.data

import android.content.Context
import com.darktales.app.BuildConfig

/** Local persistence: favorites, reading history, and user settings. */
object AppStore {

    data class ReadRecord(val storyId: String, val at: Long)

    private var sp: android.content.SharedPreferences? = null

    fun init(context: Context) {
        if (sp == null) {
            sp = context.getSharedPreferences("darktales_store", Context.MODE_PRIVATE)
        }
    }

    private fun edit(block: (android.content.SharedPreferences.Editor) -> Unit) {
        sp?.let { val e = it.edit(); block(e); e.apply() }
    }

    // ---- favorites ----
    fun favorites(): List<String> =
        sp?.getString("favorites", null)?.split(",")?.filter { it.isNotBlank() } ?: emptyList()

    fun isFavorite(id: String): Boolean = favorites().contains(id)

    fun toggleFavorite(id: String) {
        val cur = favorites().toMutableList()
        if (cur.contains(id)) cur.remove(id) else cur.add(0, id)
        edit { it.putString("favorites", cur.joinToString(",")) }
    }

    // ---- history ----
    fun history(): List<ReadRecord> =
        sp?.getString("history", null)?.split(",")?.filter { it.isNotBlank() }?.map { part ->
            val parts = part.split("|")
            ReadRecord(parts.getOrElse(0) { "" }, parts.getOrElse(1) { "0" }.toLongOrNull() ?: 0L)
        } ?: emptyList()

    fun markRead(storyId: String) {
        val cur = history().filter { it.storyId != storyId }.toMutableList()
        cur.add(0, ReadRecord(storyId, System.currentTimeMillis()))
        val capped = cur.take(50)
        edit { it.putString("history", capped.joinToString(",") { "${it.storyId}|${it.at}" }) }
    }

    fun lastRead(): ReadRecord? = history().firstOrNull()

    fun clearHistory() {
        edit { it.remove("history") }
    }

    // ---- settings ----
    enum class FontSize { SMALL, MEDIUM, LARGE }

    fun fontSize(): FontSize {
        val v = sp?.getString("font_size", "MEDIUM") ?: "MEDIUM"
        return runCatching { FontSize.valueOf(v) }.getOrDefault(FontSize.MEDIUM)
    }

    fun setFontSize(size: FontSize) {
        edit { it.putString("font_size", size.name) }
    }

    enum class LineSpacing { TIGHT, MEDIUM, WIDE }

    fun lineSpacing(): LineSpacing {
        val v = sp?.getString("line_spacing", "MEDIUM") ?: "MEDIUM"
        return runCatching { LineSpacing.valueOf(v) }.getOrDefault(LineSpacing.MEDIUM)
    }

    fun setLineSpacing(spacing: LineSpacing) {
        edit { it.putString("line_spacing", spacing.name) }
    }

    fun saveHistory(): Boolean = sp?.getBoolean("save_history", true) ?: true

    fun setSaveHistory(enabled: Boolean) {
        edit { it.putBoolean("save_history", enabled) }
    }

    fun darkTheme(): Boolean = sp?.getBoolean("dark_theme", true) ?: true

    fun setDarkTheme(enabled: Boolean) {
        edit { it.putBoolean("dark_theme", enabled) }
    }

    fun musicEnabled(): Boolean = sp?.getBoolean("music_enabled", true) ?: true

    fun setMusicEnabled(enabled: Boolean) {
        edit { it.putBoolean("music_enabled", enabled) }
    }

    // ---- language: pinned by the APK build (fa APK = Farsi only, en APK = English only) ----
    fun language(): String = BuildConfig.DEFAULT_LANG

    fun setLanguage(lang: String) {
        // kept for API compatibility; language cannot be changed at runtime
        edit { it.putString("lang", BuildConfig.DEFAULT_LANG) }
    }
}
