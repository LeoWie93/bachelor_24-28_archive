

// #include <cmath>
// #include <cstdint>
// #include <iostream>
// #include <ostream>
// #include <type_traits>
//
// struct Test {
//   uint16_t a, b;
//   double x, y;
// };
//
// class Point {
//   int x, y;
//
// public:
//   Point(int x, int y) : x(x), y(y) {};
//   double len() const { return std::sqrt(x * x + y * y); };
// };
//
// enum class Fruit : char { Apple = 'A', Banana = 'B' };
//
// int factorial(int &value) {
//   int v = 1;
//   while (value) {
//     v *= value--;
//   }
//   return v;
// }
//
// int main() {
//   const Point p{3, 2};
//
//   std::cout << "size of test " << sizeof(Test{}) << std::endl;
//   std::cout << sizeof(uint16_t) << std::endl;
//   std::cout << sizeof(int) << std::endl;
//   std::cout << sizeof(float) << std::endl;
//   std::cout << sizeof(double) << std::endl;
//   std::cout << sizeof(long) << std::endl;
//
//   constexpr Fruit f = Fruit::Apple;
//   std::cout << (std::underlying_type<Fruit>::type)f << std::endl;
//   std::cout << (int)f << std::endl;
//
//   int a = 5;
//   std::cout << "factorial " << factorial(a) << std::endl;
// }

// Source - https://stackoverflow.com/a/60624793
// Posted by Alex, modified by community. See post 'Timeline' for change history
// Retrieved 2026-04-23, License - CC BY-SA 4.0

#include <cassert>
#include <cmath>
#include <cstdint>
#include <iomanip>
#include <ios>
#include <iostream>
#include <iterator>
#include <limits>
#include <optional>
#include <vector>
using namespace std;

//////////////////////////////////////////////////////
// base class
class Shape {

public:
  virtual void draw() = 0; // pure virtual function
};

// derived classes
class Square : public Shape {
public:
  void draw() override { cout << "Draw square" << endl; }
};

class Circle : public Shape {
public:
  void draw() override { cout << "Draw circle " << endl; }
};

void DrawAllShapes(std::vector<Shape *> &shapes) {
  for (int i = 0; i < shapes.size(); ++i) {
    shapes[i]->draw();
  }
}

optional<int> sum(int a, int b) { return a + b; }
vector<int> c{10, 20, 30, 40};

//////////////////////////////////////////////////////
template <typename N>
concept Numeric = std::is_arithmetic_v<N> || std::is_integral_v<N>;

using dim_t = uint8_t;

template <Numeric T, dim_t D> class Point : public std::array<T, D> {
public:
  // the UnitTest2 file expects ElementType instead of CoordinateType
  using ElementType = T;
  using CoordinateType = T; // T soll als CoordinateType veroeffentlicht werden
  static constexpr dim_t Dimension = D; // D als statische Constante Dimension
  static_assert(D > 0, "Dimension must be greater than 0");

  explicit Point(T value = T{}) noexcept : std::array<T, D>{value} {}

  // initialize all values with std::array<T,D>{} to their default value.
  Point(const std::initializer_list<T> &list) : std::array<T, D>{} {
    assert(D >= list.size() && "Initializer list must be <= Dimension");

    auto it = list.begin();
    for (size_t i = 0; i < list.size(); i++) {
      (*this)[i] = *it++;
    }
  }

  Point<T, D> nextAfter() const {
    Point<T, D> newPoint;
    for (size_t i = 0; i < D; i++) {
      if constexpr (std::numeric_limits<T>::is_integer) {
        newPoint[i] = (*this)[i] + 1;
      } else {
        newPoint[i] = std::nextafter((*this)[i], std::numeric_limits<T>::max());
      }
    }

    return newPoint;
  }
  friend std::ostream &operator<<(std::ostream &os, const Point &p) {
    std::cout << "ostream" << std::endl;
    os << "(";

    os << p[0]; // invariant: Dimension must be > 0
    for (size_t i = 1; i < p.Dimension; i++) {
      os << ", " << p[i];
    }

    return os << ")";
  }
  friend std::wostream &operator<<(std::wostream &os, const Point &p) {
    std::cout << "wostream" << std::endl;
    os << "(";

    os << p[0]; // invariant: Dimension must be > 0
    for (size_t i = 1; i < p.Dimension; i++) {
      os << ", " << p[i];
    }

    return os << ")";
  }
};

template <typename T> void foo(T x) { cout << "Allgemeinfall" << endl; }
template <typename T> void foo(T *p) { cout << "Ueberladen" << endl; }
template <> void foo(int *p) { cout << "Spezialisierung" << endl; }

/////////////////////////////////////////////////////
int main() {
  std::cout << scientific << setprecision(30);

  std::vector<Shape *> shapeVec{new Square, new Circle, new Square, new Square,
                                new Circle};
  DrawAllShapes(shapeVec);

  optional<int> res{};
  using alex = decltype(res)::value_type;
  std::cout << boolalpha << res.has_value() << std::endl; // returns false
  // std::cout << res.value() << std::endl; // throws std::bad_optional_access

  auto it = c.begin();
  while (it != c.end()) {
    std::cout << *it++ << std::endl;
  }

  Point<float, 2> p1(1.0);
  cout << p1[0] << endl;
  cout << p1[1] << endl;

  auto newPoint = p1.nextAfter();

  std::cout << newPoint[0] << std::endl;
  std::cout << newPoint[1] << std::endl;

  // std::cout << setprecision(20);
  // std::cout << std::nextafter(3.5, 0.1) << std::endl;
  std::cout << p1 << std::endl;

  Point<float, 2> &pr = p1;
  std::cout << "pr" << pr << std::endl;
  std::cout << "pr[]" << pr[0] << std::endl;
  std::cout << "&pr" << &pr << std::endl;

  std::cout << "templating" << std::endl;
  int i = 5;
  foo(i); // Allgemeinfall
  foo(&i);
}
