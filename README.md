# Zlaté Piesky

Sprievodca verejným jazerom a rekreačným areálom **Zlaté Piesky** v Bratislave. Aplikácia ukazuje praktické informácie na dnešný deň, mapu s navigáciou, služby areálu a bezpečnosť pri vode.

Nie je to oficiálna aplikácia STaRZ. Hodiny, vstupné a prevádzku vždy overte u správcu areálu.

## Čo aplikácia obsahuje

- **Dnes** — sezóna a otváracie hodiny, počasie pri jazere (Open-Meteo, bez API kľúča), čo si zbaliť, doprava
- **Mapa** — poloha Zlatých pieskov, navigácia a zdieľanie adresy areálu
- **Služby** — hygienické zázemie, prvá pomoc, šport, občerstvenie, parkovanie, kontakt
- **Bezpečnosť** — vytáčanie 112 / 155, pravidlá kúpania, upozornenie, že nudistická pláž je pre dospelých

Rozhranie je v slovenčine.

## Mapy a kľúč API

Predvolene sa mapa kreslí cez OpenStreetMap (osmdroid), takže na spustenie netreba Google kľúč.

Ak chcete Google Maps:

1. Vytvorte kľúč Maps SDK for Android v Google Cloud Console.
2. Obmedzte ho na `applicationId` `com.racoonko.zlatepiesky` a SHA-1 podpisového certifikátu.
3. Skopírujte `local.properties.example` na `local.properties` (súbor je v `.gitignore`).
4. Doplňte `sdk.dir` a `MAPS_API_KEY=...`.
5. Znova zostavte aplikáciu. Kľúč sa číta len z `local.properties` alebo z premennej prostredia `MAPS_API_KEY`. Do zdrojového kódu ho nedávajte.

## Zostavenie

Potrebujete JDK 17+ a Android SDK 36.

```bash
cp local.properties.example local.properties
# upravte sdk.dir
./gradlew :app:assembleDebug
```

Debug APK: `app/build/outputs/apk/debug/app-debug.apk`.

## Čo ešte treba pred nahraním do Play Console

Tento repozitár aplikáciu do Google Play **nenahráva**. Pred odoslaním treba:

1. **Podpis** — vytvoriť upload keystore, uložiť ho mimo gitu a nastaviť Play App Signing. Release AAB: `./gradlew :app:bundleRelease` po doplnení podpisovej konfigurácie.
2. **Store listing** — názov, krátky a dlhý popis, snímky obrazovky, ikona 512×512, feature graphic. Popis má predstaviť verejného sprievodcu jazerom a areálom.
3. **Privacy policy URL** — verejná stránka, ktorá popíše, že aplikácia nezbiera osobné údaje, nežiada polohu a počasie berie pre súradnice jazera.
4. **Cieľová skupina a obsah** — vekové hodnotenie podľa Play. Nudistická pláž je v aplikácii spomenutá vecne ako pravidlo miesta pre dospelých.
5. **Kontakt vývojára** a prípadne Data safety formulár: žiadne zbierané údaje, INTERNET len na mapu a počasie.
6. Overiť aktuálne hodiny, cenník a prevádzkový poriadok STaRZ pred vydaním.

`allowBackup` je vypnuté. Aplikácia nežiada `ACCESS_FINE_LOCATION` ani `CALL_PHONE`; tiesňové číslo sa otvára cez `ACTION_DIAL`.
