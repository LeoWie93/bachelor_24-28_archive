/*
 * main.cpp -- Tests fuer die LPU "Stream I/O"
 */

#define LETZTE_AUFGABE                                                         \
  4 // <-- bitte hochzaehlen, nachdem Sie eine Aufgabe geloest haben

#include "Measurement.h"
#include <sstream>

int main() {
  // ========================================================================
  // Aufgabe 1
  // ========================================================================
#if LETZTE_AUFGABE == 1
  {
    cout << "=== Aufgabe 1: operator<< und operator>> ===\n";
    Measurement m1{year{2026} / 5 / 7, 18.5, 'C'};
    cout << m1 << "  (erwartet: [2026-05-07] 18.5 C)\n";

    cout << "Bitte Messung eingeben (z.B. 2026-05-08 19.2 C): ";
    Measurement m2;
    cin >> m2;
    cout << "Eingelesen: " << m2 << "\n\n";
  }
#endif

  // ========================================================================
  // Aufgabe 2
  // ========================================================================
#if LETZTE_AUFGABE >= 2
  {
    cout << "=== Aufgabe 2: printTable ===\n";
    vector<Measurement> data{
        {year{2026} / 5 / 1, 18.5, 'C'},
        {year{2026} / 5 / 2, 65.2, 'F'},
        {year{2026} / 5 / 3, 6.85, 'C'},
    };
    printTable(data);
    cout << "\n";
  }
#endif

  // ========================================================================
  // Aufgabe 3
  // ========================================================================
#if LETZTE_AUFGABE >= 3
  {
    cout << "=== Aufgabe 3: Validierung ===\n";
    cout << "isValidUnit('C') = " << isValidUnit('C') << " (erwartet 1)\n";
    cout << "isValidUnit('X') = " << isValidUnit('X') << " (erwartet 0)\n";

    cout << "\nVollstaendige Validierung mit readValidMeasurement():\n";
    Measurement m = readValidMeasurement();
    cout << "Akzeptiert: " << m << "\n\n";
  }
#endif

  // ========================================================================
  // Aufgabe 4
  // ========================================================================
#if LETZTE_AUFGABE >= 4
  {
    cout << "=== Aufgabe 4: Befehle ausprobieren ===\n";
    // (a) peek vs. get
    istringstream iss("Hallo");
    char c1 = iss.peek();
    char c2 = iss.get();
    char c3 = iss.get();
    cout << c1 << c2 << c3 << "\n";

    // (b) getline mit Trennzeichen
    istringstream iss2("18.5;19.2;20.1");
    string token;
    while (getline(iss2, token, ';'))
      cout << token << "|";
    cout << "\n";

    // (c) ignore + read + gcount
    istringstream iss3("PREFIX:DATA");
    iss3.ignore(7);
    char buf[5]{};
    iss3.read(buf, 4);
    cout << buf << " (" << iss3.gcount() << " Zeichen)\n";

    // (d) unget
    istringstream iss4("Hallo");
    char a = iss4.get();
    iss4.unget();
    char b = iss4.get();
    cout << a << " == " << b << "\n";

    // (e) put + write
    ostringstream oss;
    oss.put('A');
    oss.write("BC", 2);
    oss.put('!');
    cout << oss.str() << "\n";
  }
#endif

  // ========================================================================
  // Aufgabe 5
  // ========================================================================
#if LETZTE_AUFGABE >= 5
  {
    cout << "=== Aufgabe 5: Datei lesen, umrechnen, schreiben ===\n";

    ifstream in("messungen_2026-05.txt");
    ofstream out("messungen_celsius.txt");

    if (!in) {
      cerr << "Eingabe fehlt.\n";
    } else if (!out) {
      cerr << "Ausgabe fehlt.\n";
    } else {
      // TODO: Schleife schreiben, die jede Messung einliest, mit toCelsius
      // umrechnet, die Einheit auf 'C' setzt und in `out` schreibt.

      cout << "messungen_celsius.txt geschrieben.\n\n";
    }
  }
#endif

  // ========================================================================
  // Aufgabe 6
  // ========================================================================
#if LETZTE_AUFGABE >= 6
  {
    cout << "=== Aufgabe 6: Binaerformat ===\n";
    vector<Measurement> orig{
        {year{2026} / 5 / 1, 18.50, 'C'},
        {year{2026} / 5 / 2, 18.44, 'C'},
        {year{2026} / 5 / 3, 16.85, 'C'},
    };
    fs::path file = "messungen.bin";
    saveBinary(file, orig);

    auto back = loadBinary(file);
    cout << "Vor dem Speichern: " << orig.size() << " Eintraege.\n";
    cout << "Nach dem Laden:    " << back.size() << " Eintraege.\n";
    if (!back.empty())
      cout << "Erster Eintrag: " << back[0] << "\n\n";
  }
#endif

#if LETZTE_AUFGABE == 0
  cout << "Bitte LETZTE_AUFGABE oben in main.cpp hochzaehlen, "
          "sobald Sie eine Aufgabe geloest haben.\n";
#endif
}
