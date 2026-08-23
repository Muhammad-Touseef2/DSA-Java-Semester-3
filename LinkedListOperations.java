import java.util.ArrayList;

public class LinkedListOperations {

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
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        for (Node current = head; current != null; current = current.next) {
            System.out.print(current.data + "->");
        }

        System.out.println("NULL");
    }

    // Calculate size
    public static int calculateSize(Node head) {
        int size = 0;

        for (Node current = head; current != null; current = current.next) {
            size++;
        }

        return size;
    }

    // Calculate sum
    public static int calculateSum(Node head) {
        int sum = 0;

        for (Node current = head; current != null; current = current.next) {
            sum += current.data;
        }

        return sum;
    }

    // Calculate average
    public static float calculateAverage(Node head) {
        int sum = 0;
        int totalNodes = 0;

        for (Node current = head; current != null; current = current.next) {
            sum += current.data;
            totalNodes++;
        }

        if (totalNodes == 0) {
            return 0;
        }

        return (float) sum / totalNodes;
    }

    // Reverse display
    public static void reverse(Node head) {
        ArrayList<Integer> list = new ArrayList<>();

        for (Node current = head; current != null; current = current.next) {
            list.add(current.data);
        }

        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.println(list.get(i));
        }
    }

    // Search
    public static boolean isPresent(Node head, int value) {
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

    // Merge two sorted lists
    public static Node mergeTwoList(Node head1, Node head2) {
        Node current = head2;

        while (current != null) {
            head1 = insert(head1, current.data);
            current = current.next;
        }

        return head1;
    }

    // Join two lists
    public static void merge(Node head1, Node head2) {
        if (head1 == null) {
            return;
        }

        Node current = head1;

        while (current.next != null) {
            current = current.next;
        }

        current.next = head2;
    }

    // Print nodes at even positions
    public static void printNodeEvenPos(Node head) {
        for (Node current = head == null ? null : head.next;
             current != null;
             current = current.next == null ? null : current.next.next) {

            System.out.print(current.data + "->");
        }

        System.out.println("NULL");
    }

    // Delete first matching value
    public static Node deletion(Node head, int value) {
        if (head == null || head.data > value) {
            return head;
        }

        if (head.data == value) {
            return head.next;
        }

        Node current = head;

        while (current.next != null) {
            if (value < current.next.data) {
                break;
            }

            if (value == current.next.data) {
                current.next = current.next.next;
                break;
            }

            current = current.next;
        }

        return head;
    }

    // Replace first matching value
    public static Node replace(Node head, int oldValue, int newValue) {
        if (head == null) {
            return null;
        }

        for (Node current = head; current != null; current = current.next) {
            if (current.data == oldValue) {
                current.data = newValue;
                break;
            }
        }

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

        System.out.println("Size: " + calculateSize(head));
        System.out.println("Sum: " + calculateSum(head));
        System.out.println("Average: " + calculateAverage(head));
        System.out.println("Element found: " + isPresent(head, 30));

        System.out.println("Reverse:");
        reverse(head);

        System.out.println("Even positions:");
        printNodeEvenPos(head);

        head = deletion(head, 20);
        System.out.println("After deleting 20:");
        display(head);

        head = replace(head, 30, 20);
        System.out.println("After replacing 30 with 20:");
        display(head);
    }
}
