// Matrix transpose

// Convert rows into columns in a two-dimensional array.

// Intermediate 

public class MatrixTranspose {

    public static int[][] transposed (int[][] a) {

        int rows = a.length;
        int cols = a[0].length;

        int[][] result = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = a[i][j];
            }
        }

        return result;
    }

    public static void main(String args[]) {
        int[][] a = { 
            {1, 2, 3}, 
            {4, 5, 6},
            {7, 8, 9}
         };

        int[][] t = transposed(a);

        for (int[] row : t) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}