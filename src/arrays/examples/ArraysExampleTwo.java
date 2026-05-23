package arrays.examples;

import java.util.Arrays;

public class ArraysExampleTwo {
    public static void main(String[] args) {

        String[] names = {"venkat", "Yashwanth", "Saradhi", "Hello","venkat", "Yashwanth", "Saradhi", "Hello", "nine", "ten", "11", "12", "13", "14"};

//        System.out.println(names[0]);
//        System.out.println(names[1]);
//        System.out.println(names[2]);
//        System.out.println(names[3]);

        System.out.println(names.length);


//        for(int i=0; i< names.length; i++){
//            System.out.println(names[i]);
//        }

        for(String s: names){
            System.out.println(s);
        }



    }
}
