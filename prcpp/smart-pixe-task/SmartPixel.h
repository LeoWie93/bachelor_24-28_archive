

#pragma once
#include "Mode.h"
#include <cstdint>
#include <string>

class SmartPixel {
private:
  uint8_t m_red, m_green, m_blue;
  Mode m_mode;

public:
  SmartPixel();
  SmartPixel(uint8_t red, uint8_t green, uint8_t blue,
             Mode mode = Mode::Static);
  ~SmartPixel();

  static std::string const modeToText(Mode mode);
  void printState() const;
};
