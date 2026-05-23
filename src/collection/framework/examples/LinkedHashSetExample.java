package collection.framework.examples;

import java.util.LinkedHashSet;

public class LinkedHashSetExample {
    public static void main(String[] args) {
        
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();

        
        linkedHashSet.add("F");
        linkedHashSet.add("B");
        linkedHashSet.add("a");
        linkedHashSet.add("E");
        linkedHashSet.add("C");
        linkedHashSet.add("D");
        linkedHashSet.add("A");
        linkedHashSet.add("0");
        linkedHashSet.add("A");

        System.out.println(linkedHashSet);


        linkedHashSet.remove("0");

        System.out.println(linkedHashSet);
    }
}
