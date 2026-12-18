/*
 * Problem: Codeforces 433B - Kuriyama Mirai's Stones
 * Pattern: Sorting + Dual 1D Prefix Sums (Original vs. Sorted)
 * Time: O(n log n + m)
 * Space: O(n)
 * Note: Add Fisher-Yates shuffle before Arrays.sort(int[]) for anti-hack safety.
 */



import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;
import java.util.Arrays;


public class CF_433B_Kuriyama_Mirais_Stones {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out,false);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int[] arr1 = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i=0; i<n; i++) {
            arr1[i] = Integer.parseInt(st.nextToken());
        }
        long total = 0;
        long[] arr2 = new long[n+1];
        arr2[0] = 0;
        for (int j = 1; j<=n; j++) {
            total+=arr1[j-1];
            arr2[j] = total;
        }

        Arrays.sort(arr1);

        total = 0;
        long[] arr3 = new long[n+1];
        arr3[0] = 0;
        for (int j = 1; j<=n; j++) {
            total+=arr1[j-1];
            arr3[j] = total;
        }


        st = new StringTokenizer(br.readLine());
        int m = Integer.parseInt(st.nextToken());
        for (int k =0; k<m; k++) {
            st = new StringTokenizer(br.readLine());
            int type = Integer.parseInt(st.nextToken());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());
            if (type==1) {
                out.println(arr2[r]-arr2[l-1]);
            }
            else {
                out.println(arr3[r]-arr3[l-1]);
            }
        }
        out.flush();
        out.close();

    }
}
