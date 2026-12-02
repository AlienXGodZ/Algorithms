
public class Test165 {

    // Node class
    private static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Stack variables
    private Node top;
    private int size;

    // Push operation
    public void push(int data) {

        Node newNode = new Node(data);

        newNode.next = top;

        top = newNode;

        size++;
    }

    // Pop operation
    public int pop() {

        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        int removed = top.data;

        top = top.next;

        size--;

        return removed;
    }

    // Peek operation
    public int peek() {

        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        return top.data;
    }

    // Check empty
    public boolean isEmpty() {

        return top == null;
    }

    // Get size
    public int size() {

        return size;
    }

    // Display Stack
    public void display() {

        Node current = top;

        while (current != null) {

            System.out.print(current.data + " ");

            current = current.next;
        }

        System.out.println();
    }


    public static void main(String[] args) {

            Test165 stack = new Test165();

            // Push
            stack.push(10);
            stack.push(20);
            stack.push(30);

            // Display
            stack.display();

            // Peek
            System.out.println("Top: " + stack.peek());

            // Pop
            System.out.println("Removed: " + stack.pop());

            // Display again
            stack.display();

            // Size
            System.out.println("Size: " + stack.size());

            // Empty check
            System.out.println("Is Empty: " + stack.isEmpty());

        }
    }



