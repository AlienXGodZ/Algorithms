import java.util.ArrayDeque;
import java.util.Deque;

public class Test152{

    static class MinStack {

        Deque<Integer> stack = new ArrayDeque<>();

        Deque<Integer> minstack = new ArrayDeque<>();

        void push(int val){

            stack.push(val);

            if(minstack.isEmpty() || val <= minstack.peek()){

                minstack.push(val);

            }

        }

        void pop(){

            if (stack.isEmpty()) {
                System.out.println("Stack is empty");
                return;
            }

            int deleted = stack.pop();

            if(deleted == minstack.peek()){

                minstack.pop();

            }

        }

        int top(){

            return stack.peek();

        }

        int getMin(){

            return minstack.peek();

        }


    }

    public static void main(String[] args){

        MinStack s = new MinStack();

        s.push(8);
        s.push(3);
        s.push(6);
        s.push(1);

        System.out.println("Minimum: " + s.getMin());

        s.pop();

        System.out.println("Top: " + s.top());
        System.out.println("Minimum: " + s.getMin());




    }

}