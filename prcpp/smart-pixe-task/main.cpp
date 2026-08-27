

#include "SmartPixel.h"
#include <memory>

int main() {
  SmartPixel sp = SmartPixel(); // default constructormain.cpp
  SmartPixel sp2 = SmartPixel(2, 0, 0, Mode::Blink);      // generic constructor
  SmartPixel *sp3 = new SmartPixel(3, 0, 0, Mode::Blink); // needs delete
  SmartPixel sp4(4, 0, 0, Mode::Blink);
  auto sp5 = std::make_unique<SmartPixel>(5, 0, 0, Mode::Blink);

  {
    SmartPixel sp6 = SmartPixel(6, 0, 0, Mode::Blink);
  }

  SmartPixel &x = *sp3;
  SmartPixel *y = &sp4;
}
