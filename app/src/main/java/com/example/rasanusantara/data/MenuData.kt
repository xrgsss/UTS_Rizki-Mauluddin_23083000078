package com.example.rasanusantara.data

import com.example.rasanusantara.model.MenuItem

object MenuData {
    val menuItems = listOf(
        MenuItem(
            id = "nasi_goreng_spesial",
            name = "Nasi Goreng Spesial",
            price = "Rp25.000",
            description = "Nasi goreng bumbu rempah dengan telur, ayam suwir, dan kerupuk.",
            image = "\uD83C\uDF5B",
            category = "Makanan Utama"
        ),
        MenuItem(
            id = "ayam_bakar_madu",
            name = "Ayam Bakar Madu",
            price = "Rp32.000",
            description = "Ayam bakar empuk dengan olesan madu, sambal, dan lalapan segar.",
            image = "\uD83C\uDF57",
            category = "Makanan Utama"
        ),
        MenuItem(
            id = "sate_ayam_madura",
            name = "Sate Ayam Madura",
            price = "Rp28.000",
            description = "Sate ayam berbumbu kacang khas Madura dengan lontong hangat.",
            image = "\uD83C\uDF62",
            category = "Makanan Utama"
        ),
        MenuItem(
            id = "es_teh_manis",
            name = "Es Teh Manis",
            price = "Rp8.000",
            description = "Teh manis dingin yang segar untuk menemani hidangan Nusantara.",
            image = "\uD83E\uDDCA",
            category = "Minuman"
        ),
        MenuItem(
            id = "jus_alpukat",
            name = "Jus Alpukat",
            price = "Rp15.000",
            description = "Jus alpukat lembut dengan susu cokelat dan es batu.",
            image = "\uD83E\uDD51",
            category = "Minuman"
        )
    )

    fun findMenuById(menuId: String): MenuItem? {
        return menuItems.find { it.id == menuId }
    }
}
