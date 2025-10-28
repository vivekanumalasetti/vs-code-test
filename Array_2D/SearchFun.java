import java.util.*;

public class SearchFun {
    
//IN this file we will code how to take input of 2D arrays and how to search the
// row & coloum of a element in a matrix

    //Method to perform the Search Function in a 2D-Array
    public static void searchNum(int matrix[][],int n, int m, int key){
        int find = 0;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if (matrix[i][j] == key) {
                    System.out.println("Key " + key  + " is at : "+ "["+ i + ","+ j+ "]");
                    find = 0;
                    break;
                } 
            }

            if(find == 0){
                break;
            }
        }

        if (find != 0) {
            System.out.println("Key is not found");
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the now of rows : ");
        int R = sc.nextInt();

        System.out.print("Enter the now of Coloumns : ");
        int C = sc.nextInt();

        //Declaration of a 2D-Array or a Matrix
        int matrix[][] = new int[R][C];

        int n = matrix.length;  //Total elements in a row
        int m = matrix[0].length;  //Total elements in a coloum

        System.out.println("Enter the Elements in the Matrix : ");
        //Taking input from user
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                matrix[i][j] = sc.nextInt();
            }
        }


        System.out.println("The Matrix ");
        //Printing the output
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        
        System.out.print("Enter the key Element to find : ");
        int key = sc.nextInt();

        searchNum(matrix, n, m, key);

    }
    
}

