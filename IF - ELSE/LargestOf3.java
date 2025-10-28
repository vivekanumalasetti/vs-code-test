import java.util.*;

public class LargestOf3 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the First Number : ");
        int A = sc.nextInt();
        
        System.out.print("Enter the Second Number : ");
        int B = sc.nextInt();

        System.out.print("Enter the Third Number : ");
        int C = sc.nextInt();

        if (A > B && A > C) {
            System.out.println("A is the Largest Number");
        }
        else if (B > C && B > A) {
            System.out.println("B is the Largest Number");
        } else {
            System.out.println("C is the Largest Number");
        }
    }
    
}
