package corejava.arrays;

public class DiagonalSumMatrix {

    public static void main(String[] args) {

        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        System.out.println(diagonalSum(arr));
    }

    public static int diagonalSum(int[][] arr) {

        if (arr == null) {
            throw new IllegalArgumentException("Array can't be null");
        }

        if (arr.length == 0) {
            return 0;
        }

        int sum = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {

            // Primary diagonal
            sum += arr[i][i];

            // Secondary diagonal
            if (i != n - 1 - i) {
                sum += arr[i][n - 1 - i];
            }
        }

        return sum;
    }
}