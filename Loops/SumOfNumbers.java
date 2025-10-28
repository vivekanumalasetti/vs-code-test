package Loops;
import java.util.*;

public class SumOfNumbers {
    public static void main(String[] args) {
        
        //Range Declartion
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Range : ");
        int Range = sc.nextInt();

        //Counter Declartion
        int i = 0;

        //A varible sum
        int sum = 0;

        //Loop Declartion
        while (i <= Range) {
            sum = sum + i;
            i++;
        }

        // for(int i = 0; i<=Range; i++){
        //     sum = sum + i;
        // }

        System.out.print("The sum of your Range is : ");
        System.out.println(sum);



    }
    
}
