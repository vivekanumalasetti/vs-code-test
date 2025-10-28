package Recursion;

import java.util.Scanner;

public class PrintDecreasing {

    //Recursive Function to perform the printing the Numbers in Decreasing order
    public static void Printdec(int n){
        //Base-case
        if( n == 1){
            System.out.println(n);
            return;
        }
        System.out.print(n + " ");
        Printdec(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value : ");
        int n = sc.nextInt();
        Printdec(n);
    }
}
