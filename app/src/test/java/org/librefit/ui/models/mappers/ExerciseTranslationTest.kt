package org.librefit.ui.models.mappers

import java.io.File
import kotlinx.serialization.json.Json
import org.librefit.db.entity.ExerciseDC
import org.librefit.db.entity.ExerciseTranslation
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ExerciseTranslationTest {
    private val source = ExerciseDC(
        id = "Barbell_Deadlift",
        name = "Barbell Deadlift",
        instructions = listOf("Lift the bar.", "Lower the bar.")
    )
    private val translations = mapOf(source.id to ExerciseTranslation(
        name = "杠铃硬拉", instructions = listOf("提起杠铃。", "放下杠铃。")
    ))

    @Test
    fun localizedDisplayPreservesStoredText() {
        val localized = source.toUi(translations)
        assertEquals("杠铃硬拉", localized.name)
        assertEquals(listOf("提起杠铃。", "放下杠铃。"), localized.instructions)
        assertEquals(source, localized.toEntity())
    }

    @Test
    fun missingTranslationsAndCustomExercisesKeepSourceText() {
        assertEquals(source, source.toUi().toEntity())
        val custom = source.copy(isCustomExercise = true, name = "My exercise")
        assertEquals("My exercise", custom.toUi(translations).name)
        assertEquals(custom, custom.toUi(translations).toEntity())
    }

    @Test
    fun chineseDatasetUsesSourceIdsAndPreservesSteps() {
        val directory = File("src/main/res/raw")
        val exercises = Json.decodeFromString<List<ExerciseDC>>(
            File(directory, "exercises.json").readText()
        )
        val localized = Json.decodeFromString<Map<String, ExerciseTranslation>>(
            File(directory, "exercises_zh_cn.json").readText()
        )
        val sourceIds = exercises.map { it.id }.toSet()
        assertTrue(localized.isNotEmpty())
        assertTrue(sourceIds.containsAll(localized.keys), "Unknown exercise translation ID")
        exercises.forEach { exercise ->
            val translation = localized[exercise.id] ?: return@forEach
            assertTrue(!translation.name.isNullOrBlank(), exercise.id)
            val instructions = requireNotNull(translation.instructions) { exercise.id }
            assertEquals(exercise.instructions.size, instructions.size, exercise.id)
            exercise.instructions.zip(instructions).forEach { (original, translated) ->
                // Preserve empty steps already present in the source.
                assertEquals(original.isBlank(), translated.isBlank(), exercise.id)
            }
        }
    }
}
