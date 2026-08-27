# Woche 10: Algorithms 2

In dieser Woche betrachten wir Algorithmen für [verteilte Hashtabellen](https://de.wikipedia.org/wiki/Verteilte_Hashtabelle) (DHT = Distributed Hash Table) und sehen uns Implementierungen dieser Algorithmen mithilfe von [Akka](https://akka.io/) bzw. [Pekko](https://pekko.apache.org/) an.

Wir betrachten folgende Algorithmen:

1) DHT auf der Basis eines vollständigen Graphen
2) DHT auf der Basis eines Ringes
3) [Chord-Algorithmus](https://de.wikipedia.org/wiki/Chord)

## Vorbereitung
Um Dir den Stoff der Woche 12 anzueignen, sieh Dir bitte die folgenden Videos an und bearbeite das Arbeitsblatt [Chord](https://gitlab.fhnw.ch/ds/fs26/10-algorithms2/-/raw/main/resources/02_AB_Chord.pdf).

1. [Video 1](https://fhnw.zoom.us/rec/share/qKVTtOXh7j7bLs_gE8_BDHSS2Mt1wY4OZz2Ga8kG3NRembuThyZSP1FvTdhR429o.0Z69_zMaTrZgqmDX?startTime=1686120396000) (23 Min.) führt in die Grundidee verteilter Hashtabellen ein.


2. [Video 2](https://fhnw.zoom.us/rec/share/q4HJdx40Zp7UVBa8w8wQnwk0mv1MenTBp8bKMCFol8Vg3CyLNQS-V9oY0K0I8SZ8.Gvixpog62QQIxVwW?startTime=1686211937000) (23 Min.) zeigt, wie eine DHT mit einem vollständigen Graphen implementiert werden kann.

   **Bemerkung:** Im Projekt habe ich den Code auf das neue `switch` (Java 21) angepasst.
   Die Folien habe ich jedoch noch nicht angepasst, damit Video und Folien konsistent bleiben.


3. [Video 3](https://fhnw.zoom.us/rec/share/q4HJdx40Zp7UVBa8w8wQnwk0mv1MenTBp8bKMCFol8Vg3CyLNQS-V9oY0K0I8SZ8.Gvixpog62QQIxVwW?startTime=1686216462000) (27 Min.) zeigt, wie eine DHT mit einer Ring-Struktur implementiert werden kann.

   In dieser Implementierung verwende ich die Methoden `stash()` und `unstashAll()`, 
   um Meldungen zurückzustellen. Die Methode `unstashAll()` fügt die temporär im
   Stash-Buffer gespeicherten Meldungen in der Reihenfolge, in der sie gestasht wurden,
   *vor allen anderen noch nicht verarbeiteten Nachrichten* in die Mailbox ein.


4. [Video 4](https://fhnw.zoom.us/rec/share/eyfkuP5_VsEcym5Bi5G3wjZevvp_ePcL8D3Q2hi0J9rrcUu3V8q5SmUFkFMELDZ0.HGstZEmPoPp8s7n5?startTime=1686295126000) (28 Min.) erklärt, wie der Chord-Algorithmus funktioniert.

   An Position 9:56 habe ich die beiden Einträge in der Fingertabelle notiert,
   aber das sollte natürlich [32,43] heissen (und nciht [42,43]).


5. [Arbeitsblatt: Chord](https://gitlab.fhnw.ch/ds/fs26/10-algorithms2/-/raw/main/resources/02_AB_Chord.pdf):

   Bestimme (wie im vorherigen Video gezeigt) die Fingertabellen für alle Knoten und überlege Dir, wie der Lookup beim Knoten `N11` mit ID=11 für einen Schlüssel mit Hashcode 2 abläuft (diesen Lookup habe ich im Video 4 eben gezeigt).
   
   Als nächstes wird der Knoten `N40` (mit ID=40) eingefügt. Überlege Dir, welche Fingertabellen dadurch angepasst werden müssen, und prüfe insbesondere, ob der Lookup auch dann noch funktioniert, wenn die Fingertabellen noch nicht angepasst sind. Bestimme dazu den Pfad, der beim Lookup von `N4` für einen Schlüssel mit Hashcode 42 durchlaufen wird.


6. [Video 5](https://fhnw.zoom.us/rec/share/eyfkuP5_VsEcym5Bi5G3wjZevvp_ePcL8D3Q2hi0J9rrcUu3V8q5SmUFkFMELDZ0.HGstZEmPoPp8s7n5?startTime=1686296932000) (7 Min) zeigt die [Lösung](https://gitlab.fhnw.ch/ds/fs26/10-algorithms2/-/raw/main/resources/02_AB_Chord_Loesung.pdf) des Chord Arbeitsblatts.


7. [Video 6](https://fhnw.zoom.us/rec/share/eyfkuP5_VsEcym5Bi5G3wjZevvp_ePcL8D3Q2hi0J9rrcUu3V8q5SmUFkFMELDZ0.HGstZEmPoPp8s7n5?startTime=1686297479000) (20 Min) erläutert die Implementierung des Chord-Algorithmus mit Pekko und spielt die Beispiele aus dem Arbeitsblatt durch.

   Vielleicht noch folgende Ergänzung:
   Bei den Kommandos `put` und `get` wird jeweils der 
   Hashcode des Schlüssels berechnet, um nach dem zuständigen Knoten zu suchen. Beim 
   Kommando `path` hingegen ist das Argument gerade der Hashcode, d.h. der Befehl
   `path 42` in der Konsole gibt den Pfad aus der verwendet wird, wenn nach einem 
   Wert gesucht wird, dessen Schlüssel den Hashcode 42 hat, d.h. das Argument wird
   dabei nicht als Schlüssel, sondern als Hashwert interpretiert.


## Unterlagen
Folgende Unterlagen stehen im Verzeichnis [resources] zur Verfügung:

- [Folien: Algorithmen 2](https://gitlab.fhnw.ch/ds/fs26/10-algorithms2/-/raw/main/resources/01_Algorithms2.pdf)

- [Paper: Chord: A Scalable Peer-to-peer Lookup Protocol for Internet Applications](https://gitlab.fhnw.ch/ds/fs26/10-algorithms2/-/raw/main/resources/paper-ton.pdf)

- [Arbeitsblatt: Chord](https://gitlab.fhnw.ch/ds/fs26/10-algorithms2/-/raw/main/resources/02_AB_Chord.pdf)


## Ressourcen
Im Netz findest Du folgende Informationen:

- [Chord-Algorithmus](https://de.wikipedia.org/wiki/Chord)
- [Chord: A Scalable Peer-to-peer Lookup Service for Internet Applications](https://dl.acm.org/doi/pdf/10.1145/964723.383071)


## Übung
Ich werde in Woche 10 auch Übung 7 (Akka) besprechen. Die Folien dazu findest Du ab Montag auch im Verzeichnis [assignment](assignment).

<!--
- [Übung 7: Besprechung](https://gitlab.fhnw.ch/ds/fs26/10-algorithms2/-/raw/main/assignment/04_Uebung07_Loesung.pdf)
-->