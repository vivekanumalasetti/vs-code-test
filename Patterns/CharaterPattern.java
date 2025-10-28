package Patterns;
import java.util.*;

public class CharaterPattern {
    public static void main(String[] args) {
        //Input taking from user
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your number : ");
        int n = sc.nextInt();

        System.out.print("Enter your charater : ");
        char c = sc.next().charAt(0); 

        //For printing no of charaters
        for(int i = 1; i <= n; i++) {

            //for printing the charaters
            for(int j=1; j <= i; j++) {
                System.out.print(c);
                c++;
            }

            //For line separtion
            System.out.println();
        }
    }
}
