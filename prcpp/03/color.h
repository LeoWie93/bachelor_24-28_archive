

#pragma once

#include <cstdint>
#include <ostream>
enum class Color { Red, Green, Blue };

inline std::ostream &operator<<(std::ostream &os, const Color &color) {
  switch (color) {
  case Color::Red:
    os << "Red";
    break;
  case Color::Green:
    os << "Green";
    break;
  case Color::Blue:
    os << "Blue";
    break;
  default:
    os << "Unknown";
  }
  return os;
}
