
#include "SmartPixel.h"
#include "SmartPixelStrip.h"
#include <cstddef>
#include <cstdint>
#include <iostream>

SmartPixelStrip createStrip(size_t count) {
  SmartPixelStrip strip(count);

  for (size_t i = 0; i < count; i++) {
    const auto c = static_cast<uint8_t>(i % 256);
    strip[i].setColor(c, c, c).setMode(Mode::Static);
  }

  return strip;
}

int main() {
  SmartPixelStrip strip{
      SmartPixel(255, 0, 0, Mode::Blink),
      SmartPixel(0, 255, 0, Mode::Blink),
      SmartPixel(0, 0, 255, Mode::Blink),
  };

  cout << strip;

  SmartPixelStrip s1 = createStrip(3);
  return 0;
}
