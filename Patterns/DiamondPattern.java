package Patterns;

import java.util.Scanner;

public class DiamondPattern {

    //Function to perform the Diamond Pattern
    public static void diamondpatttern(int n){

        //Normal Half-Diamond 
        for(int i = 1; i <= n; i++){
            //Spaces
            for(int j = 1; j <= n-i; j++){
                System.out.print("   ");
            }

            //Stars
            for(int j = 1; j <= (2*i) - 1; j++){
                System.out.print(" * ");
            }

            //Next Line
            System.out.println(); 
        }

        //Inveretd Half-Diamond
        for(int i = n; i >= 1; i--){
            //Spaces
            for(int j = 1; j <= n-i; j++){
                System.out.print("   ");
            }

            //Stars
            for(int j = 1; j <= (2*i) - 1; j++){
                System.out.print(" * ");
            }

            //Next Line
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the n : ");
        int n = sc.nextInt();

        diamondpatttern(n);
    }
}
