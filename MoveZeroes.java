import java.util.*;

public class MoveZeroes {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        moveZeroes();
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

    private static void moveZeroes() {
            System.out.print("Enter n, then n integers: ");
            int[] a = readArray();
            int write = 0;
            for (int x : a) if (x != 0) a[write++] = x;
            while (write < a.length) a[write++] = 0;
            printArray(a);
        }
}

