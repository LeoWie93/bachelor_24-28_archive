#include "hanoi.hpp"
#include <iostream>

using namespace std;

constexpr int N = 4;
constexpr Hanoi<N> khanoi;

int main() {
  for (auto [from, to] : khanoi.moves) {
    cout << from << " -> " << to << endl;
  }
}
