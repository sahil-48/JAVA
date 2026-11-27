import java.util.*;

public class RecursiveDigitSum {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        recursiveDigitSum();
    }

    private static long digitSum(long n) {
            if (n < 10) return n;
            return n % 10 + digitSum(n / 10);
        }

    private static void recursiveDigitSum() {
            System.out.print("Enter an integer: ");
            long n = in.nextLong();
            System.out.println("Digit sum: " + digitSum(Math.abs(n)));
        }
}

