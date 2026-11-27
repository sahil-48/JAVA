import java.util.*;

public class RecursiveArrayMaximum {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        recursiveArrayMaximum();
    }

    private static int[] readArray() {
            int n = in.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = in.nextInt();
            return a;
        }

    private static int recursiveMax(int[] a, int i) {
            if (i == a.length - 1) return a[i];
            return Math.max(a[i], recursiveMax(a, i + 1));
        }

    private static void recursiveArrayMaximum() {
            System.out.print("Enter n, then n integers: ");
            int[] a = readArray();
            if (a.length == 0) { System.out.println("Array is empty"); return; }
            System.out.println("Maximum: " + recursiveMax(a, 0));
        }
}

