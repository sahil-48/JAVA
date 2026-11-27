import java.util.*;

public class MaximumSubarray {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        maximumSubarray();
    }

    private static int[] readArray() {
            int n = in.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = in.nextInt();
            return a;
        }

    private static void maximumSubarray() {
            System.out.print("Enter n, then n integers: ");
            int[] a = readArray();
            if (a.length == 0) { System.out.println("Array is empty"); return; }
            long best = a[0], current = a[0];
            for (int i = 1; i < a.length; i++) {
                current = Math.max(a[i], current + a[i]);
                best = Math.max(best, current);
            }
            System.out.println("Maximum subarray sum: " + best);
        }
}

