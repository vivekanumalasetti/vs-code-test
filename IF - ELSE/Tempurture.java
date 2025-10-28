import java.util.*;

public class Tempurture {

    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        //Input from user
        System.out.print("Enter a number : ");
        double n = sc.nextDouble();

        if (n > 108) {
            System.out.println("You have a Fever");
        } else if (n < 108) {
            System.out.println("You not have any Fever");
        } 
    }
}

