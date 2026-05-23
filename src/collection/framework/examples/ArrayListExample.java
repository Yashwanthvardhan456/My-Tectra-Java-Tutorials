package collection.framework.examples;

import java.util.ArrayList;

public class ArrayListExample {

    public static void main(String[] args) {


//        String name = "yaswanth";
//
//        String[] names = new String[5];
//        names[0] = "yaswanth";
//
//        String[] n =  {"venkat", };


        ArrayList <String> list = new ArrayList();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("C");

//        System.out.println(list);
//
//        System.out.println(list.get(3)); // values getting based on index
//
//        System.out.println(list.size());


//        list.add(1,"E");  // index based adding
//
//        System.out.println(list);

//        list.remove(4);  // index based remove
//
//        System.out.println(list);

//        list.remove("C");   // value based remove
//        System.out.println(list);


        for (String l : list){
            System.out.println(l);
        }
    }
}
