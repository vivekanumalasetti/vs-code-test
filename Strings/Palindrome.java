package Strings;

import java.util.Scanner;

public class Palindrome {

    //Method to find the given word is Palindrom or not
    public static void pal(String word){
        int n = word.length();
        int p = 0;

        for(int i=0; i<n/2; i++){
            if (word.charAt(i) != word.charAt(n-i-1)) {
                p = 1; 
            }
        }

        if (p == 0) {
            System.out.print(word + " is a Palindrom");
        } else{
            System.out.print(word + " is not a Palindrom");
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the word : ");
        String word = sc.nextLine();

        pal(word);
        System.out.println();
    }
}
