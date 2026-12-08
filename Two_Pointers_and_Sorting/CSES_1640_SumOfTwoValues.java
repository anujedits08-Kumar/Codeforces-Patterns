/*
 * Problem: Sum of Two Values (CSES 1640)
 * Link: https://cses.fi/problemset/task/1640
 * Pattern: Sort with Original Indices + Converging Two Pointers (Anti-Hash Safe)
 * Time Complexity: O(N log N) guaranteed (TimSort on Object[] avoids Dual-Pivot Quicksort O(N^2))
 * Space Complexity: O(N) to store (value, original_index) pairs
 *
 * Key Invariants & Notes:
 * 1. Anti-Hash Protection: Adversarial tests (e.g., x_{i+1} = (5*x_i + 1) mod (2^20 + 1)) degrade
 *    un-salted HashMap/dict lookups to O(N^2). Pairing values with 1-based indices and sorting
 *    eliminates hash dependency completely.
 * 2. Two-Pointer Monotonicity: On a sorted array, if arr[left] + arr[right] < x, arr[left] cannot
 *    pair with any element <= arr[right] to reach x, so advancing left++ never skips a valid pair.
 * 3. Overflow Guard: Cast to `long` when adding values up to 10^9, and use Integer.compare() in
 *    compareTo() instead of subtraction.
 */

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class CSES_1640_SumOfTwoValues {
    private static class Pair implements Comparable<Pair> {
        final int val;
        final int idx;

        Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }

        @Override
        public int compareTo(Pair other) {
            return Integer.compare(this.val, other.val);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());

        Pair[] arr = new Pair[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            int val = Integer.parseInt(st.nextToken());
            arr[i] = new Pair(val, i + 1); // 1-based indexing required by problem
        }

        Arrays.sort(arr);

        int left = 0;
        int right = n - 1;
        boolean found = false;

        while (left < right) {
            long sum = (long) arr[left].val + arr[right].val;

            if (sum == x) {
                out.println(arr[left].idx + " " + arr[right].idx);
                found = true;
                break;
            } else if (sum < x) {
                left++;
            } else {
                right--;
            }
        }

        if (!found) {
            out.println("IMPOSSIBLE");
        }

        out.flush();
    }
}