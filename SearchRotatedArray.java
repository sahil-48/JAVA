import java.util.*;

public class SearchRotatedArray {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        searchRotatedArray();
    }

    private static int[] readArray() {
            int n = in.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = in.nextInt();
            return a;
        }

    private static void searchRotatedArray() {
            System.out.print("Enter n, n rotated sorted integers, then target: ");
            int[] a = readArray(); int target = in.nextInt();
            int l = 0, r = a.length - 1;
            while (l <= r) {
                int m = l + (r - l) / 2;
                if (a[m] == target) { System.out.println("Index: " + m); return; }
                if (a[l] <= a[m]) {
                    if (a[l] <= target && target < a[m]) r = m - 1; else l = m + 1;
                } else {
                    if (a[m] < target && target <= a[r]) l = m + 1; else r = m - 1;
                }
            }
            System.out.println("-1");
        }
}

