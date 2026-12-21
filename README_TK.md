# Offline Trading Analyzer — Android başlangyç taslamasy

## Näme bar?
- Android Compose interfeýsi
- Surat saýlamak
- OTC / REAL saýlamak
- 1M / 5M / 15M saýlamak
- Surat ölçegini barlamak
- GitHub Actions arkaly Debug APK ýygnamak

**Möhüm:** Bu başlangyç gurluş hakyky AI modelini, şem tanamagy ýa-da CALL/PUT çaklamasyny öz içine almaýar. Ol diňe surat importyny we taslamanyň ýygnalyşyny barlaýar. Hakyky çaklama goşulmazdan öň suratdan OHLC maglumatyny çykarmak we bellikli taryhy maglumatlar bilen model öwretmek gerek.

## GitHub arkaly APK ýygnamak
1. GitHub-da täze boş repository dörediň.
2. ZIP-i çykaryň.
3. Içindäki faýllary repository-niň esasy katalogyna ýükläň.
4. Commit edip `main` branch-a iberiň.
5. Repository-de **Actions** bölümine giriň.
6. `Build Android APK` workflow-y saýlaň we `Run workflow` basyň.
7. Build üstünlikli gutaranda workflow-yň netijesindäki **Artifacts** bölüminden `OfflineTradingAnalyzer-debug-apk` faýlyny ýükläň.
8. ZIP-i telefonda açyp, `app-debug.apk` faýlyny guruň. Android rugsat sorasa, şol faýl dolandyryjysyna install rugsadyny beriň.

## Build näsazlygy
Actions log-da ilkinji gyzyl `FAILURE` ýa-da `What went wrong` bölümindäki teksti göçürip alyň. Şol log arkaly düzedip bolýar.

## Paket
`com.offlinetrading.analyzer`
