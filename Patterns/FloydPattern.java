package Patterns;

import java.util.Scanner;

public class FloydPattern {

    public static void floyd(int n, int r) {
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(r + " ");
                r++;
            }

            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int n  = sc.nextInt();

        System.out.print("Enter the range : ");
        int r = sc.nextInt();

        floyd(n, r);


    }
}
