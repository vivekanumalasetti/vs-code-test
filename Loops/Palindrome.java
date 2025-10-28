package Loops;
import java.util.*;

public class Palindrome {

    //Function to check whether a given number is Palindrome or Not
    public static void PalindromeNumber(int n, int pel, int s){
        while (n > 0) {
            int LD = n % 10;
            pel = (pel * 10) + LD;
            n = n / 10;
        }

        if (s == pel) {
            System.out.println(s + " is a Palindrome Number");
        } else {
            System.out.println(s + " is not a Palindrome Number");
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        int s = n;
        int pel = 0;

        PalindromeNumber(n, pel, s);
    }
}



