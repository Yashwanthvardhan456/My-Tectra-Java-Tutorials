package operators.examples;

public class UnaryOperator {
    public static void main(String[] args) {

        int a = 7;

        System.out.println(a);

        System.out.println(++a);  // 1 + 7  Pre Increment

        System.out.println(a++);  //  Post Increment

        System.out.println(a);


        int b = 7;
        System.out.println(b);
        System.out.println(--b);
        System.out.println(b--);
        System.out.println(b);

    }
}


/*
 *  Increment ++
 *
 *     Pre Increment
 *     Post Increment
 *
 *  Decrement --
 *
 *    Pre Decrement
 *     Post Decrement
 */