package Bit_Manipulation;

public class PowerOfTwo {

    //Single line code
    public static boolean Istwo(int n){
        return (n&(n-1)) == 0;
    }

    //Method to find the power of two
    public static void Two(int n){
        if((n & (n-1)) == 0){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }

    public static void main(String[] args){
        int n = 5;

        Two(n);
        Istwo(n);

    }
}
