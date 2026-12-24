package com.darktales.app.data

import com.darktales.app.R

/** Static cover maps so R8 never strips the drawable references.
 *  Every category rotates through its 10 photoreal covers (v2.0.0 real-photo set). */
object StoryImages {

    private val crimeCovers = listOf(
        R.drawable.story_crime_01, R.drawable.story_crime_02, R.drawable.story_crime_03,
        R.drawable.story_crime_04, R.drawable.story_crime_05, R.drawable.story_crime_06,
        R.drawable.story_crime_07, R.drawable.story_crime_08, R.drawable.story_crime_09,
        R.drawable.story_crime_10
    )

    private val ghostCovers = listOf(
        R.drawable.story_ghost_01, R.drawable.story_ghost_02, R.drawable.story_ghost_03,
        R.drawable.story_ghost_04, R.drawable.story_ghost_05, R.drawable.story_ghost_06,
        R.drawable.story_ghost_07, R.drawable.story_ghost_08, R.drawable.story_ghost_09,
        R.drawable.story_ghost_10
    )

    private val folkCovers = listOf(
        R.drawable.story_folk_01, R.drawable.story_folk_02, R.drawable.story_folk_03,
        R.drawable.story_folk_04, R.drawable.story_folk_05, R.drawable.story_folk_06,
        R.drawable.story_folk_07, R.drawable.story_folk_08, R.drawable.story_folk_09,
        R.drawable.story_folk_10
    )

    private val hauntedCovers = listOf(
        R.drawable.story_haunted_01, R.drawable.story_haunted_02, R.drawable.story_haunted_03,
        R.drawable.story_haunted_04, R.drawable.story_haunted_05, R.drawable.story_haunted_06,
        R.drawable.story_haunted_07, R.drawable.story_haunted_08, R.drawable.story_haunted_09,
        R.drawable.story_haunted_10
    )

    private val ritualCovers = listOf(
        R.drawable.story_ritual_01, R.drawable.story_ritual_02, R.drawable.story_ritual_03,
        R.drawable.story_ritual_04, R.drawable.story_ritual_05, R.drawable.story_ritual_06,
        R.drawable.story_ritual_07, R.drawable.story_ritual_08, R.drawable.story_ritual_09,
        R.drawable.story_ritual_10
    )

    private val dollCovers = listOf(
        R.drawable.story_doll_01, R.drawable.story_doll_02, R.drawable.story_doll_03,
        R.drawable.story_doll_04, R.drawable.story_doll_05, R.drawable.story_doll_06,
        R.drawable.story_doll_07, R.drawable.story_doll_08, R.drawable.story_doll_09,
        R.drawable.story_doll_10
    )

    private val forestCovers = listOf(
        R.drawable.story_forest_01, R.drawable.story_forest_02, R.drawable.story_forest_03,
        R.drawable.story_forest_04, R.drawable.story_forest_05, R.drawable.story_forest_06,
        R.drawable.story_forest_07, R.drawable.story_forest_08, R.drawable.story_forest_09,
        R.drawable.story_forest_10
    )

    private val creatureCovers = listOf(
        R.drawable.story_creature_01, R.drawable.story_creature_02, R.drawable.story_creature_03,
        R.drawable.story_creature_04, R.drawable.story_creature_05, R.drawable.story_creature_06,
        R.drawable.story_creature_07, R.drawable.story_creature_08, R.drawable.story_creature_09,
        R.drawable.story_creature_10
    )

    private val digitalCovers = listOf(
        R.drawable.story_digital_01, R.drawable.story_digital_02, R.drawable.story_digital_03,
        R.drawable.story_digital_04, R.drawable.story_digital_05, R.drawable.story_digital_06,
        R.drawable.story_digital_07, R.drawable.story_digital_08, R.drawable.story_digital_09,
        R.drawable.story_digital_10
    )

    private val dreamCovers = listOf(
        R.drawable.story_dream_01, R.drawable.story_dream_02, R.drawable.story_dream_03,
        R.drawable.story_dream_04, R.drawable.story_dream_05, R.drawable.story_dream_06,
        R.drawable.story_dream_07, R.drawable.story_dream_08, R.drawable.story_dream_09,
        R.drawable.story_dream_10
    )

    private val byCat: Map<String, List<Int>> = mapOf(
        "crime" to crimeCovers,
        "ghost" to ghostCovers,
        "folk" to folkCovers,
        "haunted" to hauntedCovers,
        "ritual" to ritualCovers,
        "doll" to dollCovers,
        "forest" to forestCovers,
        "creature" to creatureCovers,
        "digital" to digitalCovers,
        "dream" to dreamCovers,
    )

    private val fallback: Int = R.drawable.cat_crime

    fun imageFor(id: String): Int {
        val parts = id.split('_')
        if (parts.size < 3) return fallback
        val list = byCat[parts[1]] ?: return fallback
        val num = (parts[2].toIntOrNull() ?: 1) - 1
        if (list.isEmpty()) return fallback
        return list[num % list.size]
    }
}
