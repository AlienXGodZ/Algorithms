import java.util.ArrayDeque;
import java.util.Deque;

public class Test151 {

    public static void main(String[] args){

        String str = "ABCD";

        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i < str.length(); i++){

            stack.push(str.charAt(i));

        }

        String result = " ";

        while(!stack.isEmpty()){

            result = result + stack.pop();

        }

        System.out.print(result);

    }

}
