#pragma once

#include <ostream>
#include <string>

// private per default
class Person {
  std::string m_name;
  int m_age = 0;

public:
  Person(const std::string name, int age) : m_name(name), m_age(age) {}

  void setAge(int age) { m_age = age; }

  friend std::ostream &operator<<(std::ostream &os, const Person &p) {
    return os << p.m_name << " is " << p.m_age << " years old.";
  }
};
