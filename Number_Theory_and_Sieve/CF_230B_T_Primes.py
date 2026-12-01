# Problem: 230B - T-primes
# Link: https://codeforces.com/problemset/problem/230/B
# Pattern: Number Theory (Prime Squares) + Sieve of Eratosthenes
# Time: O(M log log M + N) | Space: O(M) where M = 10^6

import math
import sys


def sieve_of_eratosthenes(n: int) -> list[bool]:
    is_prime = [True] * (n + 1)
    is_prime[0] = is_prime[1] = False

    for p in range(2, math.isqrt(n) + 1):
        if is_prime[p]:
            for i in range(p * p, n + 1, p):
                is_prime[i] = False
    return is_prime


def solve():
    data = sys.stdin.read().split()
    if not data:
        return

    # Max x is 10^12, so max square root is 10^6
    is_prime = sieve_of_eratosthenes(10**6)
    out = []

    # data[0] is n; data[1:] are the n query integers
    for s in data[1:]:
        num = int(s)
        root = math.isqrt(num)
        if root * root == num and is_prime[root]:
            out.append("YES")
        else:
            out.append("NO")

    sys.stdout.write("\n".join(out) + "\n")


if __name__ == "__main__":
    solve()