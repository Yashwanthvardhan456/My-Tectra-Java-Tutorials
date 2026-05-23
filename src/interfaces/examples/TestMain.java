package interfaces.examples;


import interfaces.examples.impl.*;

public class TestMain {

    public static void main(String[] args) {

//        classname objectname = new constructor();


        // interfacename object = new constructor(); implementation class name

        Test test = new TestImpl();

        test.welcome();

        Test test2 = new TestTwoImpl();
        test2.welcome();

//       int results = test.addition(2,9);
//        System.out.println("Addition of two variables : " + results);



//       for (int i = 1; i <= 10; i++) {
//
//           // 2 * 1 = 2
//           System.out.println(results + "*" + i + "=" + (results * i));
//       }






//      test.division(20,40);
//
//      test.subtraction(88, 69);


//        String r = test.welcome();





    }
}
