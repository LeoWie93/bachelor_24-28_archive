#pragma once

#include "Pair.hpp"
#include <array>
#include <cstddef>
#include <iostream>
#include <ostream>

using namespace std;

template <typename T1, typename T2, size_t N>
class WeightValuePairs : public array<Pair<T1, T2>, N> {
public:
  WeightValuePairs(array<Pair<T1, T2>, N> items)
      : array<Pair<T1, T2>, N>(items) {}

  friend ostream &operator<<(ostream &os, const WeightValuePairs &wvp) {
    os << "[";

    for (size_t i = 0; i < N; i++) {
      if (i != 0) {
        os << ", ";
      }
      os << wvp[i];
    }

    return os << "]";
  }
};

template <size_t N>
class WeightValuePairs<double, double, N>
    : public array<Pair<double, double>, N> {
public:
  WeightValuePairs(array<Pair<double, double>, N> items)
      : array<Pair<double, double>, N>(items) {}

  double weightedAverage() const {
    double num = 0.0;
    double den = 0.0;

    for (size_t i = 0; i < N; i++) {
      num += (*this)[i].first() * (*this)[i].second();
      den += (*this)[i].first();
    }

    return den != 0.0 ? num / den : 0.0;
  }

  friend ostream &operator<<(ostream &os, const WeightValuePairs &wvp) {
    os << "[";

    for (size_t i = 0; i < N; i++) {
      if (i != 0) {
        os << ", ";
      }
      os << wvp[i];
    }

    return os << "]; weighted average=" << wvp.weightedAverage();
  }
};
