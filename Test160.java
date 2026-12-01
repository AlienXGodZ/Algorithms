import java.util.ArrayDeque;
import java.util.Deque;

public class Test160{

    public static int evaluatePostfix(String exp){

        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < exp.length(); i++) {

            char ch = exp.charAt(i);

            if (Character.isWhitespace(ch)) {

                continue;

            }

            if (Character.isLetterOrDigit(ch)) {

                stack.push(ch - '0');

            } else {

                int b = stack.pop();
                int a = stack.pop();

                switch (ch) {

                    case '+':
                        stack.push(a + b);
                        break;

                    case '-':
                        stack.push(a - b);
                        break;

                    case '%':
                        stack.push(a % b);
                        break;

                    case '/':
                        stack.push(a / b);
                        break;

                    case '*':
                        stack.push(a * b);
                        break;

                    default:
                        throw new IllegalArgumentException("invalid character");

                }

            }

        }

        return stack.pop();

    }

    public static void main(String[] args){

        String exp = "5 3 2 * +";

        System.out.println(evaluatePostfix(exp));


    }

}