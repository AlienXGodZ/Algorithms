import java.util.ArrayDeque;
import java.util.Deque;

public class Test155{

    static int procedure(char ch){

        switch (ch){

            case '+':
            case '-':
            return 1;

            case '/':
            case '%':
            case '*':
            return 2;

            case '^':
            return 3;

            default:

                return -1;

        }

    }

    static boolean operation(char ch){

        return ch == '+' || ch == '-' || ch == '/' || ch == '%' || ch == '*';

    }

    public static String reverseandswap(String infix){

        StringBuilder result = new StringBuilder();

        for(int i = infix.length() - 1; i >= 0; i--){

            char ch = infix.charAt(i);

            if(ch == '('){

                result.append(')');

            }else if(ch == ')'){

                result.append('(');

            }else {

                result.append(ch);

            }

        }

        return result.toString();

    }

    public static String infixtoPostfix(String reverse) {

        StringBuilder output = new StringBuilder();

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < reverse.length(); i++) {

            char ch = reverse.charAt(i);

            if (Character.isWhitespace(ch)) {

                continue;

            } else if (Character.isLetterOrDigit(ch)) {

                output.append(ch);

            } else if (ch == '(') {

                stack.push(ch);

            } else if (ch == ')') {

                while (!stack.isEmpty() && stack.peek() != '(') {

                    output.append(stack.pop());

                }

                if (stack.isEmpty()) {

                    throw new IllegalArgumentException("MisMatched Parenthesis");

                }

                stack.pop();

            } else if (operation(ch)) {

                while (!stack.isEmpty() && stack.peek() != '(' && (procedure(stack.peek()) > procedure(ch) || procedure(stack.peek()) == procedure(ch) && stack.peek() != '^')) {

                    output.append(stack.pop());

                }

                stack.push(ch);

            } else {

                throw new IllegalArgumentException("Invalid Character: " + ch);

            }

        }

        while (!stack.isEmpty()) {

            char ch = stack.pop();

            if(ch == '('){

                throw new IllegalArgumentException("Mismatched Parenthesis");

            }

            output.append(ch);


        }

        return output.toString();

    }

    public static String infixtoPrefix(String infix){

        String reverse = reverseandswap(infix);

        String postfix = infixtoPostfix(reverse);

        return new StringBuilder(postfix).reverse().toString();

    }

    public static void main(String[] args){

        String infix = "(A+B)*C-D";

        String result = infixtoPrefix(infix);

        System.out.println("Infix: " + infix);

        System.out.println("Prefix " + result);


    }

}