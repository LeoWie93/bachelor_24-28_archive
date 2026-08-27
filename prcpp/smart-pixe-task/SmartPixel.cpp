

#include "SmartPixel.h"
#include <cstdint>
#include <iostream>
#include <string>
SmartPixel::SmartPixel()
    : m_red(1), m_green(0), m_blue(0), m_mode(Mode::Static) {
  printState();
}

SmartPixel::SmartPixel(uint8_t red, uint8_t green, uint8_t blue, Mode mode)
    : m_red(red), m_green(green), m_blue(blue), m_mode(mode) {
  printState();
}

SmartPixel::~SmartPixel() {
  std::cout << "Destructor call";
  printState();
}

std::string const SmartPixel::modeToText(Mode mode) {
  switch (mode) {
  case Mode::Static:
    return "Static";
  case Mode::Blink:
    return "Blink";
  default:
    return "Unknown";
  }
}

void SmartPixel::printState() const {
  std::cout << "RGB(" << static_cast<int>(m_red) << ", "
            << static_cast<int>(m_green) << ", " << static_cast<int>(m_blue)
            << "), Mode=" << modeToText(m_mode) << "" << std::endl;
}
