package Recursion;

import java.util.Scanner;

public class PrintIncreasingOrder {
    //Recursive Function to perform the printing the Numbers in Increasing order
    public static void PrintInc(int n){
        //Base-case
        if(n == 1){
            System.out.print(n + " ");
            return;
        }
        PrintInc(n-1);
        System.out.print(n+ " ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value : ");
        int n = sc.nextInt();

        PrintInc(n);
        System.out.println();

    }
}
