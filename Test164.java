
class MyStack {

    int[] arr;
    int top;
    int capacity;

    // Constructor
    MyStack(int size) {
        capacity = size;
        arr = new int[capacity];
        top = -1;
    }

    // Push
    void push(int value) {

        if (isFull()) {
            System.out.println("Stack Overflow");
            return;
        }

        top++;
        arr[top] = value;
    }

    // Pop
    int pop() {

        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }

        int removed = arr[top];
        top--;

        return removed;
    }

    // Peek
    int peek() {

        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        return arr[top];
    }

    // Check empty
    boolean isEmpty() {
        return top == -1;
    }

    // Check full
    boolean isFull() {
        return top == capacity - 1;
    }

    // Size
    int size() {
        return top + 1;
    }

    // Display
    void display() {

        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}

public class Test164 {

    public static void main(String[] args) {

        MyStack s = new MyStack(5);

        s.push(10);
        s.push(20);
        s.push(30);

        System.out.println("Stack elements:");
        s.display();

        System.out.println("Top element: " + s.peek());

        System.out.println("Removed: " + s.pop());

        System.out.println("Current size: " + s.size());

        System.out.println("Is empty? " + s.isEmpty());

        System.out.println("Is full? " + s.isFull());
    }
}
