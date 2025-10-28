package Strings;

import java.util.Scanner;

public class UpperCaseConversion {

    //Method to convert the first letter in EveryWord to upper letter
    public static void Uppercase(String word, int n){
        StringBuilder sb = new StringBuilder("");

        char ch = Character.toUpperCase(word.charAt(0));
        sb.append(ch);

        for(int i=1; i<n; i++){
            if(word.charAt(i) == ' ' && i < n-1) {
                sb.append(word.charAt(i));
                i++;
                sb.append(Character.toUpperCase(word.charAt(i)));

            } else{
                sb.append(word.charAt(i));
            }
        }

        System.out.println(sb.toString());

    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your sentance : ");
        String word = sc.nextLine();

        int n = word.length();

        System.out.print("The value you will get is : ");
        Uppercase(word, n);

    }
}
