/*
 * Problem: Same Differences (Codeforces 1520D)
 * Link: https://codeforces.com/problemset/problem/1520/D
 * Pattern: Algebraic Key Transformation + Equivalence Class Bucketing (Anti-Hash Safe)
 * Time Complexity: O(N log N) guaranteed per test case
 * Space Complexity: O(N) for storing frequency buckets in a Red-Black Tree
 *
 * Key Invariants & Notes:
 * 1. Index Decoupling: Rearrange a_j - a_i = j - i into a_j - j = a_i - i so each index
 *    maps independently to a single normalized bucket key (b_k = a_k - k).
 * 2. Combinatorial Pair Counting: Any two elements in the same bucket of size k form a valid
 *    pair, contributing k * (k - 1) / 2 pairs.
 * 3. Anti-Hash & Overflow Guards: TreeMap prevents O(N^2) hash-collision hacks on Codeforces,
 *    and casting (long) k * (k - 1) / 2 prevents 32-bit overflow up to ~2 * 10^10 pairs.
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class CF_1520D_Same_Differences {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out, false);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());

        for (int i = 0; i < t; i++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());
            TreeMap<Integer, Integer> freq = new TreeMap<>();
            for (int j = 0; j < n; j++) {
                int val = Integer.parseInt(st.nextToken());
                int key = val - j;
                freq.put(key, freq.getOrDefault(key, 0) + 1);
            }

            long ans = 0;
            for (int k : freq.values()) {
                ans += (long) k * (k - 1) / 2;
            }
            out.println(ans);
        }

        out.flush();
        out.close();
    }
}