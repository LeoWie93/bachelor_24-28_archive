
#pragma once

#include "color.h"

class Point {
  double m_x, m_y, m_z;
  Color m_color;

public:
  Color getColor() const { return m_color; }
  void print() const;
};
