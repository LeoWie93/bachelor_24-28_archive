#include <iostream>
#include <ranges>
#include <utility>

using namespace std;
namespace views = std::views;

int main() {
  // --- a)
  // Erwartung: 1 9 25 49 81 121 169
  auto r = views::iota(1) | views::filter([](int a) { return a % 2 != 1; }) |
           views::transform([](int x) { return x * x; }) |
           views::take_while([](int a) { return a < 200; });

  for (int q : r)
    cout << q << ' ';
  cout << '\n';

  // --- b)
  // auto r2 = TODO

  // for (int q : r2)
  //     cout << q << ' ';
  // cout << '\n';

  // --- c)
  // Erwartung: (1,1) (3,9) (5,25) (7,49) (9,81) (11,121) (13,169)
  auto pairs =
      views::iota(1) | views::filter([](int a) { return a % 2 != 0; }) |
      views::transform([](int x) { return make_pair(x, x * x); }) |
      // C++ does not have pattern matching backed in in function
      // params; const auto& or const std::pair<T, F> is needed for this
      views::take_while(
          [](const std::pair<int, int> &a) { return a.second <= 200; });

  for (auto [i, sq] : pairs)
    cout << '(' << i << ',' << sq << ") ";
  cout << '\n';
}
