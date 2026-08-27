
#include "Person.h"
#include <iostream>
#include <ostream>

void pointers() {
  // int x = 4;
  // int *ptr = &x;
  // int y = *ptr;
  // int *b = ptr;
  // int **c = &ptr;
  //
  // std::cout << c << std::endl;
  // std::cout << *c << std::endl;
  // std::cout << **c << std::endl;

  Person tom("Tom", 21);
  Person *pBerta = new Person("Berta", 22);
  Person *pTom = &tom;

  Person const nina("Nina", 20);
  Person const *const pNina = &nina;
  // pNina = nullptr; const ptr cant be overwritten

  Person toby("toby", 22);
  Person *const p2 = &toby;
  p2->setAge(22);

  tom.setAge(22);
  pBerta->setAge(23);

  std::cout << pTom << ": " << *pTom << '\n';

  std::cout << pBerta << ": " << *pBerta << '\n';

  delete pBerta;
}

void references() {
  Person tom("Tom", 22);
  Person *ptom = &tom;

  Person *&refpTom = ptom;
}

int main() {
  pointers();
  references();
}
