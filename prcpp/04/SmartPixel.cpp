#include "SmartPixel.h"
#include "SmartPixelStrip.h"

#include <cstddef>
#include <initializer_list>
#include <iostream>
#include <iterator>
#include <memory>
#include <ostream>
#include <string_view>
#include <utility>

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
  cout << "Kopierkonstruktor aufgerufen: " << *this << endl;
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
  cout << "Zuweisungsoperator aufgerufen: " << *this << endl;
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

SmartPixelStrip::SmartPixelStrip() : SmartPixelStrip(0) {
  cout << "Empty strip created." << endl;
}

SmartPixelStrip::SmartPixelStrip(int count)
    : m_count(count), m_pixels(new SmartPixel[count]) {
  cout << "Strip mit: " << m_count << "Pixeln erstellt" << endl;
}

SmartPixelStrip::SmartPixelStrip(initializer_list<SmartPixel> pixels)
    : SmartPixelStrip(pixels.size()) {
  int i = 0;
  for (const SmartPixel &pixel : pixels) {
    m_pixels[i] = pixel;
    i++;
  }
}

// Dekonstruktor
SmartPixelStrip::~SmartPixelStrip() { cout << "Strip gelöscht" << endl; }

// Kopierkonstruktor (deep copy)
SmartPixelStrip::SmartPixelStrip(const SmartPixelStrip &other)
    : m_count(other.m_count),
      m_pixels(make_unique<SmartPixel[]>(other.m_count)) {
  for (int i = 0; i < other.m_count; i++) {
    m_pixels[i] = other.m_pixels[i]; // deep copy - nur Werte kopieren, nicht
  }
  cout << "Strip deeply copied" << endl;
}

SmartPixelStrip &SmartPixelStrip::operator=(const SmartPixelStrip &other) {
  if (this != &other) {
    return *this;
  }

  m_pixels = make_unique<SmartPixel[]>(other.m_count);
  m_count = other.m_count;
  for (int i = 0; i < m_count; i++) {
    m_pixels[i] = other.m_pixels[i];
  }

  return *this;
}

SmartPixelStrip::SmartPixelStrip(SmartPixelStrip &&other)
    : m_count(std::exchange(other.m_count, 0)),
      m_pixels(std::exchange(other.m_pixels, nullptr)) {
  cout << "Movingconstructor" << endl;
}

SmartPixelStrip &SmartPixelStrip::operator=(SmartPixelStrip &&other) {
  cout << "Movingoperator" << endl;
  if (this != &other) {
    return *this;
  }

  std::swap(m_count, other.m_count);
  std::swap(m_pixels, other.m_pixels);
  return *this;
}

ostream &operator<<(ostream &os, const SmartPixelStrip &p) {
  os << "Strip[" << p.m_count << " Pixel]" << endl;

  for (size_t i = 0; i < p.m_count; i++) {
    os << "  [" << i << "]" << p.m_pixels[i] << endl;
  }

  return os;
}

const SmartPixel &SmartPixelStrip::operator[](size_t index) const {
  return m_pixels[index];
}
