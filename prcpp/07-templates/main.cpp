
#include "FunctionTemplates.hpp"
#include "Pair.hpp"
#include "WeightValuePairs.hpp"
#include <iostream>

using namespace std;

int main() {
  cout << mySum(2.3, 5.4) << endl;
  cout << mySum(2, 5) << endl;
  cout << mySum(string("3"), string("5")) << endl;
  cout << mySum(1, 2, 3, 4, 5) << endl;
  cout << mySum(1.1, 2.2, 3.3, 4.4) << endl;

  cout << myAverage(3, 7) << endl;
  cout << myAverage(3, 4) << endl;
  cout << myAverage(5, 5.25) << endl;
  cout << myAverage(5, 5, 5, 5) << endl;

  Pair<int, string> pair(2, "Hoi alex");
  Pair<double, double> pair2(2.0, 2.142124214);
  // Pair<vector<int>, int> pair3({1, 2, 3}, 3);

  cout << pair << endl;
  cout << pair2 << endl;
  // cout << pair3 << endl;

  WeightValuePairs<int, double, 2> series{
      {Pair<int, double>{1, 1.11}, Pair<int, double>{2, 2.22}}};

  cout << series << endl;
  cout << "Size: " << series.size() << endl;

  WeightValuePairs<double, double, 2> series2{
      {Pair<double, double>{1, 1.11}, Pair<double, double>{2, 2.22}}};

  cout << series2 << endl;
  cout << "Size: " << series2.size() << endl;

  auto p1 = makePair(6, 7);
  cout << p1 << endl;
  string s = "Hello World";
  auto p2 = makePair(42, s);
  cout << p2 << endl;
  auto p3 = makePair(42, std::move(s));
  cout << p3 << endl;
}
