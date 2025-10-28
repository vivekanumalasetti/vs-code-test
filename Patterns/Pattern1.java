package Patterns;
import java.util.*;

public class Pattern1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of Lines your going to print : ");
        int number = sc.nextInt();


        
        //To Print number of Lines in the pattern
        for(int Lines = 1; Lines <= number; Lines++){

            //for Print number of stars in the pattern
            for(int stars = 1; stars <= Lines; stars++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
