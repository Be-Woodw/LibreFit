/*
 * SPDX-License-Identifier: GPL-3.0-or-later
 * Copyright (c) 2025-2026. The LibreFit Contributors
 *
 * LibreFit is subject to additional terms covering author attribution and trademark usage;
 * see the ADDITIONAL_TERMS.md and TRADEMARK_POLICY.md files in the project root.
 */

package org.librefit.db.repository

import android.app.Application
import android.content.Context
import androidx.core.content.pm.PackageInfoCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import org.librefit.R
import org.librefit.db.dao.DatasetDao
import org.librefit.db.entity.ExerciseDC
import org.librefit.db.entity.ExerciseTranslation
import org.librefit.ui.models.UiExerciseDC
import org.librefit.ui.models.mappers.toUi
import org.librefit.util.configurationChanges

/**
 * Repository class to provide `res/raw/exercises.json` as a [List] of [ExerciseDC].
 *
 * This class serves as a mediator between [DatasetDao] and the
 * application, providing a clean API for data access.
 *
 *
 * @param datasetDao The [DatasetDao] instance used to access the dataset from the database.
 * @param applicationScope A long-lived coroutine on the application scope in order to update the dataset.
 * @property dataset It provides the latest dataset saved in Room
 */
class DatasetRepository(
    private val datasetDao: DatasetDao,
    private val applicationScope: CoroutineScope,
    private val userPreferencesRepository: UserPreferencesRepository,
    private val context: Context,
) {
    private val application = context.applicationContext as Application

    /**
     * The translation overlay is presentation-only: the Room dataset remains in its
     * original language and is never rewritten when the app locale changes.
     */
    private val translationFlow: Flow<Map<String, ExerciseTranslation>> =
        application.configurationChanges()
            .onStart { emit(application.resources.configuration) }
            .map { configuration ->
                val locale = configuration.locales[0]
                val isSimplifiedChinese =
                    locale.language == "zh" && (locale.country == "CN" || locale.country.isBlank())

                if (isSimplifiedChinese) {
                    val translationJson = context.resources
                        .openRawResource(R.raw.exercises_zh_cn)
                        .bufferedReader()
                        .use { it.readText() }
                    Json.decodeFromString<Map<String, ExerciseTranslation>>(translationJson)
                } else {
                    emptyMap()
                }
            }
            .distinctUntilChanged()
            .flowOn(Dispatchers.IO)

    val translations: StateFlow<Map<String, ExerciseTranslation>> =
        translationFlow.stateIn(
            scope = applicationScope,
            started = SharingStarted.Eagerly,
            initialValue = emptyMap()
        )

    suspend fun currentTranslations(): Map<String, ExerciseTranslation> =
        translationFlow.first()

    val dataset: StateFlow<List<UiExerciseDC>> = combine(
        datasetDao.getDataset(),
        translations
    ) { dataset, translations ->
        dataset.map { it.toUi(translations) }
    }.stateIn(
        scope = applicationScope,
        started = SharingStarted.Eagerly,
        initialValue = emptyList()
    )

    fun toUi(exerciseDC: ExerciseDC): UiExerciseDC {
        return exerciseDC.toUi(translations.value)
    }

    fun updateDatasetOnAppUpdate() {
        applicationScope.launch(Dispatchers.IO) {
            val pInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            val currentVersion = PackageInfoCompat.getLongVersionCode(pInfo)
            val pastVersion = userPreferencesRepository.pastVersionCode.value

            // Update dataset only on app update
            if (pastVersion != currentVersion) {
                val jsonFile =
                    context.resources.openRawResource(R.raw.exercises).bufferedReader().use {
                        it.readText()
                    }

                val json = Json

                // All entries of all enums must be annotated with @SerialName with its corresponding value in json file
                val exercises = json.decodeFromString<List<ExerciseDC>>(jsonFile)

                // Set the dataset into the database using the DAO
                datasetDao.setDataset(exercises)

                // Save version
                userPreferencesRepository.savePastVersionCode(currentVersion)
            }
        }
    }

    val customExercises = datasetDao.getCustomExercises()

    suspend fun upsertExercise(exerciseDC: ExerciseDC) {
        datasetDao.upsertExercise(exerciseDC)
    }

    suspend fun deleteExercise(exerciseDC: ExerciseDC) {
        datasetDao.deleteExercise(exerciseDC)
    }

    suspend fun getExerciseFromId(id: String): UiExerciseDC? {
        return datasetDao.getExerciseFromId(id)?.toUi(currentTranslations())
    }

    fun getExerciseFlowFromId(id: String): Flow<UiExerciseDC?> {
        return combine(datasetDao.getExerciseFlowFromId(id), translations) { exercise, translations ->
            exercise?.toUi(translations)
        }
    }
}