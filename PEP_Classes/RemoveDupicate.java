package PEP_Classes;

import java.util.*;

public class RemoveDupicate {
    public static void main(String[] args) {
        List<Integer> Numlist = new ArrayList<>();
        Numlist.add(1);
        Numlist.add(2);
        Numlist.add(3);
        Numlist.add(2);
        Numlist.add(1);

        ArrayList<Integer> Prelist = new ArrayList<>();

        for(int i=0; i<Numlist.size(); i++){
            if (Prelist.contains(Numlist.get(i))) {
                continue;
            }
            Prelist.add(Numlist.get(i));
        }

        System.out.println("The list Without Duplicate Values is : " + Prelist);
        // System.out.println(Numlist.stream().distinct().collect(Collector.));
        // // Numlist.stream().distinct()
        // Object
    }
}
