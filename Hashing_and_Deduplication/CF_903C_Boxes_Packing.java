/*
 * Problem: Boxes Packing (Codeforces 903C)
 * Link: https://codeforces.com/problemset/problem/903/C
 * Pattern: Frequency Map / Pigeonhole Bottleneck
 * Time Complexity: O(N) average
 * Space Complexity: O(N) for storing distinct box frequencies
 *
 * Key Invariants & Notes:
 * 1. Nesting Bottleneck: Strictly smaller boxes can nest into larger ones in chains,
 *    so distinct box sizes collapse into a single visible stack.
 * 2. Duplicate Constraint: Two boxes of equal side length can never contain one another,
 *    forcing every duplicate of the most frequent size to remain visible: ans = max(freq(a_i)).
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class CF_903C_Boxes_Packing {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out, false);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());

        HashMap<Integer, Integer> numsDict = new HashMap<>();
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            int val = Integer.parseInt(st.nextToken());
            numsDict.put(val, numsDict.getOrDefault(val, 0) + 1);
        }

        int maxVal = 0;
        for (Map.Entry<Integer, Integer> entry : numsDict.entrySet()) {
            if (entry.getValue() > maxVal) {
                maxVal = entry.getValue();
            }
        }

        out.println(maxVal);
        out.flush();
        out.close();
    }
}