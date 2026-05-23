package interfaces.examples.impl;

import interfaces.examples.Test;

public class TestImpl implements Test {

//    private static int results;
//
//    private static int b;

    public int addition(int a, int b){

        if (a > b){
            System.out.println("A value is greater than B value");
        }
        else{
            System.out.println("A value is less than B value");
        }
        return a+b;
    }


    public int subtraction(int a, int b) {
        int results = a-b;
        System.out.println(results);
        return results;
    }

    public int multiplication(int a, int b) {
        int result = a*b;
        System.out.println(result);
        return result;
    }

    public int division(int a, int b) {
        int result = a/b;
        System.out.println(result);
        return result;
    }


    public void welcome() {
        System.out.println("Welcome to My Calculator");
    }


}
