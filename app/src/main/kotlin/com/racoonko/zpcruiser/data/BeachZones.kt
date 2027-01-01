package com.racoonko.zpcruiser.data

data class BeachZone(
    val id: String,
    val name: String,
    val description: String,
    val safetyNote: String,
    val latitude: Double,
    val longitude: Double,
)

object BeachZones {
    val all: List<BeachZone> = listOf(
        BeachZone(
            id = "beach",
            name = "Nudapláž",
            description = "Hlavná nudistická pláž pri Zlatých Pieskoch. Ľudia sem chodia plávať, ležať a spoznávať sa.",
            safetyNote = "Verejný priestor. Drž hranice, súhlas a vlastné veci.",
            latitude = 48.1847,
            longitude = 17.1894,
        ),
        BeachZone(
            id = "grass",
            name = "Tráva pri vode",
            description = "Otvorený trávnatý pás pri jazere. Dobré miesto na deku, piknik a pokojný deň.",
            safetyNote = "Je tu vidno. Ak sa necítiš isto, presuň sa bližšie k ľuďom.",
            latitude = 48.1856,
            longitude = 17.1881,
        ),
        BeachZone(
            id = "woods",
            name = "Lesík",
            description = "Chodníky a tieň za plážou. Ľudia tadiaľ chodia na prechádzku.",
            safetyNote = "Menej prehľadné miesto. Choď s nabitým telefónom a maj únikovú cestu.",
            latitude = 48.1832,
            longitude = 17.1910,
        ),
        BeachZone(
            id = "camp-wc",
            name = "Kemp a WC",
            description = "Zázemie pri kempe: toalety, voda, viac pohybu ľudí.",
            safetyNote = "Viac svedkov aj personálu. Nenechávaj tašku bez dozoru.",
            latitude = 48.1864,
            longitude = 17.1922,
        ),
        BeachZone(
            id = "parking",
            name = "Príchod a parkovanie",
            description = "Miesto, kadiaľ sa na Zlaté Piesky prichádza a odchádza.",
            safetyNote = "Dohodni si odvoz alebo MHD skôr, ako vypadneš z pláže.",
            latitude = 48.1881,
            longitude = 17.1860,
        ),
    )

    fun byId(id: String): BeachZone = all.first { it.id == id }
}
