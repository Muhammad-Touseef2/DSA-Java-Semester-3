public class ArrayStack implements Stacks {

    private int size;
    private Object[] array;

    public ArrayStack(int capacity) {
        array = new Object[capacity];
    }

    // Return stack size
    public int size() {
        return size;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Return top element
    public Object peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        return array[size - 1];
    }

    // Add element
    public void push(Object data) {
        if (size == array.length) {
            resize();
        }

        array[size++] = data;
    }

    // Remove top element
    public Object pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        Object removed = array[--size];
        array[size] = null;

        return removed;
    }

    // Increase stack capacity
    public void resize() {
        Object[] oldArray = array;
        int newCapacity = oldArray.length == 0 ? 1 : oldArray.length * 2;

        array = new Object[newCapacity];
        System.arraycopy(oldArray, 0, array, 0, size);
    }

    // Display stack
    @Override
    public String toString() {
        if (isEmpty()) {
            return "Stack is Empty";
        }

        StringBuilder builder = new StringBuilder();

        for (int i = size - 1; i >= 0; i--) {
            builder.append(array[i]).append(" ");
        }

        return builder.toString();
    }

    // Split stack into two parts
    public Object[] breakStacks(ArrayStack stack) {
        if (stack.isEmpty()) {
            throw new IllegalStateException("Stack is empty, we cannot break it");
        }

        int originalSize = stack.size();
        int mid = originalSize / 2;

        ArrayStack stack1 = new ArrayStack(Math.max(1, mid));
        ArrayStack stack2 = new ArrayStack(Math.max(1, originalSize - mid));

        for (int i = 0; i < mid; i++) {
            stack1.push(stack.pop());
        }

        for (int i = mid; i < originalSize; i++) {
            stack2.push(stack.pop());
        }

        return new Object[]{stack1, stack2};
    }

    // Merge two stacks
    public ArrayStack mergeStacks(ArrayStack s1, ArrayStack s2) {
        ArrayStack mergeStack = new ArrayStack(s1.size() + s2.size());

        while (!s1.isEmpty()) {
            mergeStack.push(s1.pop());
        }

        while (!s2.isEmpty()) {
            mergeStack.push(s2.pop());
        }

        return mergeStack;
    }

    // Compare two stacks
    public boolean isEqual(ArrayStack s1, ArrayStack s2) {
        if (s1.size() != s2.size()) {
            return false;
        }

        while (!s1.isEmpty()) {
            if (!s1.pop().equals(s2.pop())) {
                return false;
            }
        }

        return true;
    }

    // Return bottom element
    public Object printBottomElement(ArrayStack stack) {
        if (stack.isEmpty()) {
            return null;
        }

        return stack.array[0];
    }

    // Return middle element
    public Object printMiddleElement(ArrayStack stack) {
        if (stack.isEmpty()) {
            return null;
        }

        return stack.array[stack.size / 2];
    }

    // Push element at bottom
    public void pushAtBottom(Object data) {
        if (isEmpty()) {
            push(data);
            return;
        }

        Object top = pop();
        pushAtBottom(data);
        push(top);
    }

    // Split stack while preserving original order
    public Object[] breakWithOrder(ArrayStack stack) {
        if (stack.isEmpty()) {
            return null;
        }

        int actualSize = stack.size();
        int mid = actualSize / 2;

        ArrayStack stack1 = new ArrayStack(Math.max(1, mid));
        ArrayStack stack2 = new ArrayStack(Math.max(1, actualSize - mid));

        Object[] elements = new Object[actualSize];

        for (int i = actualSize - 1; i >= 0; i--) {
            elements[i] = stack.pop();
        }

        for (int i = 0; i < mid; i++) {
            stack1.push(elements[i]);
        }

        for (int i = mid; i < actualSize; i++) {
            stack2.push(elements[i]);
        }

        return new Object[]{stack1, stack2};
    }

    public static void main(String[] args) {

        ArrayStack stack = new ArrayStack(5);

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.push(6);

        Object[] result = stack.breakWithOrder(stack);

        ArrayStack stack1 = (ArrayStack) result[0];
        ArrayStack stack2 = (ArrayStack) result[1];

        System.out.println("Stack 1: " + stack1);
        System.out.println("Stack 2: " + stack2);
    }
}
