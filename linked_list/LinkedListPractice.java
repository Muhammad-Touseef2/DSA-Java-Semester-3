public class LinkedListPractice {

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

    // Calculate size
    public static int calculateSize(Node head) {
        int size = 0;

        for (Node current = head; current != null; current = current.next) {
            size++;
        }

        return size;
    }

    // Split and return the original heads
    public static Node[] split(Node head) {
        int mid = calculateSize(head) / 2;

        Node firstHead = head;
        Node secondHead = head;

        for (int i = 0; i < mid && secondHead != null; i++) {
            secondHead = secondHead.next;
        }

        return new Node[]{firstHead, secondHead};
    }

    // Split and create two separate lists
    public static Node[] splitAndCopy(Node head) {
        int mid = calculateSize(head) / 2;

        Node firstList = null;
        Node secondList = null;
        Node current = head;

        for (int i = 0; i < mid && current != null; i++) {
            firstList = insert(firstList, current.data);
            current = current.next;
        }

        while (current != null) {
            secondList = insert(secondList, current.data);
            current = current.next;
        }

        return new Node[]{firstList, secondList};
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

    // Store a sublist using positions
    public static Node storeSublist(Node head, int startPos, int endPos) {
        if (head == null || startPos < 1 || startPos > endPos) {
            return null;
        }

        Node current = head;

        for (int i = 1; i < startPos && current != null; i++) {
            current = current.next;
        }

        if (current == null) {
            return null;
        }

        Node sublist = null;

        for (int i = startPos; i <= endPos && current != null; i++) {
            sublist = insert(sublist, current.data);
            current = current.next;
        }

        return sublist;
    }

    // Display
    public static void display(Node head) {
        for (Node current = head; current != null; current = current.next) {
            System.out.print(current.data + "->");
        }

        System.out.println("NULL");
    }

    // Student data
    static class Student {
        String name;
        int age;
        double gpa;

        Student(String name, int age, double gpa) {
            this.name = name;
            this.age = age;
            this.gpa = gpa;
        }
    }

    static class StudentNode {
        Student data;
        StudentNode next;

        StudentNode(Student data) {
            this.data = data;
        }
    }

    // Search student by name
    public static boolean isNamePresent(StudentNode head, String name) {
        for (StudentNode current = head; current != null; current = current.next) {
            if (current.data.name.equals(name)) {
                return true;
            }
        }

        return false;
    }

    // Search student by age
    public static boolean isAgePresent(StudentNode head, int age) {
        for (StudentNode current = head; current != null; current = current.next) {
            if (current.data.age == age) {
                return true;
            }
        }

        return false;
    }

    // Search student by GPA
    public static boolean isGpaPresent(StudentNode head, double gpa) {
        for (StudentNode current = head; current != null; current = current.next) {
            if (current.data.gpa == gpa) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Node head = new Node(1);

        for (int i = 2; i <= 10; i++) {
            head = insert(head, i);
        }

        Node[] originalLists = split(head);

        System.out.println(
            "Head of first list after splitting: " +
            (originalLists[0] == null ? "NULL" : originalLists[0].data)
        );

        System.out.println(
            "Head of second list after splitting: " +
            (originalLists[1] == null ? "NULL" : originalLists[1].data)
        );

        Node[] copiedLists = splitAndCopy(head);

        display(copiedLists[0]);
        display(copiedLists[1]);

        System.out.println("After replacing a node value:");
        head = replace(head, 7, 17);
        display(head);

        Node sublist = storeSublist(head, 3, 8);
        System.out.println("Sublist:");
        display(sublist);

        Student student1 = new Student("Ali", 20, 3.5);
        Student student2 = new Student("Wasif", 17, 3.7);
        Student student3 = new Student("Zubi", 19, 3.9);

        StudentNode studentHead = new StudentNode(student1);
        studentHead.next = new StudentNode(student2);
        studentHead.next.next = new StudentNode(student3);

        System.out.println("Name found: " +
            isNamePresent(studentHead, "Zubi"));

        System.out.println("Age found: " +
            isAgePresent(studentHead, 19));

        System.out.println("GPA found: " +
            isGpaPresent(studentHead, 3.9));
    }
}
