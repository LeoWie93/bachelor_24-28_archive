# Woche 6: Prototype
In dieser Woche betrachten wir das [Prototype-Pattern](https://de.wikipedia.org/wiki/Prototyp_(Entwurfsmuster)).
Das Prototype-Pattern ermöglicht das Erzeugen neuer Objekte, indem bestehende Instanzen kopiert (geklont) werden, statt sie über Konstruktoren neu zu erstellen. Dadurch können komplexe Objekte effizient dupliziert und zur Laufzeit flexibel variiert werden.


## Ressourcen
Ich werde am Dienstag in das Thema einführen und Code aus dem Projekt [06_Prototype1](06_Prototype1) zeigen. Wir werden dieses Thema nächste Woche vertiefen.

Unterlagen:
- [01_Prototype_Slides.pdf](https://gitlab.fhnw.ch/depa/hs25/06-prototype1/-/raw/main/resources/01_Prototype_Slides.pdf)
<!--
- [01_Prototype_Slides2.pdf](https://gitlab.fhnw.ch/depa/hs25/06-prototype1/-/raw/main/resources/01_Prototype_Slides2.pdf)
-->
- [02_Prototype_Script.pdf](https://gitlab.fhnw.ch/depa/hs25/06-prototype1/-/raw/main/resources/02_Prototype_Script.pdf)
- [03_AB_CloningImpl.pdf](https://gitlab.fhnw.ch/depa/hs25/06-prototype1/-/raw/main/resources/03_AB_CloningImpl.pdf)

Falls Sie das Arbeitsblatt _Implementation von clone()_ bereit gelöst haben, dann können Sie versuchen, das folgende 
Arbeitsblatt zu lösen. In diesem zweiten Arberitsblatt werden Ihre Java Kenntnisse in Bezug auf innere Klassen und
dem Prototype-Pattern getestet. Dieses Arbeitsblatt ist für den Detektiv in Ihnen vorgesehen! 
Es handelt sich dabei um ein freiwilliges Arbeitsblatt, nicht Prüfungsrelevant!

- [04_AB_Airplane.pdf](https://gitlab.fhnw.ch/depa/hs25/06-prototype1/-/raw/main/resources/AB_Airplane/AB_Airplane.pdf)


## Referenzen
- [GoF Design Patterns: 3.4 Prototype](https://ebookcentral.proquest.com/lib/fhnw/reader.action?docID=1939301&c=RVBVQg&ppg=126)
- [Design Patterns mit Java: Prototype](https://link.springer.com/chapter/10.1007/978-3-658-35492-3_17)


## Übung
In Übung 6 soll der Grafikeditor um die Funktionen Cut, Copy und Paste erweitert werden. Cut und Copy sollen jeweils auf die Selektion angewendet werden. Für die Copy und Paste Funktionalität muss jede Figur kopiert werden können. Dazu soll das Prototype Pattern (Cloning) verwendet werden.

Aufgabenblatt: [Uebung06_CopyPaste.pdf](https://gitlab.fhnw.ch/depa/hs25/06-prototype1/-/raw/main/assignment/Uebung06_CopyPaste.pdf)
<br>
Hinweise: [Uebung06_CopyPaste_Hinweise.pdf](https://gitlab.fhnw.ch/depa/hs25/06-prototype1/-/raw/main/assignment/Uebung06_CopyPaste_Hinweise.pdf)
<!--
<br>
Lösung: [Uebung06_CopyPaste_Solution.pdf](https://gitlab.fhnw.ch/depa/hs25/06-prototype1/-/raw/main/assignment/Uebung06_CopyPaste_Solution.pdf)
-->
