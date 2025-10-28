package Functions;

import java.util.Scanner;

public class IsEven {
        //funtion to find the averge of the given numbers
    public static void EvenValue(int n) {
        if(n % 2 == 0) {
            System.out.println("True ");
        } else{
            System.out.println("False");
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        EvenValue(n);
    }
}
