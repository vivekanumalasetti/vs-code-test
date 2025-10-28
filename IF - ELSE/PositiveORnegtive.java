import java.util.*;

public class PositiveORnegtive {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        //Input from user
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        if (n > 0) {
            System.out.println(n + " is a positive number ");
        } if (n < 0) {
            System.out.println(n+ " is a Negative number");
        } else {
            System.out.println(n + " is a Zero");
        }
    }
}
