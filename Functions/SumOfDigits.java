package Functions;

import java.util.Scanner;

public class SumOfDigits {

    //Function to print the sum of the digits in a number
    public static void DigitsSum(int n, int sum) {
        while (n > 0) {
            int LD = n % 10;
            sum = sum + LD;
            n = n / 10;
        }

        System.out.print(sum);
        System.out.println();
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int n = sc.nextInt();

        int sum = 0;

        DigitsSum(n, sum);


    }
}
