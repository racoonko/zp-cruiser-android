package com.racoonko.zpcruiser.data

import java.time.LocalDate
import java.time.Month
import java.time.ZoneId

object BeachInfo {
    const val NAME = "Zlaté Piesky"
    const val ADDRESS = "Cesta na Senec 2, 821 04 Bratislava"
    const val LATITUDE = 48.1847
    const val LONGITUDE = 17.1894
    const val RECEPTION_PHONE = "+421910136385"
    const val RECEPTION_PHONE_DISPLAY = "+421 910 136 385"
    const val EMAIL = "zlatepiesky@starz.sk"
    const val OPERATOR = "STaRZ – Správa telovýchovných a rekreačných zariadení Bratislavy"
    const val MAPS_URL = "https://maps.google.com/?q=48.1847,17.1894"
    const val OFFICIAL_URL = "https://bratislava.sk/vzdelavanie-a-volny-cas/starz/prevadzky-sportoviska/az-zlate-piesky"

    val zone: ZoneId = ZoneId.of("Europe/Bratislava")

    fun today(): LocalDate = LocalDate.now(zone)

    fun isSummerSeason(date: LocalDate = today()): Boolean {
        val month = date.month
        return month == Month.JUNE || month == Month.JULY || month == Month.AUGUST || month == Month.SEPTEMBER
    }

    fun areaHoursLabel(date: LocalDate = today()): String {
        return if (isSummerSeason(date)) {
            "Areál: 9:00 – 22:00 (letná sezóna jún – september)"
        } else {
            "Areál: 9:00 – 18:00 (mimo sezóny, bez osvetlenia)"
        }
    }

    fun bathingLabel(date: LocalDate = today()): String {
        return if (isSummerSeason(date)) {
            "Kúpalisko: zvyčajne 9:00 – 19:00, v tom čase je vodná záchranná služba. Presný začiatok sezóny vyhlasuje STaRZ."
        } else {
            "Mimo letnej sezóny je areál prístupný ako park. Kúpanie je na vlastnú zodpovednosť, záchranná služba nie je v prevádzke."
        }
    }

    val placeDescription =
        "Zlaté Piesky sú prírodné jazero a športovo-rekreačný areál v bratislavskom Ružinove. " +
            "Nájdete tu piesočnaté a trávnaté pláže, športoviská, požičovňu plavidiel, kemping a občerstvenie. " +
            "Vstup do areálu je bez vstupného; počas letnej kúpacej sezóny sa na kúpalisko platí vstupné."

    val whatToBring = listOf(
        "Plavky a uterák, ak plánujete kúpanie",
        "Pitnú vodu a ľahké občerstvenie",
        "Ochranu pred slnkom: krém, pokrývku hlavy, okuliare",
        "Pevnejšiu obuv na štrk a trávu",
        "Hotovosť alebo kartu na vstupné, parkovanie a občerstvenie",
        "Vrecko na vlastný odpad",
    )

    val transport =
        "Električka 4 a autobusy 53, 56, 57 a 65, zastávka Zlaté piesky. " +
            "Autom: platené parkovisko pri areáli, Cesta na Senec 2."

    val facilities = listOf(
        Facility("Prezliekarne a sprchy", "Počas letnej kúpacej sezóny sú v prevádzke prezliekarne, šatne a sprchy. Mimo sezóny bývajú hygienické zariadenia v obmedzenom režime; v zime nemusia byť v prevádzke."),
        Facility("Toalety", "Hygienické zariadenia sú na pláži. Pri nepriaznivom počasí v sezóne ostávajú v prevádzke aspoň hlavné toalety."),
        Facility("Prvá pomoc a vodná záchrana", "Počas prevádzkovej doby kúpaliska je na pláži vodná záchranná a zdravotná služba. Mimo nej volajte 112."),
        Facility("Občerstvenie", "V areáli sú reštaurácie, bufety a stánky. Prevádzku určujú nájomcovia."),
        Facility("Šport", "Tenis, plážový volejbal, petang, futbal, stolný tenis, detské ihriská a požičovňa vodných plavidiel."),
        Facility("Ubytovanie", "Autokemping, bungalovy a chatky. Rezervácie a recepcia kempingu sú oddelené od vstupu na kúpalisko."),
        Facility("Parkovanie a prístup", "Platené parkovisko, bezbariérový prístup do areálu. Parkujte len na vyhradených miestach."),
        Facility("Pitná voda", "V areáli sú pitné fontánky; v lete si berte vlastnú fľašu."),
    )

    val lakeSafety = listOf(
        "Kúpte sa len tam, kde je to povolené. Neplavci a slabší plavci patria do časti chránenej bójami a záchrannou službou.",
        "Deti do 8 rokov môžu areál navštevovať len v sprievode rodiča alebo inej zodpovednej osoby.",
        "Nekúpte sa pod vplyvom alkoholu ani iných omamných látok.",
        "Pri vetre alebo búrke nevstupujte do vody a nezdržujte sa pod stromami.",
        "Neskáčte do vody z neznámych miest. Jazero je štrkovisko s nerovnomernou hĺbkou.",
        "Plavidlá nepatria do priestoru vyznačeného na kúpanie.",
        "Psy a iné zvieratá do areálu kúpaliska nepatria.",
        "Vstup na zamrznutú hladinu je na vlastnú zodpovednosť a nie je to klzisko s dozorom.",
        "Ak niekoho vidíte v ťažkostiach vo vode, volajte 112 a upozornite plavčíka, ak je v službe.",
    )

    val naturistNotice =
        "Na východnom brehu jazera, mimo plateného areálu kúpaliska, je nudistická pláž. " +
            "Táto časť je určená dospelým. Rešpektujte súkromie ostatných, pravidlá slušného správania a pokyny správcu. " +
            "Na tejto pláži nie je záchranná služba kúpaliska; kúpanie je na vlastnú zodpovednosť."
}

data class Facility(
    val title: String,
    val detail: String,
)
