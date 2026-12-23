import java.util.Scanner;

public class Q1_DoublyLinkedList {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Node head = null;
        Node tail = null;

        // Build the doubly linked list by inserting at the end.
        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Print from head to tail.
        Node current = head;
        StringBuilder forward = new StringBuilder();

        while (current != null) {
            if (forward.length() > 0) {
                forward.append(" ");
            }
            forward.append(current.data);
            current = current.next;
        }

        // Print from tail to head.
        current = tail;
        StringBuilder backward = new StringBuilder();

        while (current != null) {
            if (backward.length() > 0) {
                backward.append(" ");
            }
            backward.append(current.data);
            current = current.prev;
        }

        System.out.println(forward);
        System.out.println(backward);

        sc.close();
    }
}
