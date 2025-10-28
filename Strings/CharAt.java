package Strings;

import java.util.Scanner;

public class CharAt{
    //Method to perform the CharAt().Method
    public static void charat(String name){
        int n = name.length();

        for(int i=0; i<n; i++){
            System.out.print(name.charAt(i)+ " ");
        }

        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the name : ");
        String name = sc.nextLine();

        charat(name);


        
    }
    
}
