package Patterns;

import java.util.Scanner;

public class HollowRectangle {

    //Function to perform the Hollow Rectangle
    public static void HR(int row, int col) {
        for(int i = 1; i <= row; i++){
            for(int j = 1; j <= col; j++){
                if (i == 1 || i == row || j == 1 || j == col) {
                    System.out.print(" * "); // Extra Spacing show impact on the patterns codes
                } else{
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    } 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of Row : ");
        int row = sc.nextInt();

        System.out.print("Enter the value of Coloum : ");
        int col = sc.nextInt();

        HR(row, col);
    }
    
}
