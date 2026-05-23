package methods.examples;

public class MethodExampleTwo {
//
//    public static void addition(int c, int d){
//
//        System.out.println("addition of " + c + " and " + d + " is : " + (c+d));
//    }
//
//    public static void addition(int c, int d,  int e){
//
//        System.out.println("addition of " + c + " , " + d + " and " + e + " is : " + (c+d+e));
//    }



    public static String addition(String c, String d){


        String result = c + d;

        System.out.println("Addition of " + c + " and " + d + " is : " + (c+d));

        return result ;
    }



    public static int addition(int c, int d){

        System.out.println("addition of " + c + " , " + d + " is : " + (c+d));

        return c+d;
    }




    public static void main(String[] args) {
//        addition(55, 66, 5554);
        addition(8888, 6666);
        addition(9879, 696);

//        addition(65494, 1634, 5541524);


        addition(154, 6464);


        addition("Yash", "Vardhan");
    }
}
