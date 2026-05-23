package operators.examples;

public class TernaryOperator {
    public static void main(String[] args) {

        int a =20;

        int b= 100;

        int results = (a>b)? Addition(a,b) : subtraction(a,b);
        System.out.println(results);

    }


    public static int Addition(int a, int b){
        System.out.println("Addition");
        return  a+b;
    }

    public static int subtraction(int a, int c){
        System.out.println("Subtraction");
        return a-c;
    }
}


/*
 *  condition ? value_if_true: value_if_false;
 */