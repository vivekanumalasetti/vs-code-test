package Strings;

public class LongestName {

    public static void main(String[] args){
        String names[] = {"Som", "Vivek", "Priyanshu", "Prathamesh"};

        String longest = names[0];
        int n = names.length;

        for(int i=1; i<n; i++){
            if(longest.length() < names[i].length()){
                longest = names[i];
            }
        }

        System.out.println("The longest name is : " + longest);
    }
    
}
