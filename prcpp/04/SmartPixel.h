#pragma once

#include "Mode.h"
#include <cmath>
#include <cstdint>
#include <iostream>
#include <ostream>
#include <string_view>
#include <strstream>

using namespace std;

struct RGB {
  uint8_t r, g, b;
};

struct RGB565 {
  unsigned short r : 5;
  unsigned short g : 6;
  unsigned short b : 5;
};

struct Point {
  int m_x, m_y;
};

// #pragma pack(1) // standard packing überschreiben: genau 1 Byte verwenden ->
//                 // kein Padding mehr
// struct alignas(4) Pixel { // verwendet 4 Byte Alignment
//   bool isOn;
//   Point position;
//   RGB rgb;
// };
// #pragma pack() // auf standard packing zurück

struct Pixel {
  bool isOn;
  RGB rgb;
  Point position;
};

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

  friend ostream &operator<<(ostream &os, const SmartPixel &p);

  SmartPixel &setColor(uint8_t red, uint8_t green, uint8_t blue);
  SmartPixel &setMode(Mode mode);
};
