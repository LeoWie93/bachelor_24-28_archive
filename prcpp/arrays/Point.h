#pragma once

#include "iostream"
#include <cmath>
#include <iterator>
#include <ostream>

// public per default
struct Point {
  int m_x, m_y;

  // Point(int x, int y) : m_x(x), m_y(y) {}

  double dist(const Point &p) {
    const int dx = p.m_x - m_x;
    const int dy = p.m_y - m_y;

    return hypot(dx, dy);
  }

  friend std::ostream &operator<<(std::ostream &os, const Point &p) {
    return os << '(' << p.m_x << ',' << p.m_y << ')';
  }
};
