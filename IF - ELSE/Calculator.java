import java.util.*;

public class Calculator {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        double A = sc.nextDouble();

        System.out.print("Enter a number : ");
        double B = sc.nextDouble();

        System.out.print("Enter your Opreation : ");
        String Opt = sc.next();

        System.out.print("Your Value is : ");

        switch (Opt) {
            case "+": System.out.println(A + B);
                break;
 
            case "-": System.out.println(A - B);
                break;
                
            case "*": System.out.println(A * B);
                break;                

            case "/": System.out.println(A / B);
                break;

            case "%": System.out.println(A % B);
                break;

            default: System.out.println("Invalied");
                break;
        }

    }
}


