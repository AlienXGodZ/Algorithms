
import java.util.ArrayDeque;
import java.util.Deque;

public class Test157 {

    public static String prefixToInfix(String prefix) {

        Deque<String> stack = new ArrayDeque<>();

        for (int i = prefix.length() - 1; i >= 0; i--) {

            char ch = prefix.charAt(i);

            if (Character.isLetterOrDigit(ch)) {

                stack.push(String.valueOf(ch));

            } else {

                String left = stack.pop();
                String right = stack.pop();

                String result = "(" + left + ch + right + ")";

                stack.push(result);
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        String prefix = "*+ABC";

        String result = prefixToInfix(prefix);

        System.out.println("Prefix: " + prefix);
        System.out.println("Infix: " + result);
    }
}
