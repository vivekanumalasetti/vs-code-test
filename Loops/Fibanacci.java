package Loops;
import java.util.*;

public class Fibanacci {
    public static void main(String args[]){
    
        //The sum of two consivetive numbers is the result of the third number
        //Like 1 + 2 = 3;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the numbers below : ");
        int n1 = sc.nextInt();  //Like n1 = 1;
        int n2 = sc.nextInt();  //Like n2 = 2;
        int count = sc.nextInt(); //Till which length you want
        int n3 = 0;

        for(int i=0; i<=count; i++){

            n3 = n1 + n2;
            System.out.print(" "+ n3);
            n1 = n2;
            n2 = n3;
        }

        System.out.println();

    }
}
