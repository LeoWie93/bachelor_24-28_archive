#pragma once

#include <array>
#include <cstddef>

using namespace std;

// TODO add constraint for L,M, R?
struct Move {
  char from, to; // 'L', 'M', 'R'
};

template <int N> struct Hanoi {
  static constexpr size_t total = (1 << N) - 1;
  array<Move, total> moves{};

  constexpr Hanoi() {
    size_t i = 0;
    solve(i, N, 'L', 'R', 'M');
  }

private:
  constexpr void solve(size_t &i, size_t n, char from, char to, char via) {
    if (!n)
      return;

    solve(i, n - 1, from, via, to);
    moves[i++] = {from, to};
    solve(i, n - 1, via, from, to);
  }
};
