package looping.statements;

public class WhileExample {

    public static void main(String[] args) {

        int  a = 10;

        while (a < 10){  // 10 < 10

                System.out.println(a);
             a++;
        }
        System.out.println("******************************************");

        int b =10;
        do {
            System.out.println(b);
            b++;
        }while (b < 10); // 11 < 10
    }
}


/*
 * while (condition){
 *
 * increment/decrement;
 * }
 */