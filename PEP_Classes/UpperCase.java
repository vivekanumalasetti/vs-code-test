package PEP_Classes;
import java.util.*;

import java.util.Scanner;

public class UpperCase {

    //Creating a function to convert the first letter of every word into upper letter
    public static void touppercase(String str, int n){
        StringBuilder sb =  new StringBuilder("");

        char word = Character.toUpperCase(str.charAt(0));
        sb.append(word);

        for(int i=1; i<str.length(); i++){
            if(str.charAt(i) == ' ' && i < str.length()-1){
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else{
                sb.append(str.charAt(i));
            }
        }
        System.out.println(sb.toString());
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Sentence : ");
        String str = sc.nextLine();
        
        int n = str.length();

        touppercase(str, n);


    }

}
