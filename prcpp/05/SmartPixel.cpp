#include "SmartPixel.h"

#include <iostream>
#include <ostream>
#include <string_view>

using namespace std;

SmartPixel::SmartPixel()
    : m_red(0), m_green(0), m_blue(0), m_mode(Mode::Static) {
  cout << "SmartPixel() Konstruktor aufgerufen: " << *this << endl;
}

SmartPixel::SmartPixel(uint8_t red, uint8_t green, uint8_t blue)
    : m_red(red), m_green(green), m_blue(blue), m_mode(Mode::Static) {
  cout << "SmartPixel(red, green, blue) Konstruktor aufgerufen: " << *this
       << endl;
}

SmartPixel::SmartPixel(uint8_t red, uint8_t green, uint8_t blue, Mode mode)
    : m_red(red), m_green(green), m_blue(blue), m_mode(mode) {
  cout << "SmartPixel(red, green, blue, mode) Konstruktor aufgerufen: " << *this
       << endl;
}

SmartPixel::~SmartPixel() {
  cout << "Destruktor aufgerufen: " << *this << endl;
}

string_view SmartPixel::modeToText(Mode mode) {
  switch (mode) {
  case Mode::Static:
    return "Static";
  case Mode::Blink:
    return "Blink";
  default:
    return "Unknown";
  }
}

SmartPixel::SmartPixel(const SmartPixel &other)
    : m_red(other.m_red), m_green(other.m_green), m_blue(other.m_blue),
      m_mode(other.m_mode) {
  cout << "copy constructor: " << *this << endl;
}

SmartPixel::SmartPixel(RGB rgb)
    : m_red(rgb.r), m_green(rgb.g), m_blue(rgb.b), m_mode(Mode::Static) {
  cout << "SmartPixel(RGB) Konstruktor aufgerufen: " << *this << endl;
}

SmartPixel &SmartPixel::operator=(const SmartPixel &other) {
  if (this == &other) {
    return *this;
  }
  m_red = other.m_red;
  m_green = other.m_green;
  m_blue = other.m_blue;
  m_mode = other.m_mode;
  cout << "assignment operator: " << *this << endl;
  return *this;
}

ostream &operator<<(ostream &os, const SmartPixel &p) {
  os << "RGB(" << static_cast<int>(p.m_red) << ", "
     << static_cast<int>(p.m_green) << ", " << static_cast<int>(p.m_blue) << ")"
     << " Mode=" << SmartPixel::modeToText(p.m_mode);
  return os;
}

SmartPixel &SmartPixel::setColor(uint8_t red, uint8_t green, uint8_t blue) {
  m_red = red;
  m_green = green;
  m_blue = blue;
  return *this;
}

SmartPixel &SmartPixel::setMode(Mode mode) {
  m_mode = mode;
  return *this;
}
