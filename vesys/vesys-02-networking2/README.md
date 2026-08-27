# Woche 2: Networking2
In dieser Woche vertiefen wir die Themen rund um die Kommunikation mit TCP/IP:

1. Wir werden Klassen aus dem Paket `java.io` besprechen, die neben dem Senden von Bytes und Byte-Arrays weitere Funktionalitäten anbieten.

2. Wir werden auf Details der Klasse `Socket` eingehen und insbesondere diskutieren, wie man eine Socket-Verbindung sauber schliesst.

## Vorbereitung
Als Vorbereitung auf den Unterricht von Woche 02 empfehlen wir Dir folgende Schritte:

1. [Video 1](https://fhnw.zoom.us/rec/share/yeYeRtcTInuCh-r0FnI-IYeBf5bD_3kGn82fepvTuYhOhHCIA-_QcxoFr-kTVtOk.HzE3BUpIyApaVfQN?startTime=1677244085000) (49 Min) als Einführung in die Klassen des Pakets `java.io`, insbesondere der Filter-Streams. Für die Kommunikation über Rechnergrenzen hinweg sind die Klassen
    - `DataOutputStream` und `DataInputStream`
    - `BufferedOuptutStream`

    wichtig. Im Video kommentiere ich die Schnittstellen und gebe Empfehlungen ab, welche Klassen sich für die Kommunikation über Rechnergrenzen hinweg eignen (und welche nicht).
	
    An Position 00:22:08 starte ich einen Echo-Server in der JShell. Dazu habe ich folgenden Code verwendet:
	
        try (ServerSocket ss = new ServerSocket(1234); 
                Socket s = ss.accept(); 
                InputStream in = s.getInputStream(); 
                OutputStream out = s.getOutputStream()) { 
            in.transferTo(out); 
        }
    
    Anschliessend verwende ich das Programm `EchoClient`, um darauf zuzugreifen. Alternativ könntest Du diesen Dienst auch mit `telnet localhost 1234` nutzen.

    Bemerkung: An Position 00:42:13 springe ich auf Folie 31. Auf die übersprungenen Folien werde ich im nächsten Video eingehen.

2. In [Video 2](https://fhnw.zoom.us/rec/share/yeYeRtcTInuCh-r0FnI-IYeBf5bD_3kGn82fepvTuYhOhHCIA-_QcxoFr-kTVtOk.HzE3BUpIyApaVfQN?startTime=1677247308000) (30 Min) gehe ich auf die Klassen `ObjectOutputStream` und `ObjectInputStream` ein und erkläre insbesondere den Serialisierungsmechanismus von Java.

3. In [Video 3](https://fhnw.zoom.us/rec/share/VqU3HuvtWaU1eIpOJJyhA1zoyem8u0X3sVWCU1G7CJNw25BO12Sj5PlnrJ4tGQgF.JVdIbTyvB4p8aIhQ?startTime=1677321723000) (43 Min) werden Details zum Socket-API erklärt, insbesondere zu Timeouts und zum Schliessen von Socketverbindungen.

    Das im Video an der Stelle 00:16:48 erwähnte Buch ist unter [Springer-Link](https://link.springer.com/book/10.1007/978-3-658-43988-0) verfügbar.


## Unterlagen
Folgende Unterrichtsmaterialien stehen zur Verfügung:

- [Folien: Java IO](https://gitlab.fhnw.ch/ds/fs26/02-networking2/-/raw/main/resources/01_Networking2.pdf)
- [Folien: Networking Under the Hood](https://gitlab.fhnw.ch/ds/fs26/02-networking2/-/raw/main/resources/02_Networking3.pdf)

Folgende Arbeitsblätter werden wir nächste Woche (Montag bzw. Mittwoch) im Unterricht behandeln, d.h. Sie müssen diese vorab noch nicht studieren.
- [Arbeitsblatt: Sockets-Close.pdf](https://gitlab.fhnw.ch/ds/fs26/02-networking2/-/raw/main/resources/03_AB_Sockets_Close.pdf)
- [Arbeitsblatt: Sockets-Compress.pdf](https://gitlab.fhnw.ch/ds/fs26/02-networking2/-/raw/main/resources/04_AB_Sockets_Compress.pdf)


## Projekte
Das Wochenprojekt findest Du im Verzeichnis [02_Networking2](02_Networking2).

## Referenzen
- [TCP/IP Sockets in Java](https://ebookcentral.proquest.com/lib/fhnw/detail.action?docID=338886)
- [Masterkurs Client/Server-Programmierung mit Java](https://link.springer.com/book/10.1007/978-3-658-37200-2) Kapitel 4: Netzwerkprogrammierung mit TCP-Sockets
