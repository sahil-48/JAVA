import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        boolean prime = number >= 2;

        for (int i = 2; i <= number / i && prime; i++) {
            if (number % i == 0) {
                prime = false;
            }
        }

        System.out.println(prime ? "Prime" : "Not prime");
    }
}
