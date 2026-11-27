import java.util.*;

public class RemoveDuplicates {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        removeDuplicates();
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

    private static void removeDuplicates() {
            System.out.print("Enter n, then n sorted integers: ");
            int[] a = readArray();
            if (a.length == 0) { System.out.println("Unique values:"); return; }
            int size = 1;
            for (int i = 1; i < a.length; i++) if (a[i] != a[size - 1]) a[size++] = a[i];
            System.out.print("Unique values: ");
            printArray(Arrays.copyOf(a, size));
        }
}

