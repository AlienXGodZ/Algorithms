import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.DelayQueue;

public class Test156{

    public static String postfixtoInfix(String postfix){

        Deque<String> stack = new ArrayDeque<>();

        for(int i = 0; i < postfix.length(); i++){

            char ch = postfix.charAt(i);

            if(Character.isWhitespace(ch)){

                continue;

            }else if(Character.isLetterOrDigit(ch)){

                stack.push(String.valueOf(ch));

            }else{

                String right = stack.pop();
                String left = stack.pop();

                String result = "(" + left + ch + right + ")";

                stack.push(result);


            }

        }

        return stack.pop();

    }

    public static void main(String[] args){

        String postfix = "ABC*+";

        String result = postfixtoInfix(postfix);

        System.out.println(result);

    }

}