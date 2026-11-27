import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        long remaining = Math.abs((long) number);
        long reversed = 0;

        while (remaining != 0) {
            reversed = reversed * 10 + remaining % 10;
            remaining /= 10;
        }

        if (number < 0) {
            reversed = -reversed;
        }
        System.out.println(reversed);
    }
}
