package methods.examples;

public class MethodExampleThree {

    public static void main(String[] args) {
        welcome();

        int depositAmount = 10;

        int b = addition(depositAmount);
        System.out.println("B values is: " + b);

        if (b >= 1000){
            System.out.println("Your Current Balance is: " + b);
        }
         else {
             System.out.println("Your Current Balance less than minimum balance : " + b);
        }



    }


    public static void welcome(){
        System.out.println("Welcome to SBI Bank");
    }

    public static int addition(int c){
        int currentBalance = 1000;

        System.out.println("Current Balance is " + currentBalance + "and Deposit Amount "+ c);
        int total = currentBalance + c;
        System.out.println("Total Balance is " + total);
        return  total;
    }
}
