
#include "Person.h"
#include "Point.h"
#include <iostream>
#include <ostream>

int main() {
  Point point{.m_x = 3, .m_y = 4};
  Point p{}; // Init to default: primitives to their own or null

  std::cout << point.m_x << std::endl;
  std::cout << point.m_y << std::endl;

  std::cout << "sizeof(p) = " << sizeof(p) << std::endl;
  std::cout << "sizeof(point) = " << sizeof(point) << std::endl;
  std::cout << "sizeof(Point) = " << sizeof(Point) << std::endl;

  // Person pers1;
  std::cout << point << std::endl;

  Point &r2 = point;
  std::cout << r2 << std::endl;

  r2.m_y = 1;
  std::cout << point << std::endl;
  std::cout << r2 << std::endl;

  Point p3{3, 0};
  Point p4{0, 4};
  std::cout << p3.dist(p4) << std::endl;

  // Classes
  const Person pers1("Alex", 28);
  Person pers2("Leo", 32);

  std::cout << pers1 << std::endl;
  std::cout << pers2 << std::endl;
}

void byReference(Point &p) {
  p.m_y = 2;
  std::cout << p << std::endl;
}

void byConstReference(const Point &p) {
  // p.m_y = 2; not allowed
  std::cout << p << std::endl;
}
