

#include <cstddef>
#include <iostream>
#include <memory>
#include <ostream>

void f() {
  int a = 1;
  int *b = new int(2);
  std::unique_ptr<int> c = std::make_unique<int>(3);

  std::cout << a << std::endl;
  std::cout << *b << std::endl;
  std::cout << *c << std::endl;

  a = 4;
  *b = 4;
  *c = 4;

  std::cout << a << std::endl;
  std::cout << *b << std::endl;
  std::cout << *c << std::endl;

  delete b;
}

int *max(int *first, size_t length) {
  int *max = new int(0);

  for (size_t i = 0; i < length; i++, first++) {
    if (*max < *first) {
      *max = *first;
    }
  }

  return max;
}

int main() {

  f();
  int array[] = {4, 3, 1, 6, 7, 9, 0, 2, 5, 8};
  if (*max(array, 10) == 9) {
    std::cout << "correct!" << std::endl;
  }
}
