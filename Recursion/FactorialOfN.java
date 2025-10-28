package Recursion;
import java.util.*;

public class FactorialOfN {

    //Recursive function to perform the factorial
    public static int FactofN(int n) {
        if(n == 0){
            return 1;
        }
        int fnm = FactofN(n-1);
        int fn = n * FactofN(n-1);
        return fn;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value to find factorial : ");
        int n = sc.nextInt();

        System.out.println(FactofN(n));
    }
}
