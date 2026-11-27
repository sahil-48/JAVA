import java.util.*;

public class SecondLargest {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        secondLargest();
    }

    private static int[] readArray() {
            int n = in.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = in.nextInt();
            return a;
        }

    private static void secondLargest() {
            System.out.print("Enter n, then n integers: ");
            int[] a = readArray();
            long largest = Long.MIN_VALUE, second = Long.MIN_VALUE;
            for (int x : a) {
                if (x > largest) {
                    second = largest;
                    largest = x;
                } else if (x < largest && x > second) {
                    second = x;
                }
            }
            System.out.println(second == Long.MIN_VALUE ? "No second distinct value" : "Second largest: " + second);
        }
}

