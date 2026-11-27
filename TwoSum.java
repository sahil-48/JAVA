import java.util.*;

public class TwoSum {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        twoSum();
    }

    private static int[] readArray() {
            int n = in.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = in.nextInt();
            return a;
        }

    private static void twoSum() {
            System.out.print("Enter n, n integers, then target: ");
            int[] a = readArray();
            int target = in.nextInt();
            for (int i = 0; i < a.length; i++) {
                for (int j = i + 1; j < a.length; j++) {
                    if ((long) a[i] + a[j] == target) {
                        System.out.println("Indices: " + i + " " + j);
                        return;
                    }
                }
            }
            System.out.println("No pair found");
        }
}

