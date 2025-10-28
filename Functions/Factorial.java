package Functions;

import java.util.Scanner;

public class Factorial {

    //Fuction for finding Factorial
    public static void Fact(int n, int fact){

        //Runnig a loop to find factorial
        for(int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.println(fact);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Taking Input from user
        System.out.print("Enter a number to find it's factorial : ");
        int n = sc.nextInt();

        //A value for storeing factorial
        int fact = 1;

        //Calling the Function
        Fact(n, fact);



    }
}
