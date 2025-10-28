package Functions;

import java.util.Scanner;

public class FactorialSum {

    public static void fact(int n, int fact) {
        int sum = 0;

        for(int i = 1; i <= n; i++){
                fact = fact * i;
                sum = sum + i;
        }

        System.out.println(fact );
        System.out.print("The sum of factorial : ");
        System.out.println(sum);

    }

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         //Taking Input from the user
         System.out.print("Enter the number : ");
         int n = sc.nextInt();

         int fact = 1;

         System.out.print("The factorial of the number : ");
         fact(n, fact);



    }
    
}
