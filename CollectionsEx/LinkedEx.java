package CollectionsEx;

import java.util.*;

public class LinkedEx {
    public static void main(String[] args) {
        List<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);

        list.remove(0);
        System.out.println(list);
        
    }
    
}
