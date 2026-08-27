
#include "SmartPixelStrip.h"
#include <iostream>
#include <utility>

using namespace std;
// ### Constructors

SmartPixelStrip::SmartPixelStrip() : SmartPixelStrip(0) {
  cout << "Empty strip created." << endl;
}

SmartPixelStrip::SmartPixelStrip(int count)
    : m_count(count), m_pixels(new SmartPixel[count]) {
  cout << "Created strip with: " << m_count << "pixels" << endl;
}

SmartPixelStrip::SmartPixelStrip(initializer_list<SmartPixel> pixels)
    : SmartPixelStrip(pixels.size()) {
  int i = 0;
  for (const SmartPixel &pixel : pixels) {
    m_pixels[i] = pixel;
    i++;
  }
}

// deconstructor
SmartPixelStrip::~SmartPixelStrip() { cout << "Strip gelöscht" << endl; }

// copy constructor (deep copy)
SmartPixelStrip::SmartPixelStrip(const SmartPixelStrip &other)
    : m_count(other.m_count),
      m_pixels(make_unique<SmartPixel[]>(other.m_count)) {
  for (int i = 0; i < other.m_count; i++) {
    m_pixels[i] = other.m_pixels[i]; // deep copy - copy values
  }

  cout << "Strip deeply copied" << endl;
}

// move constructor
SmartPixelStrip::SmartPixelStrip(SmartPixelStrip &&other)
    : m_count(std::exchange(other.m_count, 0)),
      m_pixels(std::exchange(other.m_pixels, nullptr)) {
  cout << "move constructor" << endl;
}

// ### Operators

SmartPixelStrip &SmartPixelStrip::operator=(const SmartPixelStrip &other) {
  std::cout << "strip assignment operator" << std::endl;
  if (this != &other) {
    return *this;
  }

  m_count = other.m_count;
  m_pixels = make_unique<SmartPixel[]>(other.m_count);
  // auto up = std::make_unique<SmartPixel[]>(m_count);
  // m_pixels = up;
  for (int i = 0; i < m_count; i++) {
    m_pixels[i] = other.m_pixels[i];
  }

  return *this;
}

SmartPixelStrip &SmartPixelStrip::operator=(SmartPixelStrip &&other) {
  cout << "strip moving operator" << endl;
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

// ### Methods
