package Strings;

import java.util.HashMap;

public class Non_ReapeatingElement {
    public static char firstNonRepeatingChar(String str) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }


        for (char ch : map.keySet()) {
            if (map.get(ch) == 1) {
                return ch;
            }
        }

        return '_';
    }

    public static void main(String[] args) {
        System.out.println(firstNonRepeatingChar("aabbcddcef"));
        System.out.println(firstNonRepeatingChar("aabbcc"));   
    }
}


