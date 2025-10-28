package Patterns;

import java.util.Scanner;

public class HalfPyrmid {

    //Method to Print the Inverted Pyrmid
    public static void IHP(int n) {
        for(int i = 1; i <= n; i++) {
            //To print Spaces
            for(int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }
            System.out.println();

            //To print Stars
            for(int k = 1; k <= i; k++) {
                System.out.print(" " + k + " ");
            }
            // System.out.println();

        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of Row : ");
        int n = sc.nextInt();

        IHP(n);
    }
}
