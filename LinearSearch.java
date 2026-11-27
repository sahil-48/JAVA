import java.util.*;

public class LinearSearch {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        linearSearch();
    }

    private static int[] readArray() {
            int n = in.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = in.nextInt();
            return a;
        }

    private static void linearSearch() {
            System.out.print("Enter n, n integers, then target: ");
            int[] a = readArray(); int target = in.nextInt();
            for (int i = 0; i < a.length; i++) if (a[i] == target) { System.out.println("Index: " + i); return; }
            System.out.println("-1");
        }
}

