# Problem: 26A - Almost Prime
# Link: https://codeforces.com/problemset/problem/26/A
# Pattern: Number Theory (Distinct Prime Factor Counting Sieve)
# Time: O(N log log N) | Space: O(N)

import sys


def solve():
    data = sys.stdin.read().split()
    if not data:
        return

    n = int(data[0])
    distinct_primes = [0] * (n + 1)

    for p in range(2, n + 1):
        if distinct_primes[p] == 0:  # p is prime
            for multiple in range(p, n + 1, p):
                distinct_primes[multiple] += 1

    ans = sum(1 for x in range(2, n + 1) if distinct_primes[x] == 2)
    print(ans)


if __name__ == "__main__":
    solve()