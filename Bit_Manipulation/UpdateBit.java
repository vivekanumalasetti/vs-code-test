package Bit_Manipulation;

import java.util.Scanner;

public class UpdateBit {

    //Method to find Clear
    public static int clear(int n,int i){
        int Bit_Mask = ~(1<<i);
        return n & Bit_Mask;
    }

    //Method to find set
    public static int set(int n, int i){
        int Bit_Mask = 1<<i;
        return n | Bit_Mask;
    }

    //Method to find the update
    public static int update(int n,int i,int update_Value){
        if (update_Value == 0) {
            return clear(n, i);
        } else{
            return set(n, i);
        }

        // n = clear(n, i);
        // int Bit_Mask = update_Value << i;
        // return n | Bit_Mask;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = 10;
        int i = 2;
        System.out.print("Enter the update value : ");
        int update_Value = sc.nextInt();

        System.out.print("Here is the update value : ");
        System.out.println(update(n, i, update_Value)) ;

    }
}
