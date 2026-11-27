import java.util.*;

public class MissingNumber {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        missingNumber();
    }

    private static void missingNumber() {
            System.out.print("Enter n, then n-1 distinct values from 1 to n: ");
            int n = in.nextInt();
            long expected = (long) n * (n + 1) / 2, actual = 0;
            for (int i = 0; i < n - 1; i++) actual += in.nextInt();
            System.out.println("Missing number: " + (expected - actual));
        }
}

