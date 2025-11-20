public class StackUsingArray {

    private String[] stackArray;
    private int top;
    private int capacity;

    public StackUsingArray(int size) {
        stackArray = new String[size];
        capacity = size;
        top = -1;
    }

    public void push(String value) {
        if (top == capacity - 1) {
            expandCapacity();
        }
        stackArray[++top] = value;
        System.out.println(value + " pushed to stack.");
    }

    public String pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Nothing to pop!");
            return null;
        }
        String value = stackArray[top--];
        System.out.println(value + " popped from stack.");
        return value;
    }

    public String peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Nothing to peek!");
            return null;
        }
        return stackArray[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack elements:");
            for (int i = top; i >= 0; i--) {
                System.out.println(stackArray[i]);
            }
        }
    }

    private void expandCapacity() {
        int newCapacity = capacity * 2;
        String[] newArray = new String[newCapacity];
        for (int i = 0; i < capacity; i++) {
            newArray[i] = stackArray[i];
        }
        stackArray = newArray;
        capacity = newCapacity;
        System.out.println("Stack capacity expanded to " + newCapacity);
    }
}