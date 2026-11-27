import java.util.*;

public class LongestCommonPrefix {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        longestCommonPrefix();
    }

    private static void longestCommonPrefix() {
            System.out.print("Enter number of strings: ");
            int n = in.nextInt(); in.nextLine();
            String[] s = new String[n];
            for (int i = 0; i < n; i++) s[i] = in.nextLine();
            if (n == 0) { System.out.println("Prefix:"); return; }
            String prefix = s[0];
            for (int i = 1; i < n; i++) {
                while (!s[i].startsWith(prefix)) {
                    if (prefix.isEmpty()) break;
                    prefix = prefix.substring(0, prefix.length() - 1);
                }
            }
            System.out.println("Prefix: " + prefix);
        }
}

