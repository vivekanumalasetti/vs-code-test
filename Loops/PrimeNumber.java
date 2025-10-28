package Loops;
import java.util.*;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your number : ");
        int n = sc.nextInt();

        if (n == 2) {
            System.out.println(n + " is a prime number");
        } else {

        int isPrime = 1;

        //We can also use the " Math.sqrt(n) " function for finding the number is prime or not

        for(int i = 2; i < n-1; i++){ //We can also use "n/2" instead of "n-1"
            if (n % i == 0) {
                isPrime = 0;
                break;
            }
        }

        if (isPrime == 1) {
            System.out.println(n + " is a Prime number");
        } else {
            System.out.println(n + " is not a Prime number ");
        }

    }
    }
}
