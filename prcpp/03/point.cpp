
#include "point.h"
#include <iostream>

using namespace std;

void Point::print() const {
  cout << "Punkt (" << m_x << "," << m_y << "," << m_z << ") hat Farbe "
       << getColor() << endl;
}
