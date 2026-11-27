import java.util.*;

public class ReverseWords {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        reverseWords();
    }

    private static void reverseWords() {
            System.out.print("Enter a sentence: ");
            String s = in.nextLine().trim();
            if (s.isEmpty()) { System.out.println(); return; }
            String[] words = s.split("\\s+");
            for (int i = words.length - 1; i >= 0; i--) {
                if (i < words.length - 1) System.out.print(" ");
                System.out.print(words[i]);
            }
            System.out.println();
        }
}

