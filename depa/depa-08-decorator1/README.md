# Woche 8: Decorator
Das Decorator-Pattern erlaubt es, das Verhalten einzelner Objekte zur Laufzeit flexibel zu erweitern oder zu verändern, indem sie in Wrapper-Objekte ("Dekoratoren") eingehüllt werden. Diese Dekoratoren implementieren dieselbe Schnittstelle wie das ursprüngliche Objekt und delegieren Aufrufe an dieses Objekt weiter – können aber zusätzlich eigenes Verhalten davor oder danach einfügen (oder das Verhalten vollständig ersetzen).


## Ressourcen
Ich werde am Dienstag in das Thema einführen und Code aus dem Projekt [08_Decorator1](08_Decorator1) zeigen. Wir werden dieses Thema nächste Woche vertiefen. Konkret werden wir diese Woche die Sonnenseite des Decorators anschauen und nächste Woche die Schattenseite.

Unterlagen:
- [01_Decorator_Pattern_Slides.pdf](https://gitlab.fhnw.ch/depa/hs25/08-decorator1/-/raw/main/resources/01_Decorator_Pattern_Slides.pdf)
- [02_Decorator_Samples_Slides.pdf](https://gitlab.fhnw.ch/depa/hs25/08-decorator1/-/raw/main/resources/02_Decorator_Samples_Slides.pdf)
- [03_AB_Decorator.pdf](https://gitlab.fhnw.ch/depa/hs25/08-decorator1/-/raw/main/resources/03_AB_Decorator.pdf)
- [04_AB_Decorator_Collection.pdf](https://gitlab.fhnw.ch/depa/hs25/08-decorator1/-/raw/main/resources/04_AB_Decorator_Collection.pdf)


- [GreenDecorator.java](https://gitlab.fhnw.ch/depa/hs25/08-decorator1/-/raw/main/resources/GreenDecorator.java)
- [GreenDecoratorContext.java](https://gitlab.fhnw.ch/depa/hs25/08-decorator1/-/raw/main/resources/GreenDecoratorContext.java)



## Referenzen
- [GoF Design Patterns: 4.4 Decorator](https://ebookcentral.proquest.com/lib/fhnw/reader.action?docID=1939301&c=RVBVQg&ppg=172)
- [Head First: Das Decorator Muster](https://ebookcentral.proquest.com/lib/fhnw/reader.action?docID=6801817&c=UERG&ppg=114)
- [Design Patterns mit Java: Decorator](https://link.springer.com/chapter/10.1007/978-3-658-35492-3_24)
- [Patterns kompakt: Kapitel 4.3 (Decorator)](https://link.springer.com/chapter/10.1007/978-3-658-43234-8_4#Sec16)

## Übung
In Übung 7 soll der Grafikeditor mit einem Dekorator erweitert werden, der einen Rahmen um eine Figur zeichnet. Ein Rahmen ist eine weisse Linie oben und links und eine graue Linie rechts und unterhalb der Figur. Ein Rahmen soll auch mehrfach um eine Figur gelegt werden können.

Neben dem vorgeschlagenen BorderDecorator sind folgende Dekoratoren denkbar:
- **BundleDecorator**: ein Dekorator, der verhindert, dass die Grösse der Figur verändert werden kann (verhindert auch die Herausgabe der Original-Handles der dekorierten Figur).
- **AnimationDecorator**: ein Dekorator, der (in einem separaten Thread) die Position der Figur verändert.
- **LogDecorator**: ein Dekorator, der alle aufgerufenen Methoden auf System.out protokolliert.


Aufgabenblatt: [Uebung07_Decorator.pdf](https://gitlab.fhnw.ch/depa/hs25/08-decorator1/-/raw/main/assignment/Uebung07_Decorator.pdf)
<br>
Hinweise: [Uebung07_Decorator_Hinweise.pdf](https://gitlab.fhnw.ch/depa/hs25/08-decorator1/-/raw/main/assignment/Uebung07_Decorator_Hinweise.pdf)
<!--
<br>
Lösung: [Uebung06_CopyPaste_Solution.pdf](https://gitlab.fhnw.ch/depa/hs25/08-decorator1/-/raw/main/assignment/Uebung06_CopyPaste_Solution.pdf)
-->
