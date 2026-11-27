import java.util.*;

public class RotateArray {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        rotateArray();
    }

    private static int[] readArray() {
            int n = in.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = in.nextInt();
            return a;
        }

    private static void reverseRange(int[] a, int l, int r) {
            while (l < r) {
                int t = a[l]; a[l++] = a[r]; a[r--] = t;
            }
        }

    private static void printArray(int[] a) {
            for (int i = 0; i < a.length; i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(a[i]);
            }
            System.out.println();
        }

    private static void rotateArray() {
            System.out.print("Enter n, n integers, then k: ");
            int[] a = readArray();
            int k = in.nextInt();
            if (a.length == 0) { System.out.println(); return; }
            k = Math.floorMod(k, a.length);
            reverseRange(a, 0, a.length - 1);
            reverseRange(a, 0, k - 1);
            reverseRange(a, k, a.length - 1);
            printArray(a);
        }
}

