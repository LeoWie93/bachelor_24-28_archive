/*
 * Vector.hpp -- "Metaprogramming und Concepts"
 */

#pragma once

// Header fuer die Basis-Vector-Klasse (Aufgabe 1)
#include <algorithm>
#include <cassert>
#include <concepts>
#include <cstddef>
#include <initializer_list>
#include <memory>
#include <stdexcept>
#include <type_traits>
#include <utility>

inline constexpr size_t ShortCapacity = 4;

// ============================================================================
// Aufgabe 2
// ============================================================================

template <size_t N> struct NextPow2 {
  static constexpr size_t value = 2 * NextPow2<(N + 1) / 2>::value;
};

template <> struct NextPow2<0> {
  static constexpr size_t value = 1;
};

template <> struct NextPow2<1> {
  static constexpr size_t value = 1;
};

// ============================================================================
// Aufgabe 3
// ============================================================================

constexpr size_t nextPow2(size_t n) noexcept {
  size_t value = 2;

  while (value < n) {
    // value *= value << 2;
    value *= 2;
  }

  return value;
}

// ============================================================================
// Aufgabe 6
// ============================================================================

template <typename T>
concept VectorElement = std::copyable<T> && requires(T a, T b) {
  { a + b } -> std::convertible_to<T>;
  { a - b } -> std::convertible_to<T>;
  { a * b } -> std::convertible_to<T>;
  { -a } -> std::convertible_to<T>;
};

// ============================================================================
// Aufgabe 1
// ============================================================================

template <typename T> class Vector {
  size_t m_size;
  size_t m_capacity;

  T m_short[ShortCapacity];
  std::unique_ptr<T[]> m_data;

  void ensureCapacity(size_t newCapacity) {
    assert(m_capacity >= ShortCapacity);
    if (newCapacity > m_capacity) {
      while (m_capacity < newCapacity)
        m_capacity = m_capacity * 2;
      auto data = std::make_unique<T[]>(m_capacity);
      for (size_t i = 0; i < m_size; ++i)
        data[i] = (*this)[i];
      m_data = std::move(data);
    }
  }

  bool isShort() const noexcept { return !m_data; }

public:
  Vector() noexcept
      : m_size(0), m_capacity(ShortCapacity), m_short{}, m_data(nullptr) {}

  explicit Vector(size_t size, T initialValue = T{})
      : m_size(size), m_capacity(std::max(size, ShortCapacity)),
        m_data(m_capacity > ShortCapacity ? std::make_unique<T[]>(m_capacity)
                                          : nullptr) {
    for (size_t i = 0; i < m_size; ++i)
      (*this)[i] = initialValue;
  }

  Vector(const std::initializer_list<T> &init)
      : m_size(init.size()), m_capacity(std::max(init.size(), ShortCapacity)),
        m_data(m_capacity > ShortCapacity ? std::make_unique<T[]>(m_capacity)
                                          : nullptr) {
    size_t i = 0;
    for (const T &v : init)
      (*this)[i++] = v;
  }

  size_t size() const noexcept { return m_size; }
  size_t capacity() const noexcept { return m_capacity; }
  bool empty() const noexcept { return m_size == 0; }

  T operator[](size_t i) const {
    if (i >= m_size)
      throw std::out_of_range("out of range");
    return isShort() ? m_short[i] : m_data[i];
  }
  T &operator[](size_t i) {
    if (i >= m_size)
      throw std::out_of_range("out of range");
    return isShort() ? m_short[i] : m_data[i];
  }

  void push_back(const T &value) {
    ensureCapacity(m_size + 1);
    (*this)[m_size++] = value;
  }

  // ========================================================================
  // Aufgabe 4
  // ========================================================================

  template <typename U = T>
  std::enable_if_t<std::is_arithmetic_v<T> && std::is_convertible_v<T, U>, U>
  norm2() const {
    U s{};
    for (size_t i = 0; i < m_size; ++i)
      s += (*this)[i] * (*this)[i];
    return s;
  }

  // ========================================================================
  // Aufgabe 5
  // ========================================================================

  // TODO: norm2c() mit requires (std::floating_point<T> || std::integral<T>)
  // implementieren
  template <typename U = T>
    requires(std::floating_point<U> || std::integral<U>)
  U norm2c() const {
    U s{};
    for (size_t i = 0; i < m_size; ++i)
      s += (*this)[i] * (*this)[i];
    return s;
  }
};
