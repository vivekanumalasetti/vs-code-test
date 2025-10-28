package Patterns;

import java.util.Scanner;

public class HollowRombus {

    //Function to print the Hollow Rhomubs
    public static void Hollowrom(int n){
        //For Outer loop and N number of lines
        for(int i = 1; i<=n ; i++ ){

            //Spaces
            for(int j = 1; j <= n-i ; j++){
                System.out.print("   ");
            }

            //for Hollow Rhomubs 
            for(int j = 1; j <= n; j++){
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print(" * ");
                } else {
                    System.out.print("   ");
                }
            }

            //Next Line
            System.out.println();
        } 
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your n : ");
        int n = sc.nextInt();

        Hollowrom(n);
    }
}
