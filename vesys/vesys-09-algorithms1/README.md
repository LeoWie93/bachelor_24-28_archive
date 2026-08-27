# Woche 09: Algorithms 1
Diese Woche starten wir mit einfachen verteilten Algorithmen, die wir mit Hilfe von [Akka](https://akka.io/) implementieren.
In den folgenden Videos erkläre ich grundlegende verteilte Algorithmen.
Neben dem GCD-Algorithmus, den wir bereits in der ersten Woche kennengelernt haben, werden wir uns die folgenden Algorithmen anschauen:

1) Echo-Algorithmus
2) Auswahl-Algorithmus


## Vorbereitung
Um Dir den Stoff der Woche 09 anzueignen, bitte ich Dich, die folgenden Videos anzusehen und das Arbeitsblatt [Akka](https://gitlab.fhnw.ch/ds/fs26/09-algorithms1/-/raw/main/resources/02_AB_Algorithms.pdf) zu bearbeiten.

1. [Video 1](https://fhnw.zoom.us/rec/share/gb1qEBP855uBlGynxcgB0B2MaTuHZpD0OvocyvVyaJX-5KazvrjuaH8izYhYRQE0.2OYBJBbY8KLFS7Kl?startTime=1685513205000) (40 Min) führt in die Grundidee verteilter Algorithmen ein und demonstriert diese im Kontext des GDC-Algorithmus, den wir bereits in der ersten Woche besprochen haben.
   
   Bemerkung: Im Projekt `09_Algorithms1` habe ich den GCD-Aktor neu mit Hilfe der neuen Switch-Anweisung umformuliert, 
   und den Wert `n` wieder als `int`-Variable und nicht als `BigInteger` gespeichert.


2. [Video 2](https://fhnw.zoom.us/rec/share/gb1qEBP855uBlGynxcgB0B2MaTuHZpD0OvocyvVyaJX-5KazvrjuaH8izYhYRQE0.2OYBJBbY8KLFS7Kl?startTime=1685518705000) (30 Min) erklärt die Grundidee von Echo- oder Wellenalgorithmen. Als Beispiel wird der Spannbaum eines Graphen berechnet.


3. [Arbeitsblatt Algorithmen: Echo](https://gitlab.fhnw.ch/ds/fs26/09-algorithms1/-/raw/main/resources/02_AB_Algorithms.pdf)

   Führe das Programm `EchoTest` aus und bestimme anhand der Ausgabe den erzeugten Spannbaum.
   Trage Deine Lösung als Baum in das bereitgestellte [GoogleDocs-Dokument](https://go.fhnw.ch/8r5Qxn) ein.
   Falls Deine Lösung bereits als Variante eingetragen ist, dann führe das Programm erneut aus, bis Du eine Variante findest, die noch nicht eingetragen ist.

   In einem nächsten Schritt soll dieses Echo-Beispiel so abgeändert werden, dass die Anzahl der Knoten des Graphen berechnet und als Ergebnis zurückgegeben wird. Als weiteren Ausbauschritt soll der erzeugte Spannbaum als Ergebnis zurückgegeben werden.

   Falls Du das Programm `EchoTest` in IntelliJ nicht starten kannst, findest Du weiter unten Bemerkungen zu IntelliJ.
   

4. [Video 3](https://fhnw.zoom.us/rec/share/gb1qEBP855uBlGynxcgB0B2MaTuHZpD0OvocyvVyaJX-5KazvrjuaH8izYhYRQE0.2OYBJBbY8KLFS7Kl?startTime=1685520635000) (6 Min) zeigt die Lösung der ersten Aufgabe aus dem Arbeitsblatt: Zählen der Anzahl Knoten in einem Graphen.


5. [Video 4](https://fhnw.zoom.us/rec/share/pfGZzOLxXKYDoLr7qcwVuUOgWglFntxjbgk9rq97Fw4b1BAO8DB0Rew_1yjGEs71.bcvKhz8b00fUjkN0?startTime=1685571698000) (30 Min) erklärt die Grundidee von Wahlalgorithmen an Hand einer einfachen Token-basierten Lösung.

6. [Arbeitsblatt Algorithmen: Election](https://gitlab.fhnw.ch/ds/fs26/09-algorithms1/-/raw/main/resources/02_AB_Algorithms.pdf)

   Ergänze den Election-Algorithmus so, dass die Anzahl der verschickten `Token`-Meldungen gezählt und am Ende ausgegeben wird. Überlege Dir danach, wieviele Meldungen im schlimmsten Fall in einem Ring mit `n` Knoten übertragen werden, und versuche dann diesen Fall in Deinem  Programm zu erzeugen. Die Anzahl der verschickten `Token`-Meldungen, die von Deinem Programm gezählt werden, sollten dann auch Deiner Vorhersage entsprechen.

<!--
7. Falls Du das noch nicht gemacht hast, dann fülle bitte die Fragen der Unterrichtsevaluation aus.
   Es haben aktuell fast 50% der Studierenden ein Feedback gegeben. Besten Dank!
-->

## Bemerkungen zu IntelliJ

_IntelliJ & Gradle:_
   
Unter File->Settings -> "Build, Execution, Depolyment" => Build Tools => Gradle
kannst Du einstellen, ob die Programme mit Gradle gestartet werden sollen oder mit IntelliJ IDEA. Ich habe das Gefühl, dass die Programme schneller starten, wenn diese mit IntelliJ IDEA gestartet werden.



## Unterlagen
Folgende Unterlagen findest Du im Verzeichnis [resources](resources):

- [Folien: Algorihmen 1](https://gitlab.fhnw.ch/ds/fs26/09-algorithms1/-/raw/main/resources/01_Algorithms.pdf)

- [Arbeitsblatt: Algorithmen](https://gitlab.fhnw.ch/ds/fs26/09-algorithms1/-/raw/main/resources/02_AB_Algorithms.pdf)


## Ressourcen
Auf dem Netz findest Du folgende Informationen:

- [Akka](https://akka.io/): Akka Homepage
- [Apache Pekko](https://pekko.apache.org/): Fork von Akka 2.6.x unter der Apache 2.0 Lizenz
- [Leader Election](https://en.wikipedia.org/wiki/Leader_election)
- [Hirschberg–Sinclair algorithm](https://dl.acm.org/doi/pdf/10.1145/359024.359029) Election-Algorithmus mit Aufwand O(n*log(n))

## Übung
Ich werde in Woche 09 auch Übung 6 (RabbitMQ) besprechen. Die Folien dazu findest Du ab Montag im Verzeichnis [assignment](assignment).

<!--
- [Übung 5: Besprechung](https://gitlab.fhnw.ch/ds/fs26/09-algorithms1/-/raw/main/resources/03_Uebung05_Loesung.pdf)
-->