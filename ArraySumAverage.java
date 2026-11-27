import java.util.*;

public class ArraySumAverage {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        arraySumAverage();
    }

    private static int[] readArray() {
            int n = in.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = in.nextInt();
            return a;
        }

    private static void arraySumAverage() {
            System.out.print("Enter n, then n integers: ");
            int[] a = readArray();
            long sum = 0;
            for (int x : a) sum += x;
            System.out.println("Sum: " + sum);
            System.out.println("Average: " + (a.length == 0 ? 0.0 : (double) sum / a.length));
        }
}

