package Functions;

import java.util.Scanner;

public class Binomial {

    //Fuction for finding Factorial
    public static int Fact(int n){

        int fact = 1;

        //Runnig a loop to find factorial
        for(int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;

    }

    //Creating a Function for finding Binomial Coffecent
    public static void BinCoff(int n, int r){
        int fact_n = Fact(n);
        int fact_r = Fact(r);
        int fact_nmr = Fact(n-r);

        int BinCoff = fact_n / (fact_r * fact_nmr);
        System.out.println("The value is : " + BinCoff);

    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Taking input from user
        System.out.print("Enter the n value : ");
        int n = sc.nextInt();

        //Taking input from user
        System.out.print("Enter the r value : ");
        int r = sc.nextInt();

        BinCoff(n, r);


    }
}
