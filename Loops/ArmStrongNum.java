package Loops;

import java.util.Scanner;

//Example is 153 = 1 of cube + 5 of cube + 3 of cube  = 153 it is called ArmStrong number
// 1 + 125 + 27 = 153 = 153; it is a ArmStrong Number

//if 121 = 1 of cube + 2 of cube + 1 of cube != 121 it is not a Armstrong number
// 1 + 8 + 1 != 121; Not a ArmStrong Number


public class ArmStrongNum {
    //Method to perform the ArmStrongFunction 1^3 + 5^3+ 3^3 = 153 == 1+125+27 = 153
    public static void armstorng(int num){
        int sum = 0;
        int A = num;

        while (num > 0) {
            int LD = num % 10;
            int cubeNum = LD * LD * LD;
            sum = sum + cubeNum;
            num = num / 10;
        }

        if (A == sum) {
            System.out.println(A + " is an ArmStrong Number");
        } else {
            System.out.println(A + " is not an ArmStrong Number");

        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int num = sc.nextInt();

        System.out.print("The number is : ");
        armstorng(num);


    }
}
