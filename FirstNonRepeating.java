import java.util.*;

public class FirstNonRepeating {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        firstNonRepeating();
    }

    private static void firstNonRepeating() {
            System.out.print("Enter a line of text: ");
            String s = in.nextLine();
            Map<Character, Integer> counts = new LinkedHashMap<>();
            for (char c : s.toCharArray()) counts.put(c, counts.getOrDefault(c, 0) + 1);
            for (Map.Entry<Character, Integer> e : counts.entrySet()) {
                if (e.getValue() == 1) { System.out.println("First non-repeating character: " + e.getKey()); return; }
            }
            System.out.println("No non-repeating character");
        }
}

