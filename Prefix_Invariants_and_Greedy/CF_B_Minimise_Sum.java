/*
 * ============================================================================
 * Problem:      B. Minimise Sum
 * Platform:     Codeforces (Div. 2 B)
 * Pattern:      Prefix Invariants & Greedy (Monovariant Lower Bound)
 *
 * Key Insight:
 *   1. Zero Lock-In: Since a_k >= 0, the earliest index k made 0 forces all
 *      prefix minimums from k to n to become 0.
 *   2. Monovariant Floor: Adding a_j >= 0 to an earlier a_i only increases or
 *      maintains a_i, so no operation with j >= 3 (or no operation) can ever
 *      lower the first two terms below a1 + min(a1, a2).
 *   3. Case Collapse:
 *      - If a1 <= a2: zero out a3 via (2, 3) -> sum = a1 + a1
 *      - If a1 >  a2: zero out a2 via (1, 2) -> sum = a1 + a2
 *      Both branches unify into: a1 + min(a1, a2).
 *
 * Edge Cases:
 *   - n = 2 (no 3rd element exists; formula still holds via no-op or (1, 2))
 *   - a1 = 0 or a2 = 0 early in the array (locks remaining prefixes to 0)
 *
 * Time Complexity:  O(n) per test case (to read input; O(1) core logic)
 * Space Complexity: O(1) auxiliary space
 * ============================================================================
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CF_B_Minimise_Sum {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a1 = Long.parseLong(st.nextToken());
            long a2 = Long.parseLong(st.nextToken());

            sb.append(a1 + Math.min(a1, a2)).append('\n');
        }
        System.out.print(sb);
    }
}
