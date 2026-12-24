package com.darktales.app.data

import com.darktales.app.R

/** Static cover maps so R8 never strips the drawable references.
 *  The four original categories rotate through their 50 hand-made covers; the six
 *  newer categories cycle through 8 generated gradient covers per category. */
object StoryImages {

    private val crimeCovers = listOf(
        R.drawable.story_crime_01,
        R.drawable.story_crime_02,
        R.drawable.story_crime_03,
        R.drawable.story_crime_04,
        R.drawable.story_crime_05,
        R.drawable.story_crime_06,
        R.drawable.story_crime_07,
        R.drawable.story_crime_08,
        R.drawable.story_crime_09,
        R.drawable.story_crime_10,
        R.drawable.story_crime_11,
        R.drawable.story_crime_12,
        R.drawable.story_crime_13,
        R.drawable.story_crime_14,
        R.drawable.story_crime_15,
        R.drawable.story_crime_16,
        R.drawable.story_crime_17,
        R.drawable.story_crime_18,
        R.drawable.story_crime_19,
        R.drawable.story_crime_20,
        R.drawable.story_crime_21,
        R.drawable.story_crime_22,
        R.drawable.story_crime_23,
        R.drawable.story_crime_24,
        R.drawable.story_crime_25,
        R.drawable.story_crime_26,
        R.drawable.story_crime_27,
        R.drawable.story_crime_28,
        R.drawable.story_crime_29,
        R.drawable.story_crime_30,
        R.drawable.story_crime_31,
        R.drawable.story_crime_32,
        R.drawable.story_crime_33,
        R.drawable.story_crime_34,
        R.drawable.story_crime_35,
        R.drawable.story_crime_36,
        R.drawable.story_crime_37,
        R.drawable.story_crime_38,
        R.drawable.story_crime_39,
        R.drawable.story_crime_40,
        R.drawable.story_crime_41,
        R.drawable.story_crime_42,
        R.drawable.story_crime_43,
        R.drawable.story_crime_44,
        R.drawable.story_crime_45,
        R.drawable.story_crime_46,
        R.drawable.story_crime_47,
        R.drawable.story_crime_48,
        R.drawable.story_crime_49,
        R.drawable.story_crime_50
    )

    private val ghostCovers = listOf(
        R.drawable.story_ghost_01,
        R.drawable.story_ghost_02,
        R.drawable.story_ghost_03,
        R.drawable.story_ghost_04,
        R.drawable.story_ghost_05,
        R.drawable.story_ghost_06,
        R.drawable.story_ghost_07,
        R.drawable.story_ghost_08,
        R.drawable.story_ghost_09,
        R.drawable.story_ghost_10,
        R.drawable.story_ghost_11,
        R.drawable.story_ghost_12,
        R.drawable.story_ghost_13,
        R.drawable.story_ghost_14,
        R.drawable.story_ghost_15,
        R.drawable.story_ghost_16,
        R.drawable.story_ghost_17,
        R.drawable.story_ghost_18,
        R.drawable.story_ghost_19,
        R.drawable.story_ghost_20,
        R.drawable.story_ghost_21,
        R.drawable.story_ghost_22,
        R.drawable.story_ghost_23,
        R.drawable.story_ghost_24,
        R.drawable.story_ghost_25,
        R.drawable.story_ghost_26,
        R.drawable.story_ghost_27,
        R.drawable.story_ghost_28,
        R.drawable.story_ghost_29,
        R.drawable.story_ghost_30,
        R.drawable.story_ghost_31,
        R.drawable.story_ghost_32,
        R.drawable.story_ghost_33,
        R.drawable.story_ghost_34,
        R.drawable.story_ghost_35,
        R.drawable.story_ghost_36,
        R.drawable.story_ghost_37,
        R.drawable.story_ghost_38,
        R.drawable.story_ghost_39,
        R.drawable.story_ghost_40,
        R.drawable.story_ghost_41,
        R.drawable.story_ghost_42,
        R.drawable.story_ghost_43,
        R.drawable.story_ghost_44,
        R.drawable.story_ghost_45,
        R.drawable.story_ghost_46,
        R.drawable.story_ghost_47,
        R.drawable.story_ghost_48,
        R.drawable.story_ghost_49,
        R.drawable.story_ghost_50
    )

