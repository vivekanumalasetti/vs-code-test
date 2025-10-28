import java.util.*;

public class SearchElement {
    //Method to perform the Search Function
    public static void SearchFun(int matrix[][],int n,int m,int key){
        int row = 0;
        int col = m-1;
        int found = 0;

        while (row < n && col >= 0) {
            if (matrix[row][col] == key) {
                System.out.print( "[" + row + "," + col + "]");
                found = 1;
                break;
            } else if(key < matrix[row][col]){
                col--;
            } else if(key > matrix[row][col]){
                row++;
            }
        }

        if (found == 0) {
            System.out.print("Key is not found");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int matrix[][] = {{1,2,3,4},
                          {5,6,7,8},
                          {9,10,11,12},
                          {13,14,15,16}};
        System.out.print("Enter your key : ");
        int key = sc.nextInt();

        int n = matrix.length;
        int m = matrix[0].length;

        SearchFun(matrix, n, m, key);
        System.out.println();
    }
}
