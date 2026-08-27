# Woche 11: Algorithms 3 und Abschluss

In dieser Woche betrachten wir [Snapshot Algorithmen](https://de.wikipedia.org/wiki/Schnappschussalgorithmus) um in einem verteilten System einen konsistenten Zustand zu speichern. Wir sehen uns dabei die Implementierung des [Chandy-Lamport Algorithmus](https://de.wikipedia.org/wiki/Chandy-Lamport-Algorithmus) in [Pekko](https://pekko.apache.org/) an.

Zudem werden wir das Modul "Verteilte Systeme" abschliessen und nochmals die verschiedenen Lösungen der Bank-Übung untereinander vergleichen.

## Vorbereitung
Um Dir den Stoff der Woche 11 anzueignen, sieh Dir bitte die folgenden Videos an.

1. [Video 1](https://fhnw.zoom.us/rec/share/qvdxPtW_sI9r8X4gNlMDzYaQz1OGE57YO84GD2ekTOrogtTDL1kKuzN0oQwmiZxP.7n1sUvPwzOG8SHTn?startTime=1779048232000) (23 Min.) führt in das Modell ein und erklärt unterschiedliche Delivery Garantien.

2. [Video 2](https://fhnw.zoom.us/rec/share/qvdxPtW_sI9r8X4gNlMDzYaQz1OGE57YO84GD2ekTOrogtTDL1kKuzN0oQwmiZxP.7n1sUvPwzOG8SHTn?startTime=1779049727000) (22 Min.) erklärt, was ein Snapshot
ist und wozu er verwendet werden kann.

3. [Video 3](https://fhnw.zoom.us/rec/share/qvdxPtW_sI9r8X4gNlMDzYaQz1OGE57YO84GD2ekTOrogtTDL1kKuzN0oQwmiZxP.7n1sUvPwzOG8SHTn?startTime=1779051641000) (39 Min.) erklärt, wie der Chandy-Lamport Algorithmus funktioniert.

4. [Video 4](https://fhnw.zoom.us/rec/share/qvdxPtW_sI9r8X4gNlMDzYaQz1OGE57YO84GD2ekTOrogtTDL1kKuzN0oQwmiZxP.7n1sUvPwzOG8SHTn?startTime=1779054019000) (12 Min.) zeigt den Ablauf
des Chandy-Lamport Algorithmus an einem Beispiel.

   Das Resultat dieses Ablaufs steht im Verzeichnis [resources](resources) unter dem Namen 
   [chandy-lamport-example.pdf](https://gitlab.fhnw.ch/ds/fs26/11-algorithms3/-/raw/main/resources/chandy-lamport-example.pdf) zur Verfügung.

   Dieses Beispiel habe ich dem Beitrag [An example run of the Chandy-Lamport snapshot algorithm](https://decomposition.al/blog/2019/04/26/an-example-run-of-the-chandy-lamport-snapshot-algorithm/) entnommen.

## Unterlagen
Folgende Unterlagen stehen im Verzeichnis [resources](resources) Verfügung:

- [Folien: Algorithmen 3](https://gitlab.fhnw.ch/ds/fs26/11-algorithms3/-/raw/main/resources/01_Algorithms3.pdf)
- [Beispielablauf](https://gitlab.fhnw.ch/ds/fs26/11-algorithms3/-/raw/main/resources/chandy-lamport-example.pdf)
- [Folien: Summary](https://gitlab.fhnw.ch/ds/fs26/11-algorithms3/-/raw/main/resources/02_Summary.pdf)

<!--
- [Unterrichtsevaluation (Montag)](https://gitlab.fhnw.ch/ds/fs26/11-algorithms3/-/raw/main/resources/2025_FS-vesys_6Ibb1.pdf)
- [Unterrichtsevaluation (Mittwoch)](https://gitlab.fhnw.ch/ds/fs26/11-algorithms3/-/raw/main/resources/2025_FS-vesys_4Ia.pdf)
-->


## Ressourcen
Im Netz findest Du folgende Informationen:

- [Chandy-Lamport-Algorithmus](https://de.wikipedia.org/wiki/Chandy-Lamport-Algorithmus)
- [Distributed Snapshots: Determining Global States of a Distributed System ](https://dl.acm.org/doi/pdf/10.1145/214451.214456)

