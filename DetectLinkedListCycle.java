import java.util.*;

public class DetectLinkedListCycle {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        detectLinkedListCycle();
    }

    private static class ListNode {
            int value;
            ListNode next;
            ListNode(int value) { this.value = value; }
        }

    private static ListNode readList(int n) {
            ListNode dummy = new ListNode(0), tail = dummy;
            for (int i = 0; i < n; i++) { tail.next = new ListNode(in.nextInt()); tail = tail.next; }
            return dummy.next;
        }

    private static void detectLinkedListCycle() {
            System.out.print("Enter n, n list values, then cycle position (0-based, -1 for no cycle): ");
            int n = in.nextInt();
            ListNode head = readList(n);
            int position = in.nextInt();
            if (n > 0 && position >= 0 && position < n) {
                ListNode tail = head, target = head;
                for (int i = 0; i < position; i++) target = target.next;
                while (tail.next != null) tail = tail.next;
                tail.next = target;
            }
            ListNode slow = head, fast = head;
            boolean cycle = false;
            while (fast != null && fast.next != null) {
                slow = slow.next; fast = fast.next.next;
                if (slow == fast) { cycle = true; break; }
            }
            System.out.println(cycle ? "Cycle detected" : "No cycle");
        }
}

