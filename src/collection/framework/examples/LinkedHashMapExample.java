package collection.framework.examples;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {

    public static void main(String[] args) {
        LinkedHashMap<Integer, String > linkedHashMap = new LinkedHashMap<>();

//        Map<String, Integer> map = new LinkedHashMap<>();


        linkedHashMap.put(1,"venkat");
        linkedHashMap.put(2,"Yash");
        linkedHashMap.put(2,"Yaswanth");

        System.out.println(linkedHashMap);

    }


}
