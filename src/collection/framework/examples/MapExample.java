package collection.framework.examples;

import java.util.HashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {

        // key , value
        HashMap<Integer, String> m = new HashMap<>();


        m.put(1,"venkat");
        m.put(2,"Yash");
        m.put(2,"Yaswanth");


        for (Map.Entry<Integer, String> yash : m.entrySet()) {
            Integer key = yash.getKey();
            String value = yash.getValue();
            System.out.println(key + " : " + value);
        }

        String[] a = {"venkat", "Yashwant"};

        for (String  : a) {}


//latest duplicate key ignoring the first key


        System.out.println(m);


//        m.put(new Integer(2), "Yaswanth");

//        m.remove(2);

//        m.clear();

//       System.out.println( m.containsKey(1));
//
//       System.out.println(m.containsValue("venkat"));
//
//       System.out.println( m.size());

//       System.out.println(m.isEmpty());

        System.out.println(m.get(2));





        System.out.println(m);


//        Map<String, Integer> m1 = new HashMap<>();
//        m1.put("venkat",1);
//        m1.put("venkat",2);
//
//        System.out.println(m1);

    }
}


/*
 * Map is the part of Collection Framework.
 *
 *  Will insert the values in MAP with key -value pairs
 *
 * put("key", "value")
 *
 *
 * keys can't allow duplicates
 *
 *
 * Map implementation classes:
 *
 *   --> Hash Map
 *   --> LinkedHashMap
 *   --> TreeMap
 *   --> Hash Table
 *
 *
 *              HashMap       LHM                       TM              HT
 *
 * ordering     No             yes(insertion order)   yes               no
 *
 *
 *
 *
 *
 *
 * you are receiving data from AWS:
 *
 * what is the format of data you are receiving:
 *
 * key-value pair or single element data
 *
 *
 *   if it's a key-value pair, then we have to go with MAP interface:
 *
 *   HashMap
 *
 *
 *
 *
 * JSON
 *
 * Iterator
 *
 */