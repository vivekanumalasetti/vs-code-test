package Patterns;
import java.util.*;

public class InvertedPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Taking input from user
        System.out.print("Enter the number : ");
        int n = sc.nextInt();

        //for the numbers of lines
        for(int i = 1; i<= n; i++) {

            //for printing number of stars
            for(int j=1; j <= n-i+1; j++) {
                System.out.print(" * ");
            }
            //for line speration
            System.out.println();
        }
    }
}
