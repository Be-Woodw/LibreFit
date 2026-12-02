# Exercise translations

The Simplified Chinese overlay in `app/src/main/res/raw/exercises_zh_cn.json` is keyed by the exact IDs in `exercises.json`. It changes display names and instructions only. Missing translations fall back to English; custom exercises and stored source text remain unchanged.

Translate each source instruction in place, preserving order, equipment, posture, direction, numbers, and units. Use consistent Chinese terms. Keep an English term alongside a descriptive Chinese name when a standard Chinese equivalent is uncertain. Check the original text and images rather than replacing an entry with a generic exercise description.

The dataset unit test checks known IDs, names, step counts, and source empty steps. These checks do not establish that the source instructions or images are correct.

## Source issues retained for separate review

- `Barbell_Squat_To_A_Bench` and `Clean`: the second source instruction is empty; the overlay preserves it.
- `One-Arm_Kettlebell_Swings` and `Push_Press`: the source has no instructions; the overlay translates their names without inventing steps.
- `Leverage_Deadlift`: the source describes setup and returning the weight, but omits the lifting phase.
- `Muscle_Up`: the source mixes a pull-up bar and rings; the checked image `Muscle_Up/0.webp` depicts a different exercise.
- `London_Bridges`: the source says to descend until perpendicular to the ground; the checked image `London_Bridges/1.webp` depicts a different exercise.
- `Lying_Rear_Delt_Raise`: the source starts with both arms but ends by saying to switch to the other arm.
- `Narrow_Stance_Squats`: the source describes a narrow stance but retains a note about a medium stance.

These are pre-existing source issues. The translation change does not replace the canonical dataset or images.
