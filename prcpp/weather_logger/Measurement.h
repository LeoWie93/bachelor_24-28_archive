/*
 * Measurement.h -- "Stream I/O"
 */

#pragma once

#include <algorithm>
#include <chrono>
#include <filesystem>
#include <fstream>
#include <iomanip>
#include <ios>
#include <iostream>
#include <istream>
#include <numeric>
#include <ostream>
#include <string>
#include <type_traits>
#include <vector>

using namespace std;
using namespace std::chrono;
namespace fs = std::filesystem;

using Date = year_month_day;
using Temperature = double;

// ============================================================================
// Aufgabe 1
// ============================================================================

struct Measurement {
  Date date; // chrono::year_month_day
  Temperature value;
  char unit; // 'C', 'F' oder 'K'

  //       Ausgabeformat: [2026-05-07] 18.5 C
  friend ostream &operator<<(ostream &os, const Measurement &m) {
    return os << "[" << m.date << "] " << m.value << " C";
  }

  friend istream &operator>>(istream &is, Measurement &m) {
    // return is >> chrono::parse("%F", m.date) >> m.value >> m.unit;
    is >> chrono::parse("%F", m.date);
    is >> m.value;
    is >> m.unit;
    return is;
  }
};

// ============================================================================
// Aufgabe 2
// ============================================================================

void printTable(const vector<Measurement> &data) {
  cout << left << setw(11) << "Date" << " " << right << setw(5) << "Value"
       << " "
       << "Unit" << endl
       << fixed << setprecision(2);

  for (Measurement m : data) {
    cout << left << setw(12) << m.date << right << setw(5) << m.value << " "
         << m.unit << endl;
  }
}

// ============================================================================
// Aufgabe 3 -- Validierung
// ============================================================================

bool isValidUnit(char u) { return u == 'C' || u == 'F' || u == 'K'; }

Measurement readValidMeasurement() {
  Measurement m;
  bool ok = false;

  while (!ok) {
    if (!(cin >> m)) {
      cin.clear();
      string rest;
      getline(cin, rest);
      cout << "Format error" << endl;
    } else if (!m.date.ok()) {
      cout << "Date not valid -- " << m.date << endl;
    } else if (!isValidUnit(m.unit)) {
      cout << "Unit must be K,C or F" << endl;
    } else {
      ok = true;
    }
  }
  return m;
}

// ============================================================================
// Aufgabe 5
// ============================================================================

double fahrenheitToCelsius(double f) { return (f - 32.0) * 5.0 / 9.0; }
double kelvinToCelsius(double k) { return k - 273.15; }

double toCelsius(double value, char unit) {
  double celsius = value;
  if (unit == 'F') {
    celsius = fahrenheitToCelsius(value);
  } else if (unit == 'K') {
    celsius = kelvinToCelsius(value);
  }
  return celsius;
}

// Aufgabe 5 wird in main.cpp geloest (Datei lesen, umrechnen, neue Datei
// schreiben).

// ============================================================================
// Aufgabe 6
// ============================================================================
static_assert(is_trivially_copyable_v<Measurement>);

void saveBinary(const fs::path &path, const vector<Measurement> &data) {
  // TODO
}

vector<Measurement> loadBinary(const fs::path &path) {
  // TODO
  return {};
}
