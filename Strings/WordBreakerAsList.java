package Strings;

import java.util.*;
import java.util.stream.Collectors;

public class WordBreakerAsList {
    public static void main(String[] args){
        // String word = "Hi my name is Vivek";

        // // Split the string into words
        // String[] parts = word.split(" ");

        // List<String> quotedWords = new ArrayList<>();

        // for (String part : parts) {
        //     quotedWords.add("'" + part + "'");
        // }

        // System.out.println(quotedWords);
        
        // // System.out.println(String.join(" ", quotedWords));
        // // String strw = "sadfghjkljgfdxc sretdyfguhijl hdhmdfhtdchgmdc hmt gdydgcmghf" + "//n" + ",vhvhmyfgvhmy"+ "//n" + ;

        String multilineString = "Hi myself vivek \n and \n i am from india";
        List<String> str = multilineString.lines().filter(p->p.isBlank()).map(String::strip).collect(Collectors.toList());
        System.out.println(str);
    }
}

