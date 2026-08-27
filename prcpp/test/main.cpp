

#include <concepts>
#include <iostream>
#include <type_traits>

// template <typename T>
// concept HasX = requires(T v) { v.x; };
//
// template <typename T>
// concept HasXY = requires(T v) {
//   v.x;
//   v.y;
// };
//
// void function(HasX auto x) { std::cout << x.x << std::endl; }
// void function(HasXY auto x) { std::cout << x.y << std::endl; }
//
// struct X {
//   int x;
// };
//
// struct Y {
//   int x;
//   int y;
// };
//
// int main() {
//   function(X{});
//   function(Y{});
// }

// template <typename T> std::enable_if_t<std::is_integral_v<T>, T> sfinae(T t)
// {
//   std::cout << "integral " << t << std::endl;
//   return t;
// }
//
// template <typename T>
// std::enable_if_t<std::is_floating_point_v<T>, T> sfinae(T t) {
//   std::cout << "integral " << t << std::endl;
//   return t;
// }

struct X {
  int x;
};

template <typename T>
concept ReturnsInt = requires(T a) {
  { a.x } -> std::convertible_to<int>;
};

template <typename T>
  requires ReturnsInt<T>
int getTValueFromStruct(T t) {
  return t.x;
}

template <typename T>
  requires std::is_arithmetic_v<T>
T mySum(T a, T b) {
  return a + b;
}
template <typename T, typename F>
  requires std::is_convertible_v<T, F>
auto mySum(T a, F b) {
  return a + b;
}

int main() {
  // sfinae(20);
  std::cout << mySum(10, 20) << std::endl;
  std::cout << mySum(10, 10.123) << std::endl;

  X good{10};

  std::cout << getTValueFromStruct(good) << std::endl;
}
