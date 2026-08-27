# Woche 5: WebSockets
In dieser Woche lernen wir das [WebSocket](https://de.wikipedia.org/wiki/WebSocket) Protokoll kennen. WebSocket ist ein Protokoll, das eine bidirektionale Kommunikation zwischen einem Webserver und einem Client ermöglicht, insbesondere erlaubt es dem Server, unaufgefordert Informationen an den Client zu senden.

Alternative Technologien wären:
- [Server Sent Events (SSE)](https://html.spec.whatwg.org/multipage/server-sent-events.html)
- [RSocket](https://rsocket.io/)
- [MQTT](https://mqtt.org/)
- [gRPC](https://grpc.io/)

Neben diesen etablierten Technologien sind auch ein paar Vorschläge für Notifikationen über HTTP gemacht worden:
- [HTTP Feeds](https://www.http-feeds.org/)
- [ZeroEventHub](https://github.com/vippsas/zeroeventhub)


In den folgenden Videos erkläre ich Dir nach einer kurzen Einführung das WebSocket-Protokoll, welches Du dann auch 1:1 in einem Arbeitsblatt ausprobieren kannst.
Ich werde Dir dann auch zeigen, wie ein Server implementiert wird, der einen WebSocket-Endpunkt anbietet. Ausserdem zeige ich Dir, wie Du von einem Klienten (Java und JavaScript) aus auf einen WebSocket-Server zugreifen und die asynchron eingehenden Meldungen verarbeiten kannst.

## Vorbereitung
Als Vorbereitung auf den Unterricht von Woche 05 bitte ich Dich, die folgenden Videos anzuschauen:

1. [Video 1](https://fhnw.zoom.us/rec/share/j1VK3vK3-6OClNtl-gOixpuKZEeyRp_E6-HcOGNbQhmTkvo1vq8sHfkHuou6qemX.fKQtgvxCwf2GhNhZ?startTime=1680215688000) (15 Min) führt in das Thema WebSockets ein.

   Bemerkung:
   - An Position 10:30 erwähne ich, dass man auch Junked-Encoding verwenden
     könnte, um Benachrichtigungen vom Server an den Klienten zu übertragen.
	 Das ist richtig, aber man müsste sich auch noch überlegen, wie man die
	 einzelnen Meldungen trennt und wie man z.B. aus einer Webseite mit 
	 JavaScript darauf zugreifen kann.  Man könnte sagen, dass SSE eine
	 gezähmte Version davon is, mit einem standardisierten Format und einem
	 einfachen Browser-API: `EventSource`.


2. [Video 2](https://fhnw.zoom.us/rec/share/OgpTmNziKKFMatcY_2D2M3AsCJK6oNQpeMas6ygy2nW_A2sjAp4QWkezxtlpiBR0.ypbbeoX1P_RGRMp2?startTime=1680248536000) (25 Min) erklärt das WebSocket Protokoll, so wie es in [RFC 6455](https://www.rfc-editor.org/info/rfc6455) definiert ist.

   Bemerkung:
   - Ich erkläre ab Position 15:00 wie das Maskieren funktioniret. 
     [Kapitel 5.1 der Spezifikation](https://www.rfc-editor.org/rfc/rfc6455.html#section-5.1) definiert dazu folgendes:
     
     - Frames vom Client müssen maskiert sein.
       Wenn ein Server ein unmaskiertes Frame erhält, muss er die Verbindung schliessen.
     
     - Frames vom Server dürfen nicht maskiert sein.
       Wenn ein Client ein maskiertes Server-Frame erhält, muss er die Verbindung schliessen.


3. [Arbeitsblatt: WebSockets](https://gitlab.fhnw.ch/ds/fs26/05-websockets/-/raw/main/resources/02_AB_WebSockets.pdf) 
   In diesem dritten Schritt kannst Du dieses Protokoll auf Byte-Ebene selber erleben. Die Arbeitsanweisungen findest Du im referenzierten Arbeitsblatt. Ich habe im Video 2 die ersten Schritte bereits ausgeführt, aber spannend wird es, wenn Du in Deinem Server die Methode `sendData` implementierst. 

   Folgende Implementierung schickt z.B. den String `"Hello"` an den Klienten:

   		private void sendData(OutputStream s) throws IOException {
			s.write(0b1000_0001); // (129) final / text frame
			s.write(5);
			s.write("Hello".getBytes());
		}
   
   Mit dem ersten Byte (`0b1000_0001`) wird dem Klienten mitgeteilt, dass die Meldung nur aus _einem_ Fragment besteht und dass es sich um eine Text-Meldung handelt. Im zweiten Byte wird die Länge des Payloads angegeben (5 bzw. `0b0000_0101`), und in den restlichen 5 Bytes folgt dann der Payload. Diese Meldung siehst Du dann im Browser!

   Du kannst in dieser Methode auch gleich weitere Meldungen (weitere Bytes) auf den Output-Stream schreiben.


4. [Video 3](https://fhnw.zoom.us/rec/share/OgpTmNziKKFMatcY_2D2M3AsCJK6oNQpeMas6ygy2nW_A2sjAp4QWkezxtlpiBR0.ypbbeoX1P_RGRMp2?startTime=1680251979000) (30 Min) zeigt, wie man mit [Jakarta WebSocket 2.2](https://jakarta.ee/specifications/websocket/2.2/) in Java Server und Klienten programmieren kann.


5. [Video 4](https://fhnw.zoom.us/rec/share/aIl1Rki3mQPL0DLxL5Pgj1r-pDqfMtFYcOqYnK5Ki3paL4z7p9Aj9TN7ifhw7ssd.vVZuW3RAqBPuL00L?startTime=1680265043000) (15 Min) zeigt, wie man mit dem im JDK enthaltenen HTTP-Clienten auf WebSockets zugreifen kann.

   Am Ende dieses Videos (15:55) habe ich Dir gezeigt, was auf dem primitiven WebSocket-Server eingeht, wenn der Klient gestartet wird:

		21:43:48: 0x88 10001000
		21:43:48: 0x84 10000100
		21:43:48: 0xb7 10110111
		21:43:48: 0x55 01010101
		21:43:48: 0x5e 01011110
		21:43:48: 0x58 01011000
		21:43:48: 0xb4 10110100
		21:43:48: 0xbd 10111101
		21:43:48: 0x11 00010001
		21:43:48: 0x13 00010011

   Versuche doch diese Zahlen zu interpretieren! Ich habe im Video gesagt, dass es sich um eine Close-Meldung handelt, aber was bedeuten die 10 Bytes genau? Was wird als Payload mitgeschickt? 
   Vielleicht kann Dir auch ChatGPT bei dieser Frage helfen.


6. [Video 5](https://fhnw.zoom.us/rec/share/4kQaKB-ZE-g6isc_GaBAlPk6XIVtcQL1Jl6NA1tGjAIWdK72jUvZ98-rBSWF-Gv4.06-P8byado37h0UM?startTime=1680267311000) (5 Min) zeigt noch kurz, wie aus JavaScript auf WebSockets zugegriffen werden kann.

   Der JavaScript Code habe ich gegenüber der Version im Video etwas aktualisiert.


## Unterlagen
Folgende Unterlagen stehen zur Verfügung:

- [Folien: WebSockets](https://gitlab.fhnw.ch/ds/fs26/05-websockets/-/raw/main/resources/01_WebSockets.pdf)

- [Arbeitsblatt: WebSockets](https://gitlab.fhnw.ch/ds/fs26/05-websockets/-/raw/main/resources/02_AB_WebSockets.pdf) Mit diesem Arbeitsblatt kannst Du auf einfache Weise das WebSockets-Protokoll kennen lernen.

## Ressourcen
Folgende Spezifikationen existieren im Kontext von WebSockets:

- [RFC 6455](https://www.rfc-editor.org/info/rfc6455): The WebSocket Protocol
- [RFC 8441](https://www.rfc-editor.org/info/rfc8441): Bootstrapping WebSockets with HTTP/2
- [RFC 9220](https://www.rfc-editor.org/info/rfc9220): Bootstrapping WebSockets with HTTP/3
- [WebSockets](https://websockets.spec.whatwg.org): WHATWG WebSockets Specification
- [Jakarta WebSocket 2.2](https://jakarta.ee/specifications/websocket/2.2/): API for Server and Client Endpoints
- [Jakarta WebSocket Spezifikation](https://jakarta.ee/specifications/websocket/2.2/jakarta-websocket-spec-2.2.html): Jakarta WebSocket Spezifikation
- [Eclipse Tyrus](https://projects.eclipse.org/projects/ee4j.tyrus): Reference Implementation
- [Eclipse Tyrus](https://github.com/eclipse-ee4j/tyrus): Tyrus Github Repository
- [Tyrus 2.2.0 User Guide](https://eclipse-ee4j.github.io/tyrus-project.github.io/documentation/2.2.0/index/): User Guide
- [Tyrus 2.2.0 API Documentation](https://eclipse-ee4j.github.io/tyrus-project.github.io/apidocs/2.2.0/): Tyrus JavaDoc

## Übung
[Übung 4](https://gitlab.fhnw.ch/ds/fs26/05-websockets/-/raw/main/assignment/Uebung04.pdf) findest Du im Verzeichnis [assignment](assignment).

<!--
Zudem werde ich in Woche 05 Übung 2 (HTTP) besprechen. Die [Folien](https://gitlab.fhnw.ch/ds/fs26/05-websockets/-/raw/main/resources/03_Uebung03_Loesung.pdf) dazu findest Du im Verzeichnis [assignment](assignment).
-->
