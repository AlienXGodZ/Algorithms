import java.util.ArrayDeque;
import java.util.Deque;

public class Test161{

    public static int evaluatePostfix(String exp){

        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < exp.length(); i++){

            char ch = exp.charAt(i);

            if(Character.isWhitespace(ch)){

                continue;

            }

            if(Character.isDigit(ch)){

            int num = 0;

            while(i < exp.length() && Character.isDigit(exp.charAt(i))){

                num = num * 10 + (exp.charAt(i) - '0');
                i++;

            }

            stack.push(num);
            i--;

            }else{

                int b = stack.pop();
                int a = stack.pop();

                switch (ch){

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

                        throw new IllegalArgumentException("Invalid Character");


                }

            }

        }

        return stack.pop();

    }


    public static void main(String[] args){

        String exp = "12 5 + 3 *";

        System.out.println(evaluatePostfix(exp));


    }

}