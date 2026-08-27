#pragma once

#include <iostream>
#include <ostream>
#include <utility>

using namespace std;

template <typename T, typename F> class Pair {
  T m_first;
  F m_second;

public:
  Pair(T a, F b) : m_first(a), m_second(b) {}

  T first() const { return m_first; }
  F second() const { return m_second; }

  friend ostream &operator<<(ostream &os, const Pair &p) {
    return os << "(" << p.m_first << ", " << p.m_second << ")";
  }
};

template <typename T1, typename T2>
Pair<T1, T2> makePair(T1 &&first, T2 &&second) {
  return Pair<T1, T2>(std::forward<T1>(first), std::forward<T2>(second));
}
