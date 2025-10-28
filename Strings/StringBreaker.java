package Strings;
import java.util.*;

public class StringBreaker {
    public static void main(String[] args){
        String word = "Hi my name is Vivek";

        String[] parts = word.split(" ");

        StringBuilder sd = new StringBuilder();

        // for(int i=0; i<word.length(); i++){
        //     if (word.charAt(i) == ' ') {
        //         sd.append(" ' ");
        //         sd.append(word.charAt(i));
        //         sd.append(" ' ");
        //     }
        // }


        for (int i = 0; i < parts.length; i++) {
            sd.append("'");
            sd.append(parts[i]);
            sd.append("'");
            
            if (i != parts.length - 1) {
                sd.append(" ");
            }
        }

        System.out.print(sd.toString());
    }
}
