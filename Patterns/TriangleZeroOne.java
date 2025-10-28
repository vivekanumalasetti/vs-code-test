package Patterns;

import java.util.Scanner;

public class TriangleZeroOne {

    //Function to Print 0-1 Triangle
    public static void Tri(int n){
        //N lines
        for(int i = 1; i <= n; i++){
            //Coloum
            for(int j = 1; j <= i; j++){
                if ((i+j) % 2 == 0) {
                    System.out.print(" 1 ");
                } else{
                    System.out.print(" 0 ");
                }
            }

            //Next Line
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the n : ");
        int n = sc.nextInt();

        Tri(n);

    }
}
