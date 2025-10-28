import java.util.*;

public class SprialMatrix {

    //Method to perform the Spiral Matrix
    public static void spiralMat(int matrix[][], int n, int m){
        int startRow = 0;
        int startCol = 0;
        int endRow = n-1;
        int endCol = m-1;

        while(startRow <= endRow && startCol <= endCol){

            //i is used to print the ROW ELEMENTS
            //j is used to print the COLOUM ELEMENTS


            //Top
            for(int i=startCol; i<=endCol; i++){
                System.out.print(matrix[startRow][i]+" ");
            }

            //Right
            for(int j=startRow+1; j<=endRow; j++){
                System.out.print(matrix[j][endCol]+ " ");
            }

            //Bottom
            for(int i=endCol-1; i>=startCol; i--){
                System.out.print(matrix[endRow][i]+ " ");
            }

            //Left
            for(int j=endRow-1; j>=endRow+1; j++){
                System.out.print(matrix[j][startCol]+ " ");
            }

            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
        System.out.println();
    }
    
    public static void main(String[] args){
        int matrix[][] = {{1,2,3,4},
                          {5,6,7,8},
                          {9,10,11,12},
                          {13,14,15,16}
                        };

        int n = matrix.length; //Lenght of the Row
        int m = matrix[0].length; //Length of the Coloum
        
        System.out.print("The Elements in a Spiral Matrix is : ");
        spiralMat(matrix, n, m);
    }
}
