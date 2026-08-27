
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

struct Test {
  double m_x, m_y, m_z;
};

int main() {
  // SmartPixelStrip strip{
  //     SmartPixel(255, 0, 0, Mode::Blink),
  //     SmartPixel(0, 255, 0, Mode::Blink),
  //     SmartPixel(0, 0, 255, Mode::Blink),
  // };
  //
  // cout << strip << endl;
  //
  // SmartPixelStrip s1 = createStrip(3);
  //
  // strip[1] = strip[2];
  // cout << strip << endl;

  // if (strip[1] < strip[2]) {
  // }
  // if (strip[0] == strip[1]) {
  // }

  cout << "test size: " << sizeof(Test{}) << endl;
  return 0;
}
