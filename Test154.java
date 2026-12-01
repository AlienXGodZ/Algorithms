import java.util.ArrayDeque;
import java.util.Deque;

public class Test154{

    public static int procedure(char ch) {

        switch (ch) {

            case '+':
            case '-':
                return 1;

            case '*':
            case '/':
            case '%':
                return 2;

            case '^':
                return 3;

            default:

                return -1;

        }

    }

        static boolean isOperator(char ch){

        return ch == '+'|| ch == '-' || ch == '*' || ch == '/' || ch == '%' || ch == '^';

        }

    public static String infixtoPostfix(String infix) {

        StringBuilder output = new StringBuilder();

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < infix.length(); i++) {

            char ch = infix.charAt(i);

            if (Character.isWhitespace(ch)) {

                continue;

            }

            if (Character.isLetterOrDigit(ch)) {

                output.append(ch);

            } else if (ch == '(') {

                stack.push(ch);

            } else if (ch == ')') {

                while (!stack.isEmpty() && stack.peek() != '(') {

                    output.append(stack.pop());

                }

                if (stack.isEmpty()) {

                    throw new IllegalArgumentException("Mismatch Parenthesis");

                }

                stack.pop();

            }

            else if (isOperator(ch)) {

                while (!stack.isEmpty() && stack.peek() != '(' && (procedure(stack.peek()) > procedure(ch) || procedure(stack.peek()) == procedure(ch) && stack.peek() != '^')) {

                    output.append(stack.pop());

                }

                stack.push(ch);

            } else {

                throw new IllegalArgumentException("Invalid character: " + ch);

            }

        }

        while (!stack.isEmpty()) {

            char ch = stack.pop();

            if (ch == '(') {

                throw new IllegalArgumentException("Mismatch Parenthesis");

            }

            output.append(ch);

        }

        return output.toString();

    }



    public static void main(String[] args){

        String infix = "A*(B+C)";

        String result = infixtoPostfix(infix);

        System.out.println("Infix: " + infix);

        System.out.println("Postfix: " + result);


    }

}