    private val folkCovers = listOf(
        R.drawable.story_folk_01,
        R.drawable.story_folk_02,
        R.drawable.story_folk_03,
        R.drawable.story_folk_04,
        R.drawable.story_folk_05,
        R.drawable.story_folk_06,
        R.drawable.story_folk_07,
        R.drawable.story_folk_08,
        R.drawable.story_folk_09,
        R.drawable.story_folk_10,
        R.drawable.story_folk_11,
        R.drawable.story_folk_12,
        R.drawable.story_folk_13,
        R.drawable.story_folk_14,
        R.drawable.story_folk_15,
        R.drawable.story_folk_16,
        R.drawable.story_folk_17,
        R.drawable.story_folk_18,
        R.drawable.story_folk_19,
        R.drawable.story_folk_20,
        R.drawable.story_folk_21,
        R.drawable.story_folk_22,
        R.drawable.story_folk_23,
        R.drawable.story_folk_24,
        R.drawable.story_folk_25,
        R.drawable.story_folk_26,
        R.drawable.story_folk_27,
        R.drawable.story_folk_28,
        R.drawable.story_folk_29,
        R.drawable.story_folk_30,
        R.drawable.story_folk_31,
        R.drawable.story_folk_32,
        R.drawable.story_folk_33,
        R.drawable.story_folk_34,
        R.drawable.story_folk_35,
        R.drawable.story_folk_36,
        R.drawable.story_folk_37,
        R.drawable.story_folk_38,
        R.drawable.story_folk_39,
        R.drawable.story_folk_40,
        R.drawable.story_folk_41,
        R.drawable.story_folk_42,
        R.drawable.story_folk_43,
        R.drawable.story_folk_44,
        R.drawable.story_folk_45,
        R.drawable.story_folk_46,
        R.drawable.story_folk_47,
        R.drawable.story_folk_48,
        R.drawable.story_folk_49,
        R.drawable.story_folk_50
    )

    private val hauntedCovers = listOf(
        R.drawable.story_haunted_01,
        R.drawable.story_haunted_02,
        R.drawable.story_haunted_03,
        R.drawable.story_haunted_04,
        R.drawable.story_haunted_05,
        R.drawable.story_haunted_06,
        R.drawable.story_haunted_07,
        R.drawable.story_haunted_08,
        R.drawable.story_haunted_09,
        R.drawable.story_haunted_10,
        R.drawable.story_haunted_11,
        R.drawable.story_haunted_12,
        R.drawable.story_haunted_13,
        R.drawable.story_haunted_14,
        R.drawable.story_haunted_15,
        R.drawable.story_haunted_16,
        R.drawable.story_haunted_17,
        R.drawable.story_haunted_18,
        R.drawable.story_haunted_19,
        R.drawable.story_haunted_20,
        R.drawable.story_haunted_21,
        R.drawable.story_haunted_22,
        R.drawable.story_haunted_23,
        R.drawable.story_haunted_24,
        R.drawable.story_haunted_25,
        R.drawable.story_haunted_26,
        R.drawable.story_haunted_27,
        R.drawable.story_haunted_28,
        R.drawable.story_haunted_29,
        R.drawable.story_haunted_30,
        R.drawable.story_haunted_31,
        R.drawable.story_haunted_32,
        R.drawable.story_haunted_33,
        R.drawable.story_haunted_34,
        R.drawable.story_haunted_35,
        R.drawable.story_haunted_36,
        R.drawable.story_haunted_37,
        R.drawable.story_haunted_38,
        R.drawable.story_haunted_39,
        R.drawable.story_haunted_40,
        R.drawable.story_haunted_41,
        R.drawable.story_haunted_42,
        R.drawable.story_haunted_43,
        R.drawable.story_haunted_44,
        R.drawable.story_haunted_45,
        R.drawable.story_haunted_46,
        R.drawable.story_haunted_47,
        R.drawable.story_haunted_48,
        R.drawable.story_haunted_49,
        R.drawable.story_haunted_50
    )

    private val ritualCovers = listOf(
        R.drawable.story_ritual_01,
        R.drawable.story_ritual_02,
        R.drawable.story_ritual_03,
        R.drawable.story_ritual_04,
        R.drawable.story_ritual_05,
        R.drawable.story_ritual_06,
        R.drawable.story_ritual_07,
        R.drawable.story_ritual_08
    )

    private val dollCovers = listOf(
        R.drawable.story_doll_01,
        R.drawable.story_doll_02,
        R.drawable.story_doll_03,
        R.drawable.story_doll_04,
        R.drawable.story_doll_05,
        R.drawable.story_doll_06,
        R.drawable.story_doll_07,
        R.drawable.story_doll_08
    )

    private val forestCovers = listOf(
        R.drawable.story_forest_01,
        R.drawable.story_forest_02,
        R.drawable.story_forest_03,
        R.drawable.story_forest_04,
        R.drawable.story_forest_05,
        R.drawable.story_forest_06,
        R.drawable.story_forest_07,
        R.drawable.story_forest_08
    )

    private val creatureCovers = listOf(
        R.drawable.story_creature_01,
        R.drawable.story_creature_02,
        R.drawable.story_creature_03,
        R.drawable.story_creature_04,
        R.drawable.story_creature_05,
        R.drawable.story_creature_06,
        R.drawable.story_creature_07,
        R.drawable.story_creature_08
    )

    private val digitalCovers = listOf(
        R.drawable.story_digital_01,
        R.drawable.story_digital_02,
        R.drawable.story_digital_03,
        R.drawable.story_digital_04,
        R.drawable.story_digital_05,
        R.drawable.story_digital_06,
        R.drawable.story_digital_07,
        R.drawable.story_digital_08
    )

    private val dreamCovers = listOf(
        R.drawable.story_dream_01,
        R.drawable.story_dream_02,
        R.drawable.story_dream_03,
        R.drawable.story_dream_04,
        R.drawable.story_dream_05,
        R.drawable.story_dream_06,
        R.drawable.story_dream_07,
        R.drawable.story_dream_08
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
