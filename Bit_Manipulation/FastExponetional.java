package Bit_Manipulation;

import java.util.Scanner;

public class FastExponetional {

    //Method to find the fast exponetions value
    public static void fastexp(int n,int a){
        int ans = 1;

        while (n > 0) {
            if ((n & 1) != 0) {
                ans = ans * a;
            }
            a = a * a;
            n = n >> 1;
        }

        System.out.println(ans);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n : ");
        int n = sc.nextInt();

        System.out.print("Enter the value of a : ");
        int a = sc.nextInt();

        System.out.print("The Exponetioal value is : ");
        fastexp(n, a);

        System.out.println(~5);
 
    }
}
