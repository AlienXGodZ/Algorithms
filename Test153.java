import java.util.ArrayDeque;
import java.util.Deque;

public class Test153{

    public static int LargestRectangleArea(int[] heights){

        int n = heights.length;

        Deque<Integer> stack = new ArrayDeque<>();

        int maxarea = 0;

        for(int i = 0; i < n; i++){

            int currentheight;

            if(i == n){

                currentheight = 0;

            }else{

                currentheight = heights[i];

            }

            while(!stack.isEmpty() && currentheight < heights[stack.peek()]){

                int height = heights[stack.pop()];

                int rightboundary = i;

                int leftboundary;

                if(stack.isEmpty()){

                    leftboundary = -1;

                }else{

                    leftboundary = stack.peek();

                }

                int width = rightboundary - leftboundary - 1;

                int area = height * width;

                maxarea = Math.max(maxarea,area);

            }

            stack.push(i);


        }

        return maxarea;

    }


    public static void main(String[] args){

        int[] heights = {2, 1, 5, 6, 2, 3};

        int result = LargestRectangleArea(heights);

        System.out.println("LargestRectangularArea: " + result);


    }

}