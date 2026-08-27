#pragma once

#include <string>
using namespace std;

template <typename T, typename F> auto mySum(T a, F b) -> decltype(a + b) {
  return a + b;
}

template <> string mySum<string, string>(string a, string b) {
  int sum = stoi(a) + stoi(b);
  return to_string(sum);
}

// Basecase
template <typename T> T mySum(const T &t) { return t; }

template <typename First, typename... Rest>
auto mySum(const First &first, const Rest &...rest) {
  return first + mySum(rest...);
}

template <typename T, typename F> auto myAverage(T a, F b) {
  return (a + b) / 2.0;
}

template <typename... Args> auto myAverage(const Args &...args) {
  return static_cast<double>(mySum(args...)) / sizeof...(args);
}
