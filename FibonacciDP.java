import java.util.*;

public class FibonacciDP {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        fibonacciDp();
    }

    private static void fibonacciDp() {
            System.out.print("Enter n: ");
            int n = in.nextInt();
            if (n < 0) { System.out.println("n must be non-negative."); return; }
            if (n > 92) { System.out.println("Use n <= 92 for long results."); return; }
            long[] dp = new long[Math.max(2, n + 1)];
            dp[0] = 0; dp[1] = 1;
            for (int i = 2; i <= n; i++) dp[i] = dp[i - 1] + dp[i - 2];
            System.out.println(dp[n]);
        }
}

