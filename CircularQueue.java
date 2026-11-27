import java.util.*;

public class CircularQueue {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        circularQueue();
    }

    private static void circularQueue() {
            System.out.print("Enter queue capacity and number of operations: ");
            int capacity = in.nextInt(), operations = in.nextInt();
            if (capacity <= 0) { System.out.println("Capacity must be positive."); return; }
            int[] queue = new int[capacity];
            int front = 0, size = 0;
            System.out.println("Operations: 1 value=enqueue, 2=dequeue, 3=front, 4=isEmpty");
            for (int i = 0; i < operations; i++) {
                int op = in.nextInt();
                if (op == 1) {
                    int value = in.nextInt();
                    if (size == capacity) System.out.println("Queue is full");
                    else { queue[(front + size) % capacity] = value; size++; }
                } else if (op == 2) {
                    if (size == 0) System.out.println("Queue is empty");
                    else { System.out.println("Removed: " + queue[front]); front = (front + 1) % capacity; size--; }
                } else if (op == 3) System.out.println(size == 0 ? "Queue is empty" : "Front: " + queue[front]);
                else if (op == 4) System.out.println(size == 0);
            }
        }
}

