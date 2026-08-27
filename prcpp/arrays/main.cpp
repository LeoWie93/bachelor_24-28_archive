

#include "Person.h"
#include "Point.h"
#include <cstddef>
#include <iostream>

void foo(Person *p) { std::cout << p << std::endl; }

int main() {

  Point points[4]; // initialise array on the heap
  constexpr size_t s = sizeof(points);

  constexpr size_t size = 200;
  Point *ps = new Point[size]; // initialise array on the heap
  // constexpr size_t s2 = sizeof(ps);
  //  Point *pp = new Point(3, 1);
  //   notice the same type declaration. A pointer to an array behaves the same
  //   as in C

  std::cout << ps->m_x;

  Point *p4 = &(ps[4]);
  Point *p4_2 = ps + 4;

  // free array on the heap
  delete[] ps;

  Person *p = new Person("Hanna", 33);
  foo(p);
  delete p;

  // foo has no idea it needs to delete the passed argument
  foo(new Person("New", 33));
}
