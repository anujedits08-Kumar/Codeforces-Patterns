/*
 * Problem: Codeforces 1325A - EhAb AnD gCd
 * Pattern: Constructive GCD/LCM Boundary Collapse (Basic Number Theory)
 * Complexity: O(1) time, O(1) space per test case
 *
 * Invariant:
 * - Problem requires positive integers (a, b >= 1) such that gcd(a, b) + lcm(a, b) = x.
 * - Pin one variable to the smallest valid positive integer: a = 1.
 * - For any b >= 1: gcd(1, b) = 1 and lcm(1, b) = b.
 * - Therefore, choosing (a, b) = (1, x - 1) always sums to x.
 *
 * Edge Case:
 * - b = 0 would satisfy gcd(x, 0) + lcm(x, 0) = x, but 0 is forbidden; constraint x >= 2 guarantees x - 1 >= 1.
 */

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;



public class CF_1325A_EhAb_AnD_gCd {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out, false);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());
        for (int i=0; i<t; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            out.println(1+" "+(x-1));
        }
        out.flush();
        out.close();
    }
}
