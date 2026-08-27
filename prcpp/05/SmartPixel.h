#pragma once

#include "Mode.h"
#include "RGB.h"
#include <compare>
#include <cstdint>
#include <ostream>
#include <string_view>

using namespace std;

class SmartPixel {
  uint8_t m_red, m_green, m_blue;
  Mode m_mode;

public:
  SmartPixel();
  SmartPixel(uint8_t red, uint8_t green, uint8_t blue);
  SmartPixel(uint8_t red, uint8_t green, uint8_t blue, Mode mode);

  ~SmartPixel();

  SmartPixel(const SmartPixel &other);
  SmartPixel(RGB rgb);

  SmartPixel &operator=(const SmartPixel &other);

  static string_view modeToText(Mode mode);

  // bool operator<(const SmartPixel &s) const {
  //   if (m_red < s.m_red)
  //     return true;
  //   if (m_red == s.m_red) {
  //     if (m_green < s.m_green)
  //       return true;
  //   }
  //
  //   return false;
  // }

  friend ostream &operator<<(ostream &os, const SmartPixel &p);

  SmartPixel &setColor(uint8_t red, uint8_t green, uint8_t blue);
  SmartPixel &setMode(Mode mode);
};
