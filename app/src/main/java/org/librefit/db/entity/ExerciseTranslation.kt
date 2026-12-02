/*
 * SPDX-License-Identifier: GPL-3.0-or-later
 * Copyright (c) 2026. The LibreFit Contributors
 *
 * LibreFit is subject to additional terms covering author attribution and trademark usage;
 * see the ADDITIONAL_TERMS.md and TRADEMARK_POLICY.md files in the project root.
 */

package org.librefit.db.entity

import kotlinx.serialization.Serializable

/**
 * Localized display text for a built-in exercise.
 *
 * Entries are keyed by the stable exercise ID in exercises.json. Missing fields
 * intentionally fall back to the original English dataset values.
 */
@Serializable
data class ExerciseTranslation(
    val name: String? = null,
    val instructions: List<String>? = null
)
