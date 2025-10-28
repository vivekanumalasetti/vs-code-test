package Loops;
import java.util.*;

public class SquarePattern {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int Num = sc.nextInt();

        for(int i = 0; i <= Num; i++) {
            System.out.println("* * * *");
        }
    }
}
