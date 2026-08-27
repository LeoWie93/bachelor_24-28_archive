# Woche 08: Akka
In dieser Woche betrachten wir [Akka](https://akka.io/), eine Bibliothek, die ein Aktorensystem bereitstellt.

In den folgenden Videos erkläre ich Dir die Grundidee des [Aktorenmodells](https://de.wikipedia.org/wiki/Actor_Model). Als Implementierung verwende ich Akka, daher gebe ich Dir in einem zweiten Video eine Einführung in Akka (lokal) und zeige dann, wie Aktoren in Aktorensystemen, die auf unterschiedlichen Rechnern laufen, miteinander kommunizieren können.

## Vorbereitung
Um Dir den Stoff der Woche 8 anzueignen, bitte ich Dich, die folgenden Videos anzusehen und das Arbeitsblatt [Akka](https://gitlab.fhnw.ch/ds/fs26/08-akka/-/raw/main/resources/02_AB_Akka-Chat.pdf) zu bearbeiten.

1. [Video 1](https://fhnw.zoom.us/rec/share/D91IE2PelY5Lezs1MZI4ZxmoNh2Og1B3B7rIu3fw4nl7RbfdzNZNujAE9ENx5Y1a.3pMNY0ZREnCTUyh0?startTime=1684192033000) (26 Min) führt in die Grundidee des Aktorenmodells ein.

2. [Video 2](https://fhnw.zoom.us/rec/share/_-zAGP3iV_Kepf0sBvb3JDUkZLs0AlVYz-LKhfJv4oNpTovhJYYUHV2S8aqR8YYM.WkzoygDBtuUS2Iev?startTime=1684412513000) (33 Min) erklärt, wie Aktoren lokal miteinander kommunizieren können.

   In diesem Video zeige ich einen einfachen `PrintActor`, der die Meldungen auf der Konsole ausgibt.
   Im Code im Repository verwende ich anstelle einer verschachtelten if-Anweisung das neue `switch` mit Pattern-Matching.

3. [Video 3](https://fhnw.zoom.us/rec/share/xMr8D-WUlESalnZUF8HsrWceVwZ1l2fMr4E9yHUet8eToQbIQ8PD8NVapKLUwlkn.V0yTlETjojZqfohB?startTime=1684443218000) (15 Min) zeigt, wie Akka konfiguriert werden muss, damit Aktoren über Rechnergrenzen hinweg miteinander kommunizieren können.

4. [Video 4](https://fhnw.zoom.us/rec/share/xMr8D-WUlESalnZUF8HsrWceVwZ1l2fMr4E9yHUet8eToQbIQ8PD8NVapKLUwlkn.V0yTlETjojZqfohB?startTime=1684445350000) (21 Min) demonstriert Remote-Aktoren im Kontext einer Chat-Applikation.

   Den Code im Repository habe ich so geändert, dass eine Meldung immer _allen_ Klienten geschickt wird, auch an den Klienten, der die Meldung an den Server geschickt hat. Der Vorteil ist, dass Du so auch dann eine Ausgabe siehst, wenn nur ein Client gestartet wurde. Die Ausgabe sieht dann wie folgt aus:

         Username: Dominik
         Started Chat Client
         > Welcome Dominik
         > Dominik: I just logged in
         hi
         > Dominik: hi

   
   An Position 07:22 habe ich die Login-Meldung (L) an den falschen Pfeil angefügt, diese Meldung müsste auch vom Chat-Actor an den Chat-Client1 geschickt werden, d.h. am Ende sollten am oberen roten Pfeil die Meldungen L, L, 2 stehen.

5. [Arbeitsblatt: Akka Chat](https://gitlab.fhnw.ch/ds/fs26/08-akka/-/raw/main/resources/02_AB_Akka-Chat.pdf):

   Ein Chat-Server läuft auf einer Switch-Engine unter 86.119.38.130. Um diesen Chat-Server zu verwenden, muss der Klient jedoch im Netz erreichbar sein (und das ist z.B. im Netz der FHNW nicht direkt möglich). Damit Du aber überhaupt "chatten" kannst, musst Du zwei Klienten starten (denn es wird wohl kaum gleichzeitig eine Kollegin oder ein Kollege von Dir im Chat sein). Das Vorgehen ist im Arbeitsblatt beschrieben.

   Ich habe die folgenden Schritte zuhause getestet. Dabei gab es Probleme mit Java 21, deshalb habe ich das Projekt auf Java 17 umgestellt. Die Variante mit `ngrok` (siehe unten) hat jedoch mit Java 21 problemlos funktioniert.

   1) Verwenden als Zieladresse
   
            ActorSelection serverActor = system.actorSelection("akka://ChatApplication@86.119.38.130:2552/user/ChatServer");

   2) Passe die Chat-Config an und gib dort die öffentliche IP-Adresse Deines Routers und die lokale IP-Adresse Deines Rechners (z.B. 192.168.x.x) an (im Arbeitsblatt Schritte 7 - 9)

   3) Verwende diese Konfiguration mit

           Config config = ConfigFactory.load().getConfig("ChatConfig");

   4) Jetzt musst Du auf Deinem UPC/Swisscom/Sunrise-Router noch Port-Forwarding aktivieren (für die Ports 2552 und 2553). Das Vorgehen hängt vom Provider ab.

   5) Starte den Klienten.

   6) Ändere danach in der Konfiguration den Port von 2552 auf 2553 (auch bei diesem Port muss Port-Forwarding aktiviert sein).

   7) Starte den Klienten ein zweites Mal.
      Jetzt kannst Du (über den Server) mit Dir selbst chatten.

   ***Bemerkung:***

   Anstelle der Konfiguration von Port-Forwarding auf Deinem Router kannst Du auch [ngrok](https://ngrok.com/) verwenden. Starte ngrok mit dem Befehl

	    ngrok tcp 2553

   und in der Konsole wirst Du dann folgende Ausgabe sehen:

       Region                        Europe (eu)
       Latency                       11ms
       Web Interface                 http://127.0.0.1:4040
       Forwarding                    tcp://4.tcp.eu.ngrok.io:14978 -> localhost:2553
   
   In der Konfigurationsdatei `application.conf` musst Du dann die entsprechenden Einträge übernehmen:

         artery {
           transport = tcp
           canonical.hostname = "4.tcp.eu.ngrok.io"
           canonical.port = 14978
           bind.hostname = "127.0.0.1"
           bind.port = 2553
         }

   Mit der Konfiguration `bind` wird angegeben, an welchen Server-Socket der Dienst gebunden wird (im Beispiel lokal an den Port 2553), und mit der Konfiguration `canonical` wird angegeben, wie der Dienst erreicht werden kann (in unserem Fall über ngrok).

   Mit der Gratisversion von ngrok kann jedoch nur _ein_ TCP-Tunnel gestartet werden.

   

6. [Video 5](https://fhnw.zoom.us/rec/share/xMr8D-WUlESalnZUF8HsrWceVwZ1l2fMr4E9yHUet8eToQbIQ8PD8NVapKLUwlkn.V0yTlETjojZqfohB?startTime=1684447796000) (10 Min) erklärt noch das `ask`-Pattern, das Du verwenden kannst, wenn der Sender auf eine Antwort wartet.

   Führe mit dem Echo-Beispiel folgenden Test aus:
   1. Starte den Server (`EchoServer`)
   2. Starte den Klienten (`EchoClient`)
   3. Schicke ein paar Zeilen an den Server
   4. Stoppe den Server (Du siehst dann eine Warnung in der Konsole des Klienten)
   5. Schicke weitere Zeilen an den Server, diese werden mit einer `AskTimeoutException` beantwortet.
   6. Starte nun den Server erneut.
   7. Schicke weitere Zeilen aus dem Klienten an den Server. Du wirst sehen, dass dies problemlos funktioniert.

## Unterlagen
Folgende Unterlagen stehen im Verzeichnis [resources](resources) zur Verfügung:

- [Folien: Akka](https://gitlab.fhnw.ch/ds/fs26/08-akka/-/raw/main/resources/01_Akka.pdf)

- [Arbeitsblatt: Akka Chat](https://gitlab.fhnw.ch/ds/fs26/08-akka/-/raw/main/resources/02_AB_Akka-Chat.pdf)


## Ressourcen
Im Netz findest Du folgende Informationen:

- [Akka](https://akka.io/): Akka Homepage


## Übung
[Übung 7](https://gitlab.fhnw.ch/ds/fs26/08-akka/-/raw/main/assignment/Uebung07.pdf) findest Du im Verzeichnis [assignment](assignment).

In dieser Übung kannst Du (wie in Übung 4 und 5) ebenfalls den Driver vom Typ `BankDriver2` implementieren und die Notifikation mit Hilfe eines Aktors auf Klientenseite lösen.
