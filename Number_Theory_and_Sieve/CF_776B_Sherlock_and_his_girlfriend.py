# Problem: Codeforces 776B - Sherlock and his girlfriend (Rating: 1200)
# Link: https://codeforces.com/problemset/problem/776/B
# Pattern: Sieve of Eratosthenes + Bipartite Prime/Composite Coloring
# Complexity: O(N log log N) Time | O(N) Space

import math


def sieve_coloring(limit: int) -> list[str]:
    is_prime = [True] * (limit + 1)
    is_prime[0] = is_prime[1] = False

    for p in range(2, math.isqrt(limit) + 1):
        if is_prime[p]:
            for i in range(p * p, limit + 1, p):
                is_prime[i] = False

    # Primes get color 1; composites get color 2 (no prime-prime or composite-composite conflicts)
    return ["1" if is_prime[i] else "2" for i in range(2, limit + 1)]


def solve() -> None:
    n = int(input())
    print(2 if n > 2 else 1)
    print(" ".join(sieve_coloring(n + 1)))


if __name__ == "__main__":
    solve()
