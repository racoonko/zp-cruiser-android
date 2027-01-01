# ZP Cruiser

Denný sprievodca pre dospelých na Zlaté Piesky (nudapláž, Bratislava).

Aplikácia je len pre ľudí od 21 rokov. Súhlas je povinný. Verejný sex môže byť nezákonný — appka naň nevyzýva.

## Funkcie

- Denný dôvod ísť na pláž, s voliteľným vulgárnym režimom
- Mapa zón Zlatých Pieskov (otvára sa v mapovej aplikácii, bez Google Maps API kľúča)
- Súkromný denník uložený len v telefóne
- Bezpečnosť: SOS 112, odoslanie polohy, rýchly odchod do kalkulačky
- Denná pripomienka
- Veková brána 21+

## Build

Potrebuješ JDK 17+ a Android SDK 36.

```bash
./gradlew testDebugUnitTest assembleDebug
```

Debug APK vznikne v `app/build/outputs/apk/debug/app-debug.apk`.

## Súkromie

Denník, vekové potvrdenie a nastavenia ostávajú v zariadení. Appka nemá účet ani server.
