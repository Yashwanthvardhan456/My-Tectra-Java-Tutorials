package methods.examples;

public class MethodExample {

    public int simple(){

        return 24;
    }

    public static int hello(){
        return 10;
    }

    public static void hero(){
        System.out.println("hero");
    }



    public static void main(String[] args) {
        MethodExample obj  = new MethodExample();

        System.out.println(obj.simple());

        int c = 10;

        if (c == hello()){   // 10 == 5
            System.out.println("hello");
        }else {
            System.out.println("hi");
        }


        hero();
    }
}
