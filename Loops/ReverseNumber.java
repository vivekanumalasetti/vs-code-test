package Loops;
import java.util.*;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your Number : ");
        int Num = sc.nextInt();

        System.out.print("The Reverse of the Number is : ");
        for(int i = 0; i < Num ;){
            int LD = Num % 10;
            System.out.print(LD);
            Num = Num / 10;
        }
        System.out.println();

        
    }    
}
