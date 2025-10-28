package Loops;
import java.util.*;

public class PrintNumbers {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a  number : ");
        int Num = sc.nextInt();

        while (Num <= 100) {
            System.out.println(Num);
            Num++;  
        }

    }
}
