import java.util.*;

public class BalancedBrackets {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        balancedBrackets();
    }

    private static void balancedBrackets() {
            System.out.print("Enter text: ");
            String s = in.nextLine();
            Deque<Character> stack = new ArrayDeque<>();
            boolean valid = true;
            for (char c : s.toCharArray()) {
                if (c == '(' || c == '[' || c == '{') stack.push(c);
                else if (c == ')' || c == ']' || c == '}') {
                    if (stack.isEmpty()) { valid = false; break; }
                    char open = stack.pop();
                    if ((c == ')' && open != '(') || (c == ']' && open != '[') || (c == '}' && open != '{')) { valid = false; break; }
                }
            }
            System.out.println(valid && stack.isEmpty() ? "Balanced" : "Not balanced");
        }
}

