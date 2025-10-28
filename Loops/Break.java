package Loops;
import java.util.*;

public class Break {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int i = 0;
    

        while (true) {

              System.out.print("Enter your Number : ");
              int N = sc.nextInt();
            if (N % 10 == 0) {
                break;
            }

            i = N;
        }
        System.out.println(i);
        
    }
}