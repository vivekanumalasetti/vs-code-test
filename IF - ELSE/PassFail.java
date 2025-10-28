import java.util.*;

public class PassFail {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your marks : ");
        int Marks = sc.nextInt();

        if (Marks >= 33) {
            System.out.println("Your are Passed");
        } else {
            System.out.println("Your Failed");
        }

        //Ternary Opration Method

        String Result = ((Marks >= 33)) ? "Passed" : "Failed" ;

        System.out.println(Result);
    }
}
