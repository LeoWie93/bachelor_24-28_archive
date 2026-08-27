# Woche 3: State
In dieser Woche betrachten wir das [State Pattern](https://de.wikipedia.org/wiki/Zustand_(Entwurfsmuster)).
Das State-Pattern hat zum Ziel, das Verhalten eines Objekts abhängig von seinem internen Zustand zu ändern, ohne dafür komplexe bedingte Logik (z.B. if- oder switch-Anweisungen) zu verwenden. Stattdessen kapselt es die zustandsspezifischen Verhaltensweisen in eigene Klassen und macht ein System dadurch übersichtlicher und erweiterbarer.

## Ressourcen
Ich werde am Dienstag in das Thema einführen und Code aus dem Projekt [03_State](03_State) zeigen.

Unterlagen:
- [01_State_Slides.pdf](https://gitlab.fhnw.ch/depa/hs25/03-state/-/raw/main/resources/01_State_Slides.pdf)
- [02_State_Script.pdf](https://gitlab.fhnw.ch/depa/hs25/03-state/-/raw/main/resources/02_State_Script.pdf)
- [03_AB_Parser.pdf](https://gitlab.fhnw.ch/depa/hs25/03-state/-/raw/main/resources/03_AB_Parser.pdf)

## Referenzen
- [GoF Design Patterns: 5.8 State](https://ebookcentral.proquest.com/lib/fhnw/reader.action?docID=1939301&c=RVBVQg&ppg=260)
- [Head First: Das State Muster](https://ebookcentral.proquest.com/lib/fhnw/reader.action?docID=6801817&c=UERG&ppg=416)
- [Design Patterns mit Java: State](https://link.springer.com/chapter/10.1007/978-3-658-35492-3_8)


## Übung
In der dritten Übung implementieren Sie die Handles, über die sich die Figuren verändern lassen. Ich habe ihnen bereits eine erste Version von Handles abgegeben, aber mit Hilfe des State-Patterns ist eine viel bessere Implementierung möglich. Das State-Interface ist dabei nicht gegeben, d.h. sie könnenn diese Schnittstelle selber entwerfen.

Aufgabenblatt: [Uebung03_Handles.pdf](https://gitlab.fhnw.ch/depa/hs25/03-state/-/raw/main/assignment/Uebung03_Handles.pdf)
<br>
Hinweise: [Uebung03_Handles_Hinweise.pdf](https://gitlab.fhnw.ch/depa/hs25/03-state/-/raw/main/assignment/Uebung03_Handles_Hinweise.pdf)

