# Problem: Codeforces 17A - Noldbach Problem (Rating: 1000)
# Link: https://codeforces.com/problemset/problem/17/A
# Pattern: Sieve of Eratosthenes + Adjacent Prime State Tracking
# Complexity: O(N log log N) Time | O(N) Space

import math


def noldbach_sieve(limit: int) -> list[int]:
    is_prime = [True] * (limit + 1)
    is_prime[0] = is_prime[1] = False

    for p in range(2, math.isqrt(limit) + 1):
        if is_prime[p]:
            for i in range(p * p, limit + 1, p):
                is_prime[i] = False

    valid_noldbach = []
    prev = 2
    for num in range(3, limit + 1):
        if is_prime[num]:
            candidate = prev + num + 1
            if candidate > limit:
                break
            if is_prime[candidate]:
                valid_noldbach.append(candidate)
            prev = num

    return valid_noldbach


def solve() -> None:
    lst = noldbach_sieve(1000)
    n, k = map(int, input().split())

    count = sum(1 for m in lst if m <= n)
    print("YES" if count >= k else "NO")


if __name__ == "__main__":
    solve()
