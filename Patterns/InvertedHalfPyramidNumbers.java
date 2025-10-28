package Patterns;

import java.util.Scanner;

public class InvertedHalfPyramidNumbers {

    public static void IHPN(int n){
        //Logic && Row function
        for(int i = 1; i <= n; i++){
            //Coloum function
            for(int j = 1; j <= n - i + 1; j++){
                System.out.print(" " + j + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the n : ");
        int n = sc.nextInt();

        System.out.println("Your pattern ");
        IHPN(n);


    }
}
