

#include <algorithm>
#include <chrono>
#include <cstddef>
#include <iostream>
#include <iterator>
#include <ostream>
#include <string>
#include <tuple>
#include <utility>
#include <variant>

using Clock = std::chrono::system_clock;
template <class... Ts> struct overloaded : Ts... {
  using Ts::operator()...;
};
template <class... Ts> overloaded(Ts...) -> overloaded<Ts...>;

int main() {
  Clock::time_point start = Clock::now();
  Clock::duration d = Clock::now() - start;
  std::cout << d.count() << std::endl;

  // Pair and Touple
  std::pair<int, double> id;
  id = std::make_pair(3, 5);

  std::tuple<int, double, std::string> tup(1, 2.2, "another");
  auto val = get<0>(tup);
  get<1>(tup) = 2.3;
  size_t size = std::tuple_size_v<decltype(tup)>;

  std::cout << size << std::endl;

  std::variant<int, float> vif(5.5f);
  std::cout << std::get<float>(vif) << std::endl;
  std::cout << "index = " << vif.index() << std::endl;
  // std::cout << std::get<int>(vif) << std::endl;
  vif = 4;
  std::cout << std::get<int>(vif) << std::endl;
  std::cout << "index = " << vif.index() << std::endl;

  std::visit([](const int a) { std::cout << "int " << a << std::endl; }, vif);
  std::visit(overloaded{
                 [](const int a) { std::cout << "int " << a << std::endl; },
                 [](const float a) { std::cout << "float " << a << std::endl; },
             },
             vif);

  int a[] = {0, 1};
  std::for_each(std::begin(a), std::end(a),
                [](int i) { std::cout << "for each " << i << std::endl; });
}
