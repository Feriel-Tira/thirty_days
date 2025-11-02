package com.example.thirty_days.data

import com.example.thirty_days.R



data class WellnessTip(
    val day: Int,
    val tip: String,
    val description: String,
    val imageId: Int
)

fun getWellnessTips(): List<WellnessTip> {
    val tips = listOf(
        "Commence ta journée avec un sourire 🌸",
        "Écris une phrase positive dans ton carnet ✨",
        "Fais une promenade au lever du soleil ☀️",
        "Prépare-toi une boisson chaude et détends-toi ☕",
        "Écoute une chanson qui te rend heureuse 🎶",
        "Respire profondément pendant 2 minutes 🌿",
        "Range un petit coin de ta chambre 🧺",
        "Regarde le ciel et laisse ton esprit s’évader ☁️",
        "Offre un compliment sincère à quelqu’un 💌",
        "Cuisine ton plat préféré 🍝",
        "Prends un bain relaxant ou une douche chaude 🛁",
        "Éteins ton téléphone pendant une heure 📵",
        "Fais une courte séance d’étirements 🧘‍♀️",
        "Note trois choses pour lesquelles tu es reconnaissante 💕",
        "Allume une bougie parfumée et lis quelques pages 📖",
        "Sors marcher et profite du silence 🌳",
        "Mets-toi un masque visage ou fais un soin 💆‍♀️",
        "Dessine ou écris sans te juger 🎨",
        "Planifie un moment pour toi ce week-end 🩷",
        "Chante sous la douche 🎤",
        "Fais une mini sieste de 15 minutes 😴",
        "Regarde un film qui t’inspire 🍿",
        "Écris une lettre à ton futur toi 💭",
        "Savoure ton repas sans distractions 🍓",
        "Passe du temps avec une amie 💫",
        "Organise ton espace de travail 📚",
        "Fais une pause et écoute ton corps 🌺",
        "Essaye une nouvelle activité créative ✂️",
        "Prends un moment pour respirer en pleine conscience 🍃",
        "Célèbre ton chemin parcouru avec douceur 🎉"
    )

    val descriptions = listOf(
        "Un simple sourire peut transformer ta journée — offre-le d’abord à toi-même.",
        "Note une phrase inspirante pour démarrer ta journée du bon pied.",
        "Une marche matinale t’aide à reconnecter avec la nature et toi-même.",
        "Prends un instant pour savourer la chaleur et le calme d’une boisson réconfortante.",
        "Choisis une musique qui t’élève et te fait danser un peu.",
        "Ferme les yeux et concentre-toi sur ta respiration pour apaiser ton esprit.",
        "Range un petit coin : un espace clair, c’est un esprit plus léger.",
        "Regarde le ciel et laisse tes pensées flotter librement.",
        "Un compliment sincère illumine deux cœurs — le tien et celui de l’autre.",
        "Cuisine avec amour, même un plat simple peut être un vrai bonheur.",
        "Offre à ton corps ce moment de détente qu’il mérite.",
        "Déconnecte-toi des écrans et reconnecte-toi à toi-même.",
        "Quelques étirements doux peuvent raviver ton énergie.",
        "Exprime ta gratitude pour les petites choses qui t’entourent.",
        "Lis quelques pages à la lueur d’une bougie parfumée.",
        "Sors prendre l’air et laisse la nature calmer tes pensées.",
        "Fais un soin beauté pour te sentir choyée et lumineuse.",
        "Exprime-toi librement à travers l’art ou les mots.",
        "Offre-toi du temps ce week-end, rien que pour toi.",
        "Libère ta voix et amuse-toi, c’est bon pour le moral !",
        "Une sieste courte recharge ton énergie et ton esprit.",
        "Choisis un film positif et laisse-toi inspirer.",
        "Écris à ton futur toi pour te rappeler que tu avances.",
        "Savoure ton repas lentement, chaque bouchée est un cadeau.",
        "Un moment sincère avec une amie nourrit le cœur.",
        "Un bureau rangé favorise la clarté mentale et la concentration.",
        "Écoute les besoins de ton corps : repos, eau, douceur.",
        "Découvre une nouvelle passion ou activité amusante.",
        "Prends quelques minutes pour respirer et revenir au présent.",
        "Sois fière de toi, tu avances jour après jour. 🌷"
    )

    val images = listOf(
        R.drawable.jour1, R.drawable.jour2, R.drawable.jour3, R.drawable.jour4, R.drawable.jour5,
        R.drawable.jour6, R.drawable.jour7, R.drawable.jour8, R.drawable.jour9, R.drawable.jour10,
        R.drawable.jour11, R.drawable.jour12, R.drawable.jour13, R.drawable.jour14, R.drawable.jour15,
        R.drawable.jour16, R.drawable.jour17, R.drawable.jour18, R.drawable.jour19, R.drawable.jour20,
        R.drawable.jour21, R.drawable.jour22, R.drawable.jour23, R.drawable.jour24, R.drawable.jour25,
        R.drawable.jour26, R.drawable.jour27, R.drawable.jour28, R.drawable.jour29, R.drawable.jour30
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
