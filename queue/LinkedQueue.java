package queue;

public class LinkedQueue implements Queue {

    public static class Node {

        Object data;
        Node prev = this;
        Node next = this;

        Node(Object data) {
            this.data = data;
        }

        Node(Object data, Node prev, Node next) {
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }

    Node head = new Node(null);
    int size;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public Object first() {
        if (size == 0) {
            throw new IllegalStateException("Queue is Empty");
        }

        return head.next.data;
    }

    public void add(Object obj) {
        Node newNode = new Node(obj);

        head.prev.next = newNode;
        newNode.prev = head.prev;
        head.prev = newNode;
        newNode.next = head;

        size++;
    }

    public Object remove() {
        if (size == 0) {
            throw new IllegalStateException("Queue is Empty");
        }

        Object temp = head.next.data;

        head.next = head.next.next;
        head.next.prev = head;

        size--;

        return temp;
    }

    public static void main(String[] args) {

        LinkedQueue queue = new LinkedQueue();

        queue.add(4);
        queue.add(6.999);
        queue.add(544);

        while (!queue.isEmpty()) {
            System.out.println(queue.remove());
        }
    }
}