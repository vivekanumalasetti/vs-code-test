package Loops;

import java.util.Scanner;

public class PerfectNum {

    //The sum of all it Factores equal's to itself , Like " 1+2+3 = 6 "
    //EX - 6 , it has factors of 1, 2, 3 soo sum them 1+2+3 = 6; //It is a Perfect number

    //Method to find a number is perfect or not
    public static void perfectnum(int num,int pef){
        int sum = 0;
        for(int i=1; i<num;i++){
            if (num % i == 0) {
                sum = sum + i;
            }
        }

        if (sum == pef) {
            System.out.println(pef + " is a Perfect number");
        } else{
            System.out.println(pef + " is not a Perfect number");
        }
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int pef = num ;

        perfectnum(num, pef);
        System.out.println();


    }
}
