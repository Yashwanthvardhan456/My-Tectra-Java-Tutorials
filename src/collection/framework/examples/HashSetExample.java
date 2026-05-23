package collection.framework.examples;

import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>();
//        hashSet.add("F");
//        hashSet.add("B");
//        hashSet.add("a");
//        hashSet.add("E");
//        hashSet.add("C");
//        hashSet.add("D");
//        hashSet.add("A");
//        hashSet.add("0");
//        hashSet.add("A");

        hashSet.add("A");
        hashSet.add("B");
        hashSet.add("C");
        hashSet.add("D");




//        HashSet<Integer> hashSet = new HashSet<>();
//        hashSet.add(1);
//        hashSet.add(5);
//        hashSet.add(6);
//        hashSet.add(2);

        System.out.println(hashSet);

        hashSet.remove("A");

        System.out.println(hashSet);

        System.out.println(hashSet.contains("A"));

        System.out.println(hashSet.size());


//        hashSet.clear();
//
//        System.out.println(hashSet);

        System.out.println(hashSet.isEmpty());

        for(String l : hashSet){
            System.out.println(l);
        }


        if (hashSet.contains("C")){
            System.out.println("It contains C Valeue");
        }else {
            System.out.println("It does not contain C Valeue");
        }
    }
}


// has set with for loop
// Asci table