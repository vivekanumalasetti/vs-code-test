package Bit_Manipulation;

import java.util.Scanner;

public class EvenOdd {

    //Method to find the number is odd or even using Bit manipulation
    public static void BitMan(int n){
        int Bit_Mask = 1;

        if((n & Bit_Mask) == 0){
            System.out.println(n + "  is a Even Number");
        } else if((n & Bit_Mask) != 0){
            System.out.println(n+ "  is a Odd Number");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Value : ");
        int n = sc.nextInt();

        BitMan(n);


    }
    
}
