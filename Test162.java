
import java.util.ArrayDeque;
import java.util.Deque;

public class Test162 {

    public static int evaluatePrefix(String exp) {

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = exp.length() - 1; i >= 0; i--) {

            char ch = exp.charAt(i);

            if (Character.isWhitespace(ch)) {
                continue;
            }

            if (Character.isDigit(ch)) {

                int num = 0;
                int place = 1;

                while (i >= 0 &&
                        Character.isDigit(exp.charAt(i))) {

                    num += (exp.charAt(i) - '0') * place;

                    place *= 10;
                    i--;
                }

                stack.push(num);
                i++;

            } else {

                int a = stack.pop();
                int b = stack.pop();

                switch (ch) {

                    case '+':
                        stack.push(a + b);
                        break;

                    case '-':
                        stack.push(a - b);
                        break;

                    case '*':
                        stack.push(a * b);
                        break;

                    case '/':
                        stack.push(a / b);
                        break;
                }
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        String exp = "- * 8 4 6";

        System.out.println(evaluatePrefix(exp));
    }
}
