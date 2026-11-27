import java.util.*;

public class MergeSort {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        mergeSortProgram();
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

    private static void mergeSort(int[] a, int l, int r) {
            if (l >= r) return;
            int m = l + (r - l) / 2;
            mergeSort(a, l, m); mergeSort(a, m + 1, r);
            int[] temp = new int[r - l + 1];
            int i = l, j = m + 1, k = 0;
            while (i <= m && j <= r) temp[k++] = a[i] <= a[j] ? a[i++] : a[j++];
            while (i <= m) temp[k++] = a[i++];
            while (j <= r) temp[k++] = a[j++];
            System.arraycopy(temp, 0, a, l, temp.length);
        }

    private static void mergeSortProgram() {
            System.out.print("Enter n, then n integers: ");
            int[] a = readArray();
            mergeSort(a, 0, a.length - 1);
            printArray(a);
        }
}

