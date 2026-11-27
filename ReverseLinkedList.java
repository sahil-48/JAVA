import java.util.*;

public class ReverseLinkedList {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        reverseLinkedList();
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

    private static void printList(ListNode head) {
            while (head != null) { System.out.print(head.value + (head.next == null ? "" : " -> ")); head = head.next; }
            System.out.println();
        }

    private static void reverseLinkedList() {
            System.out.print("Enter n, then n list values: ");
            int n = in.nextInt();
            ListNode head = readList(n), previous = null;
            while (head != null) {
                ListNode next = head.next; head.next = previous; previous = head; head = next;
            }
            printList(previous);
        }
}

