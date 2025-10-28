package Loops;
import java.util.*;

public class Continue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i = 0;

        while (true) {
            System.out.print("Enter your Number : ");
            int n = sc.nextInt();

            if (n % 10 == 0) {
                continue;
            }

            i = n;
        }
    }
}
