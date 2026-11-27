import java.util.*;

public class LongestUniqueSubstring {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        longestUniqueSubstring();
    }

    private static void longestUniqueSubstring() {
            System.out.print("Enter a line of text: ");
            String s = in.nextLine();
            Map<Character, Integer> last = new HashMap<>();
            int start = 0, best = 0;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (last.containsKey(c)) start = Math.max(start, last.get(c) + 1);
                last.put(c, i);
                best = Math.max(best, i - start + 1);
            }
            System.out.println("Length: " + best);
        }
}

