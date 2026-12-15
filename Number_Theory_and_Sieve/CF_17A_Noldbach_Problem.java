import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class CF_17A_Noldbach_Problem {

    public static List<Integer> NoldbachProblem(int n) {
        // Create an array of true values, assuming all numbers are prime initially
        boolean[] isPrime = new boolean[n + 1];
        if (n >= 2) {
            Arrays.fill(isPrime, 2, n + 1, true); // 0 and 1 remain false by default
        }

        int p = 2;
        while ((long) p * p <= n) {
            // If isPrime[p] is not changed, then it is a prime
            if (isPrime[p]) {
                // Cross out all multiples of p starting from p^2
                for (int i = p * p; i <= n; i += p) {
                    isPrime[i] = false;
                }
            }
            p++;
        }

        // Collect all the prime numbers
        List<Integer> primes = new ArrayList<>();
        int prev = 2;
        for (int num = 3; num <= n; num++) {
            if (isPrime[num]) {
                primes.add(prev+num+1);
                prev = num;
            }
        }

        return primes;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out,false);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        List<Integer> nums = NoldbachProblem(1000);
        for  (int i=0; i<nums.size(); i++) {
            out.println(nums.get(i));
        }
        out.flush();
        out.close();

    }
}
