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
- `Seated_Barbell_Military_Press`: step 2 describes both an overhead and shoulder-height starting position.
- `Seated_Close-Grip_Concentration_Barbell_Curl`: step 3 refers to dumbbells despite the barbell setup.
- `Smith_Machine_Pistol_Squat`: step 2 ends in a stray list number `3`; the translation omits that formatting artifact.
- `Smith_Single-Leg_Split_Squat`: the source makes a blanket claim about knees passing the toes; the translation attributes that claim to the source.

- `Standing_Leg_Curl`: the source combines a standing-machine setup with the word “lie”; the translation retains the described forward-leaning supported position.
- `Standing_Palms-Up_Barbell_Behind_The_Back_Wrist_Curl`: the title says palms-up, while the setup specifies a pronated grip with palms facing backward; the instructions retain that setup.

- `Single-Leg_High_Box_Squat`: the title says squat, but the instructions describe stepping onto and off a box.
- `Weighted_Sissy_Squat`: the source explicitly says toes raised; the translation retains this instead of silently substituting heels raised.
- `Weighted_Squat`: the source makes a blanket knees-past-toes claim; the translation attributes it to the source.
- `Wide-Grip_Barbell_Bench_Press` and `Wide-Grip_Decline_Barbell_Bench_Press`: the source describes the bar as perpendicular to the floor; the translation attributes that contradictory geometry to the source.

- `Side_Laterals_to_Front_Raise`: steps 2 and 3 both describe a front raise, despite the title suggesting a lateral-to-front transition.
- `Speed_Squats` and `Zercher_Squats`: the source repeats the blanket knees-past-toes claim; the translation attributes it to the source.
- `Stiff-Legged_Dumbbell_Deadlift`: the breathing directions differ from the barbell variant and are retained.
- `Suspended_Reverse_Crunch`: the source says anterior pelvic tilt while describing spinal flexion; this direction is retained and attributed.
- `Suspended_Row`: the source says to protract the shoulder blades during the pull; this is retained and attributed.
- `Tate_Press`: step 2 specifies both shoulder-width and wider-than-shoulder-width arm spacing.
- `Tuck_Crunch`: the source describes knees and toes as parallel to the floor, despite those being points rather than segments.
- `Wind_Sprints`: step 2 ends in a stray list number `3`; the translation omits that formatting artifact.

- `Single-Arm_Linear_Jammer`: checked image `0.webp` shows a horizontal bar without the anchored-end setup described by the source.
- `Weighted_Sissy_Squat`: checked image `0.webp` does not depict the supported squat described by the instructions.

These are pre-existing source issues. The translation change does not replace the canonical dataset or images.
