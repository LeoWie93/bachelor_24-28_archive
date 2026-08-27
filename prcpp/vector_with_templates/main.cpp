/*
 * main.cpp -- Tests für die LPU "Metaprogramming und Concepts"
 *
 * Verwendung:
 *   1) Lösen Sie eine Aufgabe in Vector.hpp.
 *   2) Setzen Sie unten LETZTE_AUFGABE auf die zuletzt geloeste Aufgabe.
 *   3) Kompilieren und ausfuehren -- nur die freigegebenen Tests laufen.
 *
 *   Beispiel: nach Aufgabe 3 -> #define LETZTE_AUFGABE 3
 */

#define LETZTE_AUFGABE                                                         \
  5 // <-- bitte hochzaehlen, nachdem Sie eine Aufgabe geloest haben

#include "Vector.hpp"
#include <iostream>
#include <string>

int main() {
  using std::cout;

  // ========================================================================
  // Aufgabe 1
  // ========================================================================
#if LETZTE_AUFGABE >= 1
  cout << "=== Aufgabe 1: Vector als Template ===\n";
  Vector<double> v1{1.0, 2.0, 3.0};
  Vector<int> v2(5, 7);
  cout << "v1[0] = " << v1[0] << " (erwartet 1)\n";
  cout << "v2[2] = " << v2[2] << " (erwartet 7)\n";
  cout << "v1.size() = " << v1.size() << " (erwartet 3)\n";
#if LETZTE_AUFGABE < 6
  // Vor Aufgabe 6 (VectorElement) ist Vector<std::string> noch erlaubt:
  // Vector<std::string> v3{"a", "b", "c"};
  // cout << "v3[1] = " << v3[1]   << " (erwartet b)\n";
#endif
  cout << "\n";
#endif

  // ========================================================================
  // Aufgabe 2
  // ========================================================================
#if LETZTE_AUFGABE >= 2
  cout << "=== Aufgabe 2: NextPow2<N> ===\n";
  static_assert(NextPow2<5>::value == 8, "NextPow2<5> sollte 8 sein");
  static_assert(NextPow2<13>::value == 16, "NextPow2<13> sollte 16 sein");
  cout << "NextPow2<5>::value  = " << NextPow2<5>::value << " (erwartet 8)\n";
  cout << "NextPow2<13>::value = " << NextPow2<13>::value
       << " (erwartet 16)\n\n";
#endif

  // ========================================================================
  // Aufgabe 3
  // ========================================================================
#if LETZTE_AUFGABE >= 3
  cout << "=== Aufgabe 3: nextPow2(n) ===\n";
  static_assert(nextPow2(5) == 8, "nextPow2(5) sollte 8 sein");
  static_assert(nextPow2(13) == 16, "nextPow2(13) sollte 16 sein");
  cout << "nextPow2(5)  = " << nextPow2(5) << " (erwartet 8)\n";
  cout << "nextPow2(13) = " << nextPow2(13) << " (erwartet 16)\n";
  // Auch zur Laufzeit:
  size_t n = 100;
  cout << "nextPow2(" << n << ") = " << nextPow2(n) << " (erwartet 128)\n\n";
#endif

  // ========================================================================
  // Aufgabe 4
  // ========================================================================
#if LETZTE_AUFGABE >= 4
  cout << "=== Aufgabe 4: norm2() per SFINAE ===\n";
  Vector<double> n1{3.0, 4.0};
  cout << "Vector<double>{3,4}.norm2() = " << n1.norm2() << " (erwartet 25)\n";

  Vector<int> n2{3, 4};
  cout << "Vector<int>{3,4}.norm2()    = " << n2.norm2() << " (erwartet 25)\n";

  Vector<std::string> n3{"hi"}; // muss vom Compiler abgewiesen werden
  // n3.norm2();
  cout << "\n";
#endif

  // ========================================================================
  // Aufgabe 5
  // ========================================================================
#if LETZTE_AUFGABE >= 5
  cout << "=== Aufgabe 5: norm2c() per Concept ===\n";
  Vector<double> nc1{3.0, 4.0};
  cout << "Vector<double>{3,4}.norm2c() = " << nc1.norm2c()
       << " (erwartet 25)\n";

  Vector<int> nc2{3, 4};
  cout << "Vector<int>{3,4}.norm2c()    = " << nc2.norm2c()
       << " (erwartet 25)\n";

  // Vector<std::string> nc3{"hi"};   // erfuellt weder floating_point noch
  // integral nc3.norm2c();                    // -> "constraints not satisfied"
  cout << "\n";
#endif

  // ========================================================================
  // Aufgabe 6
  // ========================================================================
#if LETZTE_AUFGABE >= 6
  cout << "=== Aufgabe 6: VectorElement ===\n";
  Vector<int> e1{1, 2, 3};
  Vector<double> e2{1.0, 2.0};
  cout << "Vector<int>    OK, e1.size()=" << e1.size() << "\n";
  cout << "Vector<double> OK, e2.size()=" << e2.size() << "\n";

  // Vector<std::string> e3{"hi"};
  cout << "\n";
#endif

#if LETZTE_AUFGABE == 0
  cout << "Bitte LETZTE_AUFGABE oben in main.cpp hochzaehlen, "
          "sobald Sie eine Aufgabe geloest haben.\n";
#endif

  return 0;
}
