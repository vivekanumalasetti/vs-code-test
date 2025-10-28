import java.util.*;

public class SumOfDigonal {
    //Method to Find the sum of Digonal of a matrix
    public static void sod(int matrix[][], int n, int m) {
        int sum = 0;

        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j < m; j++) { // Fixed i++ to j++
        //         if (i == j) {
        //             sum = sum + matrix[i][j];
        //         } else if (i + j == m - 1) { // Use m-1 for secondary diagonal condition
        //             sum = sum + matrix[i][j];
        //         }
        //     }
        // }

        for(int i=0 ;i < n; i++){
            sum = sum + matrix[i][i];
            if (i != n-i-1) {
                sum = sum + matrix[i][i];   
            }
        }

        System.out.print(sum);
        System.out.println();
    }

    public static void main(String[] args) {
        int matrix[][] = {{1, 2, 3, 4},
                          {5, 6, 7, 8},
                          {9, 10, 11, 12},
                          {13, 14, 15, 16}} ;

        int n = matrix.length;
        int m = matrix[0].length;

        System.out.print("The Sum of the digonal is : ");
        sod(matrix, n, m);
    }
}
