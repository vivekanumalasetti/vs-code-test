package Patterns;

import java.util.Scanner;

public class ButterflyPattern {

    //Function to print ButterFly Pattern
    public static void Bp(int n){
        //first loop
        for(int i = 1; i <= n; i++){

            //Stars
            for(int j = 1; j<=i; j++){
                System.out.print(" * ");
            }

            //Spaces
            for(int j = 1; j <= 2 * (n-i); j++){
                System.out.print("   ");
            }

            //Stars
            for(int j = 1; j <= i; j++){
                System.out.print(" * ");
            }

            System.out.println();
        }

        //Inverted Pattern
        for(int i = n; i >= 1; i--){

            //Stars
            for(int k = 1; k <= i; k++){
                System.out.print(" * ");
            }

            //Spaces
            for(int k = 1; k <= 2 * (n-i); k++){
                System.out.print("   ");
            }

            //Stars
            for(int k = 1; k <= i; k++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the n : ");
        int n = sc.nextInt();

        System.out.println("Your ButterFly Pattern");
        Bp(n);

    }
}
