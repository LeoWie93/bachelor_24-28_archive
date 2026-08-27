
#include <iostream>

double squareValue(double *variable) { return *variable * *variable; }

double dereferencePointer(double *variable) { return *variable; }

double *returnReference(double *variable) { return variable; }

double *f(double *variable) {
  *variable = squareValue(variable);
  return variable;
}

int main() {

  double a = 2;
  // const int b = a + 2;
  // constexpr int c = a + 3;
  // a = 3;
  // b = 4;
  // c = 2;
  //
  // int &ra = a;
  // int &rb = b;
  // int &rc = c;
  //
  // const int &cra = a;
  // const int &crb = b;
  // const int &crc = c;
  //
  // cra = 1;
  // crb = 2;
  // crc = 3;
  //
  // constexpr int cca = 1;
  // constexpr int ccb = 2;
  // constexpr int ccc = c;

  double *ptr = &a;
  std::cout << *f(f(ptr));

  // std::cout << a;
}
