public class StackP {

    private int size;
    private int[] array;

    public StackP(int capacity) {
        array = new int[capacity];
    }

    // Add element
    public void push(int data) {
        if (size == array.length) {
            throw new IllegalStateException("Stack is full");
        }

        array[size++] = data;
    }

    // Return top element
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        return array[size - 1];
    }

    // Remove top element
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        int removed = array[--size];
        array[size] = 0;

        return removed;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Sort stack using bubble sort
    public void sortedStack(StackP stack1) {
        if (stack1.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        StackP stack2 = new StackP(stack1.size);
        int[] elements = new int[stack1.size];

        for (int i = 0; i < elements.length; i++) {
            elements[i] = stack1.pop();
        }

        // Bubble sort
        for (int i = 0; i < elements.length - 1; i++) {
            for (int j = 0; j < elements.length - i - 1; j++) {
                if (elements[j] > elements[j + 1]) {
                    int temp = elements[j];
                    elements[j] = elements[j + 1];
                    elements[j + 1] = temp;
                }
            }
        }

        // Store sorted elements
        for (int element : elements) {
            stack2.push(element);
        }

        // Print sorted stack
        while (!stack2.isEmpty()) {
            System.out.println(stack2.pop());
        }
    }

    public static void main(String[] args) {

        StackP stack1 = new StackP(5);

        stack1.push(4);
        stack1.push(1);
        stack1.push(5);
        stack1.push(2);
        stack1.push(3);

        stack1.sortedStack(stack1);
    }
}
