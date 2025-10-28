package Loops;
import java.util.*;

public class ReversingNum {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your Number : ");
        int num = sc.nextInt();

        int rev = 0;

        for(int i = 0; i < num;) {
            int LD = num % 10;
            rev = (rev * 10) + LD;
            num = num / 10;
        }

        System.out.print(rev);
        System.out.println();
    }
}
