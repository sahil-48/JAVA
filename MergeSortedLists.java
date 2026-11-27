import java.util.*;

public class MergeSortedLists {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        mergeSortedLists();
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

    private static void mergeSortedLists() {
            System.out.print("Enter size and sorted values for list 1, then size and sorted values for list 2: ");
            int n1 = in.nextInt(); ListNode a = readList(n1);
            int n2 = in.nextInt(); ListNode b = readList(n2);
            ListNode dummy = new ListNode(0), tail = dummy;
            while (a != null && b != null) {
                if (a.value <= b.value) { tail.next = a; a = a.next; }
                else { tail.next = b; b = b.next; }
                tail = tail.next;
            }
            tail.next = a != null ? a : b;
            printList(dummy.next);
        }
}

