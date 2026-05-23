package methods.examples;

public class MethodExampleFour {
    public static void main(String[] args) {

        int depositAmount = 10;

       ;
        System.out.println("B values is: " );

         addition(depositAmount);


    }


    public static void addition(int c){

        int currentBalance = 1000;

        System.out.println("Current Balance is " + currentBalance + "and Deposit Amount "+ c);
        int total = currentBalance + c;
        System.out.println("Total Balance is " + total);

    }
}
