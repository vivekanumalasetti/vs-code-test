package Strings;
import java.util.*;

import java.util.Scanner;

public class SubStrings {

    //Method to print the sub-string
    public static void sub(String name, int n, int stratIndex, int endInsex){

        String value = "";
        
        for(int i=stratIndex; i<endInsex; i++){
             value = value + name.charAt(i);
        }

        System.out.println(value);
    }

    public static void main(String[] args){

        //Scanner Function to take input from user
        Scanner sc = new Scanner(System.in);

        //Taking input of user's name
        System.out.print("Enter your name : ");
        String name = sc.nextLine();
        int n = name.length(); // Length of the String

        //Taking the staring input
        System.out.print("Enter your Starting Index : ");
        int stratIndex = sc.nextInt();

        //Taking the ending index
        System.out.print("Enter your End Index : ");
        int endInsex = sc.nextInt();

        sub(name, n, stratIndex, endInsex);

        //Defult funtion to print the sub-string
        // name.substring(starting_index, ending_index);


    }
}

