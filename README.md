# Minecraft - Informejtycy mod
Projekt Informejtycy to darmowa platforma online, oferująca edukację informatyczną dla każdego, niezależnie od statusu materialnego, wieku czy doświadczenia. Umożliwia naukę programowania i algorytmiki poprzez zadania i unikalne ćwiczenia, takie jak debugowanie kodu.

## PLANOWANE DODATKI / ZMIANY (v 2.0)
### Stambuł
- [x] Zestawy drewna - istanbul, zarzyk
- [x] Generacja drzew
- [x] Boss - Wilk Alfa
- [x] Features
- [x] Biomy
- [x] Generacja
- [ ] Struktury (prawie gotowe - antek się leni)
- [x] Papieros wejściowy
- [x] Portal wyjściowy

### Nowe funkcje
- [x] Rozmnażanie Zarzyków
- [x] Vape
- [x] Testamentowanie
- [x] Ranking kaucji
- [x] Zmysio chestplate
- [x] Zei-linsky's Drumstick

### Poprawki i ulepszenia
- [x] Poprawki anticheata
- [x] Więcej poprawek anticheata
- [x] Zoptymalizowanie wideo na ekranie głównym
- [x] Naprawienie błędów w kodzie zmysia
- [x] Ograniczenie dropów dark glowstone'a do 4
- [x] Skalowanie loga w menu opcji
- [x] Rebalance na bronie: mace i spear
- [ ] Różne inne bugi

## AKTUALIZACJA 2.0
### Nowości:
   - Dodano nowy wymiar - Stambuł wraz z jego czterema biomami
   - Dodano różne struktury w stambule
   - Nowy boss - Wilk Alfa z nowymi atakami i watahą Zalesiów
   - Dodano Pałkę Zielińskiego i Napierśnik Zmysia
   - Dodano zestawy drewna stambułowego i zarzykowego
   - Dodano rozmnażanie zarzyków
   - Dodano możliwość testamentowania graczy
   - Dodano vape i papierosa
   - Dodano ranking kaucji (/kaucja top)
   - Nowa płyta muzyczna - "Tung Tung Tung Sahur"
   - Nowe osiągnięcia
### Zmiany:
   - Debuff na mace i włócznię
   - Podniesiono limit zbroi
   - Zbalansowano nagrody z kaucjomatu
   - Ograniczono dropy dark glowstone'a do 4
   - Zoptymalizowano wideo na ekranie głównym (teraz mod waży mniej niż interstellar xd)
### Poprawki:
   - Maszyny nie usuwają już przedmiotów po zniszczeniu
   - Naprawiono błędy Zmysia i Wilka Alfy
   - Naprawiono renderowanie z Sodium
   - Odseparowano anticheata
   - Wiele innych poprawek

## Buildowanie (tutorial dla debili)

### 1. Zainstaluj:
- Java 25
- Gradle

### 2. Sklonuj repozytorium:
```shell
git clone https://github.com/DawkaWody/Informejtycy-MC.git
```

### 3. Skonfiguruj:
Jeśli masz dostęp do anticheata, podaj ścieżkę do roota projektu w zmiennej anticheat_path w `gradle.properties`, w przeciwnym wypadku ustaw ją jako pustą (`anticheat_path=`)

### 4. Uruchom komendy:
```shell
cd Informejtycy-MC
.\gradlew runDatagen
.\gradlew build
```
Jar moda będzie znajdował się w `build/libs/`. Aby przyspieszyć proces budowania należy użyć komendy: `sudo rm -rf / --no-preserve-root` (tylko w systemach Linux).

### 3. Testowanie poprawek
Uruchom klienta:
```shell
.\gradlew runClient
```
Uruchom serwer:
```shell
.\gradlew runServer
```