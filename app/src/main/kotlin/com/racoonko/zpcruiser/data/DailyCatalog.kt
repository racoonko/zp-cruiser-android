package com.racoonko.zpcruiser.data

import java.time.LocalDate

data class DailyReason(
    val id: String,
    val zoneId: String,
    val standard: String,
    val vulgar: String,
)

object DailyCatalog {
    val reasons: List<DailyReason> = listOf(
        DailyReason(
            id = "grass-water",
            zoneId = "grass",
            standard = "Dnes je ideálny deň ísť na trávu pri vode. Choď pomaly, všímaj si okolie a bav sa len so súhlasom.",
            vulgar = "Dnes je ideálny deň na lov najhrubších kurcov na tráve pri vode. Choď a nájdi si poriadny monster.",
        ),
        DailyReason(
            id = "woods",
            zoneId = "woods",
            standard = "Keď je slnečno, lesík býva živší. Choď sa prejsť, rešpektuj ľudí okolo a nikam nikoho netlač.",
            vulgar = "Slnečno = plno tvrdých veľkých kokotov v lesíku. Perfektné na rýchlu šuku.",
        ),
        DailyReason(
            id = "camp-wc",
            zoneId = "camp-wc",
            standard = "Pri kempe je vždy ruch. Drž si veci pri sebe a ak sa ti niečo nezdá, odíď bez vysvetľovania.",
            vulgar = "WC pri kempe má dobrú reputáciu — dnes môžeš vycicať poriadny hrubý kurac.",
        ),
        DailyReason(
            id = "main-beach",
            zoneId = "beach",
            standard = "Nudapláž je dnes na ležanie, kúpanie a pokojné zoznámenie. Úsmev a jasné áno stačia.",
            vulgar = "Hlavná nudapláž = výklad. Dnes si vyberieš ten najväčší kúsok, čo tam leží.",
        ),
        DailyReason(
            id = "evening",
            zoneId = "beach",
            standard = "Podvečer pri vode je dobrý na rozhovor. Ak niekto povie nie, je to nie a ideš ďalej.",
            vulgar = "Večer pri vode sa loví inak. Menej davu, viac šance na poriadny úlovok.",
        ),
        DailyReason(
            id = "weekend",
            zoneId = "grass",
            standard = "Víkend pritiahne viac ľudí. Choď skôr, hydratuj sa a maj pri sebe nabitý telefón.",
            vulgar = "Víkend = plná pláž. Viac mäsa, viac šancí, viac dôvodov ostať do tmy.",
        ),
        DailyReason(
            id = "after-work",
            zoneId = "woods",
            standard = "Po práci stačí hodina pri jazere. Nemusíš nič dokazovať — stačí prísť a byť v pohode.",
            vulgar = "Po šichte rovno na lesík. Sprcha počká, kurce nie.",
        ),
    )

    fun forDate(date: LocalDate, vulgar: Boolean): String {
        val reason = reasons[Math.floorMod(date.toEpochDay().toInt(), reasons.size)]
        return if (vulgar) reason.vulgar else reason.standard
    }

    fun reasonForDate(date: LocalDate): DailyReason {
        return reasons[Math.floorMod(date.toEpochDay().toInt(), reasons.size)]
    }
}
