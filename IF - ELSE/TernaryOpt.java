import java.util.*;

public class TernaryOpt {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int Number = sc.nextInt();

        //Ternary Operater
        String output = ((Number%2 == 0)) ? "Even" : "Odd";

        System.out.println("The number is : " +  Number + " & " + output);

    }
}
