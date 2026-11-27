import java.util.*;

public class ReverseArray {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        reverseArray();
    }

    private static int[] readArray() {
            int n = in.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = in.nextInt();
            return a;
        }

    private static void printArray(int[] a) {
            for (int i = 0; i < a.length; i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(a[i]);
            }
            System.out.println();
        }

    private static void reverseArray() {
            System.out.print("Enter n, then n integers: ");
            int[] a = readArray();
            for (int l = 0, r = a.length - 1; l < r; l++, r--) {
                int t = a[l]; a[l] = a[r]; a[r] = t;
            }
            printArray(a);
        }
}

