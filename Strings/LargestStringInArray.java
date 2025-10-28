package Strings;

public class LargestStringInArray {
    public static void main(String[] args){
        String names[] = {"Prathamesh", "Priyanshu", "Vivek", "Som"};

        String largest = names[0];
        int n = names.length;

        for(int i=1; i<n; i++){
            if (largest.compareTo(names[i]) < 0) {
                largest = names[i];
            }
        }

        System.out.print("The Largest Name is : "+ largest);
        System.out.println();
    }
}
