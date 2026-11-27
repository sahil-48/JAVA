import java.util.*;

public class StackUsingArray {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        arrayStack();
    }

    private static void arrayStack() {
            System.out.print("Enter stack capacity and number of operations: ");
            int capacity = in.nextInt(), operations = in.nextInt();
            int[] stack = new int[capacity]; int top = -1;
            System.out.println("Operations: 1 value=push, 2=pop, 3=peek, 4=isEmpty");
            for (int i = 0; i < operations; i++) {
                int op = in.nextInt();
                if (op == 1) {
                    int value = in.nextInt();
                    if (top + 1 == capacity) System.out.println("Stack is full");
                    else stack[++top] = value;
                } else if (op == 2) {
                    System.out.println(top < 0 ? "Stack is empty" : "Popped: " + stack[top--]);
                } else if (op == 3) {
                    System.out.println(top < 0 ? "Stack is empty" : "Top: " + stack[top]);
                } else if (op == 4) System.out.println(top < 0);
            }
        }
}

