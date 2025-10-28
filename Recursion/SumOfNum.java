package Recursion;
import java.util.*;

public class SumOfNum {

    //Recursive Function to perform the sum of the Numbers
    public static int SumOfn(int n){
        if(n == 1){
            return 1;
        }

        int sumnm = SumOfn(n-1);
        int nm = n + SumOfn(n-1);
        return nm;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value : ");
        int n = sc.nextInt();

        System.out.println(SumOfn(n));
    }
}
