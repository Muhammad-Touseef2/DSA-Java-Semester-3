public class LinkedStack {

    static class Node {
        Object data;
        Node next;

        Node(Object data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node top;
    private int size;

    // Return stack size
    public int size() {
        return size;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Add element
    public void push(Object data) {
        top = new Node(data, top);
        size++;
    }

    // Return top element
    public Object peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        return top.data;
    }

    // Remove top element
    public Object pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        Object removed = top.data;
        top = top.next;
        size--;

        return removed;
    }

    // Display stack
    @Override
    public String toString() {
        if (isEmpty()) {
            return "Stack is Empty";
        }

        StringBuilder builder = new StringBuilder();

        for (Node current = top; current != null; current = current.next) {
            builder.append(current.data).append(" ");
        }

        return builder.toString();
    }

    // Return bottom element
    public Object printBottom() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        Node current = top;

        while (current.next != null) {
            current = current.next;
        }

        return current.data;
    }

    // Return middle element
    public Object printMiddle() {
        if (isEmpty()) {
            return null;
        }

        Node current = top;

        if (size % 2 == 0) {
            int mid = size / 2;

            for (int i = 1; i < mid; i++) {
                current = current.next;
            }

            return current.data + " and " + current.next.data;
        }

        int mid = size / 2;

        for (int i = 0; i < mid; i++) {
            current = current.next;
        }

        return current.data;
    }

    // Split stack into two parts
    public Object[] splitInHalf() {
        if (isEmpty()) {
            throw new IllegalStateException(
                "Stack is empty, we cannot break it in two halves"
            );
        }

        Node current = top;

        LinkedStack stack1 = new LinkedStack();
        LinkedStack stack2 = new LinkedStack();

        int mid = size / 2;

        for (int i = 0; i < mid; i++) {
            stack1.push(current.data);
            current = current.next;
        }

        for (int i = mid; i < size; i++) {
            stack2.push(current.data);
            current = current.next;
        }

        return new Object[]{stack1, stack2};
    }

    public static void main(String[] args) {

        LinkedStack stack = new LinkedStack();

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        Object[] result = stack.splitInHalf();

        LinkedStack stack1 = (LinkedStack) result[0];
        LinkedStack stack2 = (LinkedStack) result[1];

        System.out.println("Stack 1: " + stack1);
        System.out.println("Stack 2: " + stack2);

        System.out.println("Bottom element: " + stack.printBottom());
        System.out.println("Middle element: " + stack.printMiddle());
    }
}
