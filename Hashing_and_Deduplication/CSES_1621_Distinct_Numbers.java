// Problem: CSES 1621 - Distinct Numbers
// Pattern: Hashing and Deduplication (HashSet O(1) Average Lookup)
// Time Complexity: O(n) average | Space Complexity: O(n)
// Link: https://cses.fi/problemset/task/1621

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());

        // Pre-allocate capacity (n * 2) to prevent expensive internal rehashing
        HashSet<Integer> distinct = new HashSet<>(n * 2);

        for (int i = 0; i < n; i++) {
            int x = Integer.parseInt(st.nextToken());
            distinct.add(x);
        }

        System.out.println(distinct.size());
    }
}