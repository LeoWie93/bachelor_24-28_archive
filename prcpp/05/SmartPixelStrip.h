
#include "SmartPixel.h"
#include <algorithm>
#include <cstddef>
#include <initializer_list>
#include <iterator>
#include <memory>

class SmartPixelStrip {
  size_t m_count;
  unique_ptr<SmartPixel[]> m_pixels;

public:
  SmartPixelStrip();
  SmartPixelStrip(int count);
  SmartPixelStrip(initializer_list<SmartPixel> pixels);

  // Copy constructor
  SmartPixelStrip(const SmartPixelStrip &other);
  // Assignconstructor
  SmartPixelStrip &operator=(const SmartPixelStrip &other);
  // moveconstructor
  SmartPixelStrip(SmartPixelStrip &&other);
  // Destructor
  ~SmartPixelStrip();

  SmartPixelStrip &operator=(SmartPixelStrip &&other);

  friend ostream &operator<<(ostream &os, const SmartPixelStrip &p);

  SmartPixel &operator[](size_t index) { return m_pixels[index]; }
  const SmartPixel &operator[](size_t index) const { return m_pixels[index]; }

  void sort() { std::sort(m_pixels.get(), m_pixels.get() + m_count); }
};
