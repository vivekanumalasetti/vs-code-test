package Patterns;
import java.util.*;

public class HalfPyramidPattern {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        //Taking input from the user
        System.out.print("Enter a Number  : ");
        int n = sc.nextInt();

        //For printing no of line or charaters
        for(int i=1; i <= n; i++) {

            //For printing now of stars or values
            for(int j = 1; j <= i; j++){
                System.out.print(" " + j + " ");
            }

            //For line separtion
            System.out.println();
        }
    }
    
}
