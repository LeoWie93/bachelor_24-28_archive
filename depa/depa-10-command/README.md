# Woche 10: Command
Das [Command-Pattern](https://de.wikipedia.org/wiki/Kommando_(Entwurfsmuster)) kapselt eine Aktion als eigenständiges Objekt, um Aufrufer und Ausführenden voneinander zu entkoppeln. Dadurch können Befehle flexibel gespeichert, protokolliert, rückgängig gemacht oder in Warteschlangen verarbeitet werden. Wir verwenden das Command-Pattern in JDraw um Undo/Redo zu implementieren.

## Ressourcen
Ich werde am Dienstag in das Thema einführen und Code aus dem Projekt [10_Command](10_Command) zeigen. In einem Arbeitsblatt werden wir das Command-Pattern im Kontext eines Tutle-Editors anwenden.

Unterlagen:
- [01_Command_Slides.pdf](https://gitlab.fhnw.ch/depa/hs25/10-command/-/raw/main/resources/01_Command_Slides.pdf)
- [02_AB_Logo_Undo.pdf](https://gitlab.fhnw.ch/depa/hs25/10-command/-/raw/main/resources/02_AB_Logo_Undo.pdf)

- [script1.txt](https://gitlab.fhnw.ch/depa/hs25/10-command/-/raw/main/resources/script1.txt)
- [script2.txt](https://gitlab.fhnw.ch/depa/hs25/10-command/-/raw/main/resources/script2.txt)


## Referenzen
- [GoF Design Patterns: 5.2 Command (Befehl)](https://ebookcentral.proquest.com/lib/fhnw/reader.action?docID=1939301&c=RVBVQg&ppg=217)
- [Head First: Das Command Muster](https://ebookcentral.proquest.com/lib/fhnw/reader.action?docID=6801817&c=UERG&ppg=225)
- [Design Patterns mit Java: Command](https://link.springer.com/chapter/10.1007/978-3-658-35492-3_9)
- [Patterns kompakt: Kapitel 3.1 (Command)](https://link.springer.com/chapter/10.1007/978-3-658-43234-8_3#Sec1)

## Übung
In Übung 8 soll der Grafikeditor mit Undo/Redo-Funktionalität erweitert werden. Dazu müssen alle Operationen wie das Einfügen und Löschen einer Figur sowie das Verschieben und Skalieren einer Figur als Kommandos bereitgestellt werden.

Aufgabenblatt: [Uebung08_UndoRedo.pdf](https://gitlab.fhnw.ch/depa/hs25/10-command/-/raw/main/assignment/Uebung08_UndoRedo.pdf)
<br>
Hinweise: [Uebung08_UndoRedo_Hinweise.pdf](https://gitlab.fhnw.ch/depa/hs25/10-command/-/raw/main/assignment/Uebung08_UndoRedo_Hinweise.pdf)
<!--
<br>
Lösung: [Uebung08_UndoRedo_Solution.pdf](https://gitlab.fhnw.ch/depa/hs25/10-command/-/raw/main/assignment/Uebung08_UndoRedo_Solution.pdf)
-->
