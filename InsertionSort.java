import java.util.*;

public class InsertionSort {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        insertionSort();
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

    private static void insertionSort() {
            System.out.print("Enter n, then n integers: ");
            int[] a = readArray();
            for (int i = 1; i < a.length; i++) {
                int value = a[i], j = i - 1;
                while (j >= 0 && a[j] > value) { a[j + 1] = a[j]; j--; }
                a[j + 1] = value;
            }
            printArray(a);
        }
}

