package Functions;

import java.util.Scanner;

public class DecimalToBinary {

    //Method to perform a Decimal to Binary Conversion
    public static void DecBin(int n, int power, int decimal){

        // // Shrida
        while (n > 0) {
            int rem = n % 2;
            decimal = decimal + (rem * (int) Math.pow(10, power));
            n = n / 2;

            power++;
        }

        // //My Own way to convert the Dec to Binary
        // while (n > 0) {
        //     int ld = n % 2;
        //     decimal = (decimal * 10)  + ld;
        //     n = n/2;
        // }

        System.out.print(decimal);
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Taking input from the user
        System.out.print("Enter a Decimal Number : ");
        int n = sc.nextInt();    

        int power = 0; //power value
        int decimal = 0; //A continer for the decimal

        //calling the function
        DecBin(n, power, decimal);


    }
}
