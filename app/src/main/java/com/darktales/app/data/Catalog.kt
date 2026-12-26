package com.darktales.app.data

import com.darktales.app.R

/**
 * Story catalog: 1000 complete true-account horror stories — 100 in each of the ten
 * categories, in Persian and English (assets/stories/<cat>.txt and <cat>_en.txt).
 * A lightweight index (assets/index.txt / index_en.txt, one line per story:
 * id|cat|title|desc|words) is parsed once at app start while the splash screen is
 * showing. Full story bodies live per category and are loaded on demand when a
 * story is opened, keeping memory usage low even with millions of words of text.
 */
object Catalog {

    val categories = listOf(
        Category("crime", R.string.cat_crime, R.drawable.cat_crime),
        Category("ghost", R.string.cat_ghost, R.drawable.cat_ghost),
        Category("folk", R.string.cat_folk, R.drawable.cat_folk),
        Category("haunted", R.string.cat_haunted, R.drawable.cat_haunted),
        Category("ritual", R.string.cat_ritual, R.drawable.cat_ritual),
        Category("doll", R.string.cat_doll, R.drawable.cat_doll),
        Category("forest", R.string.cat_forest, R.drawable.cat_forest),
        Category("creature", R.string.cat_creature, R.drawable.cat_creature),
        Category("digital", R.string.cat_digital, R.drawable.cat_digital),
        Category("dream", R.string.cat_dream, R.drawable.cat_dream)
    )

    private val titlesFa = mapOf(
        "crime" to "قتل و جنایت",
        "ghost" to "ارواح و اشباح",
        "folk" to "افسانه‌های محلی",
        "haunted" to "خانه‌های تسخیرشده",
        "ritual" to "آیین‌های مرموز",
        "doll" to "اشیای نفرین‌شده",
        "forest" to "جنگل‌های نفرین",
        "creature" to "موجودات ناشناخته",
        "digital" to "ترس دیجیتال",
        "dream" to "کابوس‌های بی‌پایان"
    )

    private val titlesEn = mapOf(
        "crime" to "Murder and Crime",
        "ghost" to "Ghosts and Apparitions",
        "folk" to "Local Legends",
        "haunted" to "Haunted Houses",
        "ritual" to "Strange Rituals",
        "doll" to "Cursed Objects",
        "forest" to "Cursed Forests",
        "creature" to "Unknown Creatures",
        "digital" to "Digital Fear",
        "dream" to "Endless Nightmares"
    )

    fun categoryTitle(cat: String, lang: String = "fa"): String =
        (if (lang == "en") titlesEn else titlesFa)[cat] ?: ""

    @Volatile
    var stories: List<Story> = emptyList()
        private set

    /** Language of the currently loaded index ("fa" or "en"). */
    @Volatile
    var currentLang: String = "fa"
        private set

    val isReady: Boolean get() = stories.isNotEmpty()

    private fun readAsset(path: String): String = try {
        val cl = this::class.java.classLoader!!
        (cl.getResourceAsStream("assets/$path") ?: cl.getResourceAsStream(path))
            ?.readBytes()?.toString(Charsets.UTF_8) ?: ""
    } catch (e: Exception) {
        ""
    }

    fun load(lang: String = currentLang): List<Story> {
        if (isReady && currentLang == lang) return stories
        synchronized(this) {
            if (isReady && currentLang == lang) return stories
            val indexAsset = if (lang == "en") "index_en.txt" else "index.txt"
            val list = mutableListOf<Story>()
            for (line in readAsset(indexAsset).lines()) {
                if (line.isBlank()) continue
                val p = line.split('|')
                if (p.size < 5) continue
                val id = p[0].trim()
                val cat = p[1].trim()
                val title = p[2].trim()
                val desc = p[3].trim()
                val words = p[4].trim().toIntOrNull() ?: 800
                val minutes = ((words + 199) / 200).coerceAtLeast(5)
                val seed = (id.hashCode() and 0x7FFFFFFF)
                val views = "%d.%dK".format(3 + seed % 14, (seed / 7) % 10)
                val catTitle = categoryTitle(cat, lang)
                list += Story(
                    id = id, cat = cat, title = title, desc = desc,
                    readingTimeMinutes = minutes, views = views,
                    imageRes = StoryImages.imageFor(id),
                    text = "$title $desc $catTitle"
                )
            }
            if (list.isNotEmpty()) {
                currentLang = lang
                stories = list
            }
            return stories
        }
    }

    // ---- lazy body loading (one category cached at a time) ----
    private var cachedKey: String? = null
    private var cachedBodies: Map<String, List<StoryBlock>> = emptyMap()
    private val bodyLock = Any()

    fun ensureBody(story: Story) {
        if (story.hasBody) return
        synchronized(bodyLock) {
            if (story.hasBody) return
            val key = "$currentLang/${story.cat}"
            if (cachedKey != key) {
                val suffix = if (currentLang == "en") "_en" else ""
                cachedBodies = parseBody(readAsset("stories/${story.cat}$suffix.txt"))
                cachedKey = key
            }
            story.blocks = cachedBodies[story.id] ?: emptyList()
        }
    }

    private fun parseBody(text: String): Map<String, List<StoryBlock>> {
        val header = Regex("^@@([a-z]+)_(\\d{1,3})@@[ \\t]*$", RegexOption.MULTILINE)
        val matches = header.findAll(text).toList()
        val map = HashMap<String, List<StoryBlock>>(matches.size * 2)
        for (i in matches.indices) {
            val m = matches[i]
            val end = if (i + 1 < matches.size) matches[i + 1].range.first else text.length
            val body = text.substring(m.range.last + 1, end)
            val blocks = mutableListOf<StoryBlock>()
            for (line in body.lines()) {
                val l = line.trim()
                if (l.isBlank()) continue
                if (l.startsWith("## ")) {
                    blocks += StoryBlock.Heading(l.removePrefix("## ").trim())
                } else {
                    blocks += StoryBlock.Para(l)
                }
            }
            if (blocks.isNotEmpty()) map["story_${m.groupValues[1]}_${m.groupValues[2]}"] = blocks
        }
        return map
    }

    fun byId(id: String): Story? = stories.firstOrNull { it.id == id }

    fun byCat(cat: String): List<Story> = stories.filter { it.cat == cat }
}
