package Functions;

import java.util.*;

public class PrimeNumbers {

    //Creating a function to check a number is prime or not
    public static void Prime(int n, int prime){

        for(int i = 2; i <= n-1; i++) {
            if (n % i == 0) {
                prime = 0;
            }
        }

        if (prime == 1) {
            System.out.println(n + " is a Prime number");
        } else{
            System.out.println(n + " is not a Prime number");
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        int prime = 1;

        Prime(n, prime);

    }
}
