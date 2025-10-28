package Loops;
import java.util.*;

public class FirstNnumbers {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        //Range
        System.out.print("Enter your Range : ");
        int Range = sc.nextInt();

        int counter = 0;

        System.out.print("This are your Numbers" + " ");

        while (counter <= Range) {
            System.out.print(counter + " ");
            counter++;
        }

    }
}
