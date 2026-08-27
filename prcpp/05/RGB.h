
#include <cstdint>

struct RGB {
  uint8_t r, g, b;
};

struct RGB565 {
  unsigned short r : 5;
  unsigned short g : 6;
  unsigned short b : 5;
};

// #pragma pack(1) // standard packing überschreiben: genau 1 Byte verwenden ->
//                 // kein Padding mehr
// struct alignas(4) Pixel { // verwendet 4 Byte Alignment
//   bool isOn;
//   Point position;
//   RGB rgb;
// };
// #pragma pack() // auf standard packing zurück
