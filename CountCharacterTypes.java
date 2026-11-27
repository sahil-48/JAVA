import java.util.*;

public class CountCharacterTypes {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        countCharacterTypes();
    }

    private static void countCharacterTypes() {
            System.out.print("Enter a line of text: ");
            String s = in.nextLine();
            int vowels = 0, consonants = 0, digits = 0, other = 0;
            for (char c : s.toLowerCase().toCharArray()) {
                if (c >= '0' && c <= '9') digits++;
                else if (c >= 'a' && c <= 'z') {
                    if ("aeiou".indexOf(c) >= 0) vowels++;
                    else consonants++;
                } else other++;
            }
            System.out.println("Vowels: " + vowels + ", consonants: " + consonants + ", digits: " + digits + ", other: " + other);
        }
}

