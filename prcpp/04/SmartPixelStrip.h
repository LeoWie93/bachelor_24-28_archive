
#include "SmartPixel.h"
#include <cstddef>
#include <initializer_list>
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
  // Destructor
  ~SmartPixelStrip();
  // Assignconstructor
  SmartPixelStrip &operator=(const SmartPixelStrip &other);

  // moveconstructor
  SmartPixelStrip(SmartPixelStrip &&other);
  SmartPixelStrip &operator=(SmartPixelStrip &&other);

  friend ostream &operator<<(ostream &os, const SmartPixelStrip &p);
  SmartPixel &operator[](size_t index);
  const SmartPixel &operator[](size_t index) const;
};
