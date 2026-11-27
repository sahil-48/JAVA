import java.util.*;

public class AnagramCheck {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        anagramCheck();
    }

    private static void anagramCheck() {
            System.out.print("Enter first string: ");
            String a = in.nextLine().replaceAll("\\s+", "").toLowerCase();
            System.out.print("Enter second string: ");
            String b = in.nextLine().replaceAll("\\s+", "").toLowerCase();
            char[] x = a.toCharArray(), y = b.toCharArray();
            Arrays.sort(x); Arrays.sort(y);
            System.out.println(Arrays.equals(x, y) ? "Anagrams" : "Not anagrams");
        }
}

