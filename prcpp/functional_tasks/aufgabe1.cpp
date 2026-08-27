// #include <algorithm>
// #include <iostream>
// #include <numeric>
// #include <vector>
//
// using namespace std;
//
// // --- a) Funktor ---------------------------------------------------
// struct GreaterThan {
//   int m_threshold;
//   // TODO: Konstruktor und operator() implementiere
//   GreaterThan(int threshold) : m_threshold(threshold) {}
//
//   bool operator()(const int a) const { return a > m_threshold; }
// };
//
// int main() {
//   vector<int> v{3, 7, 1, 9, 4, 6, 2, 8};
//   int limit = 5;
//
//   // a) Funktor
//   auto n1 = count_if(v.begin(), v.end(), GreaterThan{limit});
//   cout << "Funktor:  " << n1 << " Elemente > " << limit << '\n';
//   // Ausgabe: 4  (7, 9, 6, 8)
//
//   // b) Lambda
//   auto n2 = count_if(v.begin(), v.end(), [limit](int a) { return a > limit;
//   }); cout << "Lambda:   " << n2 << " Elemente > " << limit << '\n';
//
//   // c) im Bereich limit, limit + 3
//   int upper = limit + 3;
//   auto m = count_if(v.begin(), v.end(),
//                     [limit](int a) { return limit <= a && a <= limit + 3; });
//   cout << "Lambda 2: " << m << " Elemente zwischen " << limit << " und "
//        << upper << '\n';
//
//   for (int i : iota(1, 10)) {
//     cout << i << endl;
//   }
// }
