package Functions;

import java.util.Scanner;

public class BinaryToDecimal {

    //Function to perform Binary to Decimal operation
    public static void BinDec(int n, int power, int binary) {

        while (n > 0) {
            
            int LD = n % 10;  // For getting last digit from the number
            binary = binary + (LD * (int) Math.pow(2, power)); // to perform binary operation
            n = n / 10; //To remove the last digit from the number
            
            //Incremention of power value
            power++;
        }

        System.out.print(binary);
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Taking input from the user
        System.out.print("Enter a Binary Number : ");
        int n = sc.nextInt();

        int power = 0;
        int binary = 0;

        //Calling the Function
        BinDec(n, power, binary);
    }
}
