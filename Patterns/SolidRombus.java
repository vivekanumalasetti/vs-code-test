package Patterns;

import java.util.Scanner;

public class SolidRombus {

    //Function to print the rombus
    public static void sr(int n){
        for(int i = 1; i <= n; i++){
            //Spaces
            for(int j = 1; j <= n-i; j++){
                System.out.print("  ");
            }

            //Stars
            for(int j = 1; j <= n; j++){
                System.out.print("*");
            }

            System.out.println();
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your n : ");
        int n = sc.nextInt();

        sr(n);


    }
}
