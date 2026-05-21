package com.example.mycity.data

import com.example.mycity.model.Category
import com.example.mycity.model.Recommendation
import com.example.mycity.R

object ShanghaiData {
    val categories = listOf(
        Category("Кофейни"),
        Category("Рестораны"),
        Category("Парки")
    )

    val recommendations = listOf(
        Recommendation(
            1,
            "Mellower Coffee",
            "Кофейни",
            "Популярная кофейня с уютной атмосферой и отличным кофе. Адрес: Nanjing West Road.",
            R.drawable.ic_coffee,
            R.drawable.mellower_coffee
        ),
        Recommendation(
            2,
            "Seesaw Coffee",
            "Кофейни",
            "Современная кофейня с уникальными напитками. Адрес: Jing'an District.",
            R.drawable.ic_coffee,
            R.drawable.seesaw_coffee
        ),
        Recommendation(
            3,
            "Din Tai Fung",
            "Рестораны",
            "Известный ресторан с лучшими димсамами в Шанхае. Адрес: Xintiandi.",
            R.drawable.ic_restaurant,
            R.drawable.din_tai_fung
        ),
        Recommendation(
            4,
            "Lost Heaven",
            "Рестораны",
            "Ресторан с юньнаньской кухней и потрясающим интерьером. Адрес: The Bund.",
            R.drawable.ic_restaurant,
            R.drawable.lost_heaven
        ),
        Recommendation(
            5,
            "Century Park",
            "Парки",
            "Большой парк для прогулок и пикников. Адрес: Pudong.",
            R.drawable.ic_park,
            R.drawable.century_park
        ),
        Recommendation(
            6,
            "Fuxing Park",
            "Парки",
            "Исторический парк с красивыми садами. Адрес: Huangpu District.",
            R.drawable.ic_park,
            R.drawable.fuxing_park
        )
    )
}