package Functions;

import java.util.Scanner;

public class Average {

    //funtion to find the averge of the given numbers
    public static void Averagevalue(int a, int b, int c) {
        int sum = a + b + c;
        int avg = sum / 3;

        System.out.println(avg);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int a = sc.nextInt();

        System.out.print("Enter b number : ");
        int b = sc.nextInt();

        System.out.print("Enter c number : ");
        int c = sc.nextInt();

        System.out.print("The Average of the " + a + " ,"+ b + " ,"+ c + " ," + " is : ");
        Averagevalue(a, b, c);
    }
}
