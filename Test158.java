
import java.util.ArrayDeque;
import java.util.Deque;

public class Test158 {

    public static String postfixToPrefix(String postfix) {

        Deque<String> stack = new ArrayDeque<>();

        for (int i = 0; i < postfix.length(); i++) {

            char ch = postfix.charAt(i);

            if (Character.isLetterOrDigit(ch)) {

                stack.push(String.valueOf(ch));

            } else {

                String right = stack.pop();
                String left = stack.pop();

                String result = ch + left + right;

                stack.push(result);
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        String postfix = "AB+C*";

        String result = postfixToPrefix(postfix);

        System.out.println("Postfix: " + postfix);
        System.out.println("Prefix: " + result);
    }
}
