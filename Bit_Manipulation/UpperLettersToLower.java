package Bit_Manipulation;

public class UpperLettersToLower {
    public static void main(String[] args) {
        for(char ch = 'A'; ch <= 'Z'; ch++){
            System.out.print((char)(ch | ' '));
        }
        System.out.println();
    }
}
