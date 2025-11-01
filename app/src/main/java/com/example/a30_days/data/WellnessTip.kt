package com.example.a30_days.data

import com.example.a30_days.R

data class WellnessTip(
    val day: Int,
    val tip: String,
    val description: String,
    val imageId: Int
)

fun getWellnessTips(): List<WellnessTip> {
    val tips = listOf(
        "Spend 15 minutes outdoors",
        "Listen to a new podcast or audiobook",
        "Start your day with stretching",
        "Drink more water today",
        "Write down three things you’re grateful for",
        "Unplug from screens for an hour",
        "Cook a healthy meal from scratch",
        "Meditate for 10 minutes",
        "Organize a small space in your home",
        "Go to bed 30 minutes earlier",
        "Take a mindful walk",
        "Call or text someone you care about",
        "Try a new hobby or creative activity",
        "Do something kind for someone",
        "Write down your thoughts in a journal",
        "Spend time with a pet or nature",
        "Do 20 minutes of light exercise",
        "Read a few pages of an inspiring book",
        "Spend a day without social media",
        "Practice deep breathing for 5 minutes",
        "Plan a relaxing activity for the weekend",
        "Declutter your digital space",
        "Eat mindfully without distractions",
        "Reflect on your goals and progress",
        "Watch something that makes you laugh",
        "Take a short nap or rest break",
        "Listen to your favorite music",
        "Practice positive self-talk",
        "Do something creative (draw, paint, write)",
        "Celebrate your progress!"
    )

    val descriptions = listOf(
        "Take some time to enjoy nature — go for a walk, breathe fresh air, and clear your mind.",
        "Listen to a podcast that inspires you or teaches you something new while you relax.",
        "Start your morning with gentle stretches to boost energy and flexibility.",
        "Carry a water bottle and stay hydrated throughout your day.",
        "Focus on gratitude to bring positivity and calmness to your mind.",
        "Take a digital detox — no phones, laptops, or TV for one hour.",
        "Cook something nourishing using fresh ingredients — your body will thank you!",
        "Find a quiet spot and meditate to release stress and center your thoughts.",
        "Clean or organize one area in your home; a tidy space brings mental clarity.",
        "Give your body the rest it deserves — turn off screens and sleep earlier.",
        "Go outside and walk slowly, paying attention to your surroundings and breathing.",
        "Reconnect with someone you care about; share kindness and warmth.",
        "Try drawing, crafting, or any creative outlet that sparks joy.",
        "Do something kind today — a smile, a compliment, or a helping hand.",
        "Write your thoughts freely; it helps you understand and release emotions.",
        "Spend quiet time with animals or simply enjoy the beauty of nature.",
        "Do a short yoga session or light workout to stay active and refreshed.",
        "Read a few pages of something uplifting before bed or during a break.",
        "Challenge yourself to stay off social media for a full day — enjoy the peace.",
        "Take deep, slow breaths — it reduces stress and sharpens your focus.",
        "Plan a self-care activity for the weekend, like a bath or nature outing.",
        "Delete old files, clean your inbox, or organize your photos digitally.",
        "Eat slowly and mindfully — focus on taste, smell, and the joy of eating.",
        "Review your progress so far and celebrate the small wins.",
        "Watch a comedy or funny video to lift your spirits and relax.",
        "Take a short nap or simply close your eyes and breathe deeply.",
        "Listen to your favorite songs and let yourself enjoy the moment.",
        "Say something kind to yourself — you’re doing great!",
        "Express yourself creatively through art, journaling, or music.",
        "You did it! Reflect on your journey and reward yourself for your effort."
    )

    val images = listOf(
        R.drawable.day1, R.drawable.day2, R.drawable.day3, R.drawable.day4, R.drawable.day5,
        R.drawable.day6, R.drawable.day7, R.drawable.day8, R.drawable.day9, R.drawable.day10,
        R.drawable.day11, R.drawable.day12, R.drawable.day13, R.drawable.day14, R.drawable.day15,
        R.drawable.day16, R.drawable.day17, R.drawable.day18, R.drawable.day19, R.drawable.day20,
        R.drawable.day21, R.drawable.day22, R.drawable.day23, R.drawable.day24, R.drawable.day25,
        R.drawable.day26, R.drawable.day27, R.drawable.day28, R.drawable.day29, R.drawable.day30
    )

    return tips.indices.map { i ->
        WellnessTip(
            day = i + 1,
            tip = tips[i],
            description = descriptions[i],
            imageId = images[i]
        )
    }
}
