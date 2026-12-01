
import java.util.ArrayDeque;
import java.util.Deque;

public class Test163 {

    public static int precedence(char ch) {

        switch (ch) {

            case '+':
            case '-':
                return 1;

            case '*':
            case '/':
                return 2;
        }

        return -1;
    }

    public static void calculate(
            Deque<Integer> values,
            Deque<Character> operators) {

        int b = values.pop();
        int a = values.pop();

        char op = operators.pop();

        switch (op) {

            case '+':
                values.push(a + b);
                break;

            case '-':
                values.push(a - b);
                break;

            case '*':
                values.push(a * b);
                break;

            case '/':
                values.push(a / b);
                break;
        }
    }

    public static int evaluateInfix(String exp) {

        Deque<Integer> values = new ArrayDeque<>();
        Deque<Character> operators = new ArrayDeque<>();

        for (int i = 0; i < exp.length(); i++) {

            char ch = exp.charAt(i);

            if (Character.isWhitespace(ch)) {
                continue;
            }

            if (Character.isDigit(ch)) {

                int num = 0;

                while (i < exp.length() &&
                        Character.isDigit(exp.charAt(i))) {

                    num = num * 10 +
                            (exp.charAt(i) - '0');

                    i++;
                }

                values.push(num);
                i--;

            }

            else if (ch == '(') {

                operators.push(ch);

            }

            else if (ch == ')') {

                while (!operators.isEmpty() &&
                        operators.peek() != '(') {

                    calculate(values, operators);
                }

                operators.pop();

            }

            else {

                while (!operators.isEmpty() &&
                        operators.peek() != '(' &&
                        precedence(operators.peek()) >= precedence(ch)) {

                    calculate(values, operators);
                }

                operators.push(ch);
            }
        }

        while (!operators.isEmpty()) {

            calculate(values, operators);
        }

        return values.pop();
    }

    public static void main(String[] args) {

        String exp = "10 + (2 * (3 + 4))";

        System.out.println(evaluateInfix(exp));
    }
}
