
#include <cstdint>
#include <cstdio>
#include <iostream>
#include <stdint.h>

using namespace std;

using MyType = uint64_t;                 // C++ syntax
typedef unsigned long long int MyType64; // C synta

int g_logLevel;              // g_ global Variable in the data segment
static int s_moduleVariable; // modulvariable in data segment
int x;

#ifdef _DEBUG
void foo1() { cout << g_logLevel << " v1 " << s_moduleVariable << endl; }
#else
void foo1() { cout << g_logLevel << " v2 " << s_moduleVariable << endl; }
#endif

// namespace space1 {
// void foo1() { cout << g_logLevel << " " << s_moduleVariable << endl; }
// } // namespace space1

int main() {
  int x = 5;
  cout << "x = " << x << endl;
  cout << "global x = " << ::x << endl;

  // space1::foo1();
  foo1();

  cout << "char" << "\tueses " << sizeof(char) << " byte(s)" << endl;
  cout << "bool" << "\tueses " << sizeof(bool) << " byte(s)" << endl;
  cout << "short" << "\tueses " << sizeof(short) << " byte(s)" << endl;
  cout << "int" << "\tueses " << sizeof(int) << " byte(s)" << endl;
  cout << "long" << "\tueses " << sizeof(long) << " byte(s)" << endl;
  cout << "long long" << "\tueses " << sizeof(long long) << " byte(s)" << endl;
  cout << "float" << "\tueses " << sizeof(float) << " byte(s)" << endl;
  cout << "double" << "\tueses " << sizeof(double) << " byte(s)" << endl;
  cout << "long double" << "\tueses " << sizeof(long double) << " byte(s)"
       << endl;

  cout << "size_t" << "\tueses " << sizeof(size_t) << " byte(s)" << endl;
  cout << "pointer" << "\tueses " << sizeof(__intptr_t) << " byte(s)" << endl;

  cout << "uint16_t" << "\tueses " << sizeof(uint16_t) << " byte(s)" << endl;
  cout << "uint32_t" << "\tueses " << sizeof(uint32_t) << " byte(s)" << endl;
  cout << "uint64_t" << "\tueses " << sizeof(uint64_t) << " byte(s)" << endl;

  unsigned int a = 0;
  cout << sizeof(a);
}
