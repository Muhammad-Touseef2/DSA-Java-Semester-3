public class LinkedListBasics {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    // Display
    public static void display(Node head) {
        for (Node current = head; current != null; current = current.next) {
            System.out.print(current.data + "->");
        }
        System.out.println("NULL");
    }

    // Display with positions
    public static void displayWithPosition(Node head) {
        int position = 1;

        for (Node current = head; current != null; current = current.next) {
            System.out.println(position++ + ". " + current.data);
        }

        System.out.println("NULL");
    }

    // Search
    public static boolean search(Node head, int value) {
        for (Node current = head; current != null; current = current.next) {
            if (current.data == value) {
                return true;
            }
        }
        return false;
    }

    // Insert in sorted linked list
    public static Node insert(Node head, int value) {
        if (head == null || value < head.data) {
            return new Node(value, head);
        }

        Node current = head;

        while (current.next != null && current.next.data <= value) {
            current = current.next;
        }

        current.next = new Node(value, current.next);

        return head;
    }

    public static void main(String[] args) {

        Node head = new Node(10);

        head = insert(head, 20);
        head = insert(head, 30);
        head = insert(head, 40);
        head = insert(head, 50);
        head = insert(head, 60);

        display(head);
        displayWithPosition(head);

        System.out.println("Element found: " + search(head, 30));
    }
}
