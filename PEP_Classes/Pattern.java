package PEP_Classes;

import java.util.Scanner;

public class Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int n = sc.nextInt();

        // char counter = 'A';

        // //Character Pattern
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print(counter);
        //         counter++;
        //     }

        //     System.out.println();
        // }

        // int num = 1;
        // //Floyds Triangle
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print(num+ " ");
        //         num++;
        //     }

        //     System.out.println();
        // }

        //Hollow Rhombus
        for(int i=1; i<=n; i++){

            //Spaces
            for(int j=1; j<= n-i; j++){
                System.out.print("   ");
            }

            //Stars
            for(int k=1; k<=n; k++){
                if (i == 1 || i == n || k == 1 || k == n) {
                    System.out.print(" * ");
                }else{
                    System.out.print("   ");
                }
            }

            System.out.println();

        }
    }
}
