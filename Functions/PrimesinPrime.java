package Functions;

import java.util.Scanner;

public class PrimesinPrime {

    //Method to Check the given number is prime or not
    public static void prime(int n) {
        for(int j = 2; j <= n; j++ ){
            int prime = 1;
            
            //Loop to check prime
            for(int i = 2; i <= j/2; i++ ){

                //Condition to check Prime
                if (j % i == 0) {
                prime = 0;
                break;
               }
            }
            
            //Output Prime
            if (prime == 1) {
                System.out.print(j + " ");
            }
    }
}

    // //Method to print all the primes in the given range
    // public static void primesrange(int n, int prime) {
    //     for(int i = 0; i <= n; i++){
    //         if (prime(i)) {
                
    //         }
    //     }
    // }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Taking input from the user
        System.out.print("Enter the range : ");
        int n = sc.nextInt();

        prime(n);
        System.out.println();
    }
}
