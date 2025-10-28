package Bit_Manipulation;

import java.util.Scanner;

public class Get_Set_Clear {

    //Method to Perform the Get Function at i th value
    public static void get(int n,int i){
        int Bit_Mask = 1<<i;

        if((n & Bit_Mask) == 0){
            System.out.println("0");
        } else{
            System.out.println("1");
        }
    }


    //Method to Perform the Set Function at i th value
    public static void set(int n,int i){
        int Bit_Mask = 1<<i;

        System.out.println(n | Bit_Mask); 
    }


    //Method to Perform the Clear Function at i th value
    public static void clear(int n,int i){
        int Bit_Mask = ~(1<<i);

        int value = (n & Bit_Mask);

        System.out.println(value);
    }

    public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n = 10;
            int i = 2;


            System.out.print("Here is the value of Get Function : ");
            get(n, i);

            System.out.print("Here is the value of Set Function : ");
            set(n, i);

            System.out.print("Here is the value of Clear Function : ");
            clear(n, i);

    }
    
}
