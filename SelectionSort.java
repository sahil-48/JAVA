import java.util.*;

public class SelectionSort {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        selectionSort();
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

    private static void selectionSort() {
            System.out.print("Enter n, then n integers: ");
            int[] a = readArray();
            for (int i = 0; i < a.length; i++) {
                int min = i;
                for (int j = i + 1; j < a.length; j++) if (a[j] < a[min]) min = j;
                int t = a[i]; a[i] = a[min]; a[min] = t;
            }
            printArray(a);
        }
}

