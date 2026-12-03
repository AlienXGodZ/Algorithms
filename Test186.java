public class Test186 {

    public static void main(String[] args) {

        int n = 5;

        int[][] arr = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {

                System.out.print(" ");

            }

            for (int j = 1; j <= i; j++) {

                if (j == 1 || j == i) {

                    arr[i][j] = 1;

                } else {

                    arr[i][j] = arr[i - 1][j - 1] + arr[i - 1][j];

                }

                System.out.print(arr[i][j] + " ");

            }

            System.out.println();

        }

    }

}