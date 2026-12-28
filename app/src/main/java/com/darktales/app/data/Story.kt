package com.darktales.app.data

sealed class StoryBlock {
    data class Para(val text: String) : StoryBlock()
    data class Heading(val text: String) : StoryBlock()
}

data class Category(val id: String, val titleRes: Int, val imageRes: Int)

data class Story(
    val id: String,
    val cat: String,
    val title: String,
    val desc: String,
    val readingTimeMinutes: Int,
    val views: String,
    val imageRes: Int,
    val text: String
) {
    /** Full body blocks are loaded lazily per category; see [Catalog.ensureBody]. */
    var blocks: List<StoryBlock> = emptyList()
        internal set

    val hasBody: Boolean get() = blocks.isNotEmpty()
}
