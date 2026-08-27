#pragma once

#include "Point.h"
#include "RGB.h"

struct Pixel {
  bool isOn;
  RGB rgb;
  Point position;
};
