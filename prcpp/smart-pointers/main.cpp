
#include "Person.h"
#include <iostream>
#include <memory>

void foo(std::shared_ptr<Person> p) {
  std::cout << p.get() << '\n';
  std::cout << p.use_count() << '\n';
}

int main() {
  auto hanna = std::make_unique<Person>("Hanna", 21);
  auto alex = std::make_shared<Person>("Alex", 28);

  std::cout << alex.use_count() << '\n';
  foo(alex);
  std::cout << alex.use_count() << '\n';
}
