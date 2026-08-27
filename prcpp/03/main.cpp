

#include "point.h"
#include <memory>
int main() {
  {
    Point p;
    p.print();
  }

  std::unique_ptr<Point> up;
  {
    up = std::make_unique<Point>();
    up->print();
  }

  up->print();
}
