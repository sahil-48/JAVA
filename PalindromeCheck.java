import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine().replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reversed = new StringBuilder(text).reverse().toString();
        System.out.println(text.equals(reversed) ? "Palindrome" : "Not palindrome");
    }
}
