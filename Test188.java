public class Test188 {

    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {

                System.out.print("  ");

            }

            for (int j = 1; j <= i; j++) {

                char ch = (char) ('A' + j - 1);

                    System.out.print(ch + " ");

                }

            for(int j = i -1; j >= 1; j--){

                char ch = (char) ('A' + j - 1);

                System.out.print(ch + " ");

            }

            System.out.println();

        }

    }

}