package Functions;

import java.util.Scanner;

public class Product {

    //Creating a Function
    public static void Productoftwo(int num1, int num2){
        int product = num1 * num2;
        System.out.println("The product of your Number is : " + product);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        //Taking input from user
        System.out.print("Enter your 1st number : ");
        int a = sc.nextInt();
        
        System.out.print("Enter your 2nd number : ");
        int b = sc.nextInt();

        Productoftwo(a,b);
    }
}
