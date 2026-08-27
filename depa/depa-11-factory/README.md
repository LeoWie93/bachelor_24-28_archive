# Woche 11: Factory
Das Factory-Pattern kapselt die Objekterzeugung, so dass Client-Code nicht konkrete Klassen direkt instanziiert. Man unterscheidet dabei unterschiedliche Varianten:
Die [Factory Method](https://de.wikipedia.org/wiki/Fabrikmethode) verlagert die Entscheidung, welche konkreten Klassen erzeugt werden, in Unterklassen, während die [Abstract Factory](https://de.wikipedia.org/wiki/Abstrakte_Fabrik) ganze Familien zusammengehöriger Objekte bereitstellt, ohne konkrete Typen offenzulegen. [Dependency Injection](https://de.wikipedia.org/wiki/Dependency_Injection) verfolgt ein ähnliches Ziel der Entkopplung, überlässt die Objekterzeugung jedoch einem Container, der Abhängigkeiten automatisch bereitstellt, statt dass der Code selbst eine Factory aufruft.

## Ressourcen
Ich werde am Dienstag dieses Muster anhand der drei Varianten "Factory Method", "Abstract Factory" und "Dependency Injection" vorstellen. Wir werden diese Themen mit Arbeitsblättern vertiefen und dabei auf den Code im Projekt [11_Factory](11_Factory) bezug nehmen.

Unterlagen:
- [01_Factory_Slides.pdf](https://gitlab.fhnw.ch/depa/hs25/11-factory/-/raw/main/resources/01_Factory_Slides.pdf)
- [02_Factory_Script.pdf](https://gitlab.fhnw.ch/depa/hs25/11-factory/-/raw/main/resources/02_Factory_Script.pdf)
- [03_AB_Factory_Method.pdf](https://gitlab.fhnw.ch/depa/hs25/11-factory/-/raw/main/resources/03_AB_Factory_Method.pdf)
- [04_AB_Abstract_Factory.pdf](https://gitlab.fhnw.ch/depa/hs25/11-factory/-/raw/main/resources/04_AB_Abstract_Factory.pdf)
- [05_AB_Spring.pdf](https://gitlab.fhnw.ch/depa/hs25/11-factory/-/raw/main/resources/05_AB_Spring.pdf)



## Referenzen
- [GoF Design Patterns: 3.3 Factory Method](https://ebookcentral.proquest.com/lib/fhnw/reader.action?docID=1939301&c=RVBVQg&ppg=120)
- [GoF Design Patterns: 3.1 Abstract Factory](https://ebookcentral.proquest.com/lib/fhnw/reader.action?docID=1939301&c=RVBVQg&ppg=108)
- [Head First: Das Factory-Muster](https://ebookcentral.proquest.com/lib/fhnw/reader.action?docID=6801817&c=UERG&ppg=144)
- [Design Patterns mit Java: Factory Method](https://link.springer.com/chapter/10.1007/978-3-658-35492-3_16)
- [Design Patterns mit Java: Abstract Factory](https://link.springer.com/chapter/10.1007/978-3-658-35492-3_15)
- [Patterns kompakt: Kapitel 2.3 Factory Method](https://link.springer.com/chapter/10.1007/978-3-658-43234-8_2#Sec20)
- [Patterns kompakt: Kapitel 2.1 Abstract Factory](https://link.springer.com/chapter/10.1007/978-3-658-43234-8_2#Sec1)


## Übung
In der letzten Übung (Übung 9) soll der Grafikeditor so erweitert werden, dass das Figurenmenü und die Toolpalette in der Konfigurationsdatei `src/main/resources/jdraw-context.xml` definiert werden kann. In der Klasse StdContext sollen nicht mehr alle DrawTool-Implementierungen aufgeführt sein, die im Editor zur Verfügung gestellt werden sollen, sondern diese Aufgabe soll von Spring übernommen werden. 

Aufgabenblatt: [Uebung09_Configuration.pdf](https://gitlab.fhnw.ch/depa/hs25/11-factory/-/raw/main/assignment/Uebung09_Configuration.pdf)
<br>
Hinweise: [Uebung09_Configuration_Hinweise.pdf](https://gitlab.fhnw.ch/depa/hs25/11-factory/-/raw/main/assignment/Uebung09_Configuration_Hinweise.pdf)
<br>
Beispielfigur: [jdraw-swisscross-figure.jar](https://gitlab.fhnw.ch/depa/hs25/11-factory/-/raw/main/assignment/jdraw-swisscross-figure.jar)
<!--
<br>
Lösung:   [Uebung07_Decorator_Solution.pdf](https://gitlab.fhnw.ch/depa/hs25/11-factory/-/raw/main/assignment/Uebung07_Decorator_Solution.pdf)
-->
