
import java.util.ArrayDeque;
import java.util.Deque;

public class Test159 {

    public static String prefixToPostfix(String prefix) {

        Deque<String> stack = new ArrayDeque<>();

        for (int i = prefix.length() - 1; i >= 0; i--) {

            char ch = prefix.charAt(i);

            if (Character.isLetterOrDigit(ch)) {

                stack.push(String.valueOf(ch));

            } else {

                String left = stack.pop();
                String right = stack.pop();

                String result = left + right + ch;

                stack.push(result);
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        String prefix = "-A*BC";

        String result = prefixToPostfix(prefix);

        System.out.println("Prefix: " + prefix);
        System.out.println("Postfix: " + result);
    }
}
