package conditional.statement.examples;

public class FirstExample {
    public static void main(String[] args) {
//        int a = 50;
//
//        int b = 300;
//
//        if (a > b) {    // 50 > 300
//            System.out.println("If block");
//        } else {
//            System.out.println("It else block");
//        }



        int marks = 299;

        if (marks > 600){   // 300 > = 500
            System.out.println("Please enter the correct Marks");
        } else if (marks >= 500 && marks <= 600){
            System.out.println("First Division");
        }
        else if (marks >=400) {
            System.out.println("Second Division");
        } else if (marks >= 350) {
            System.out.println("Third Division");
        }
        else if ( marks >= 250) {
            System.out.println(" Just Pass");
        }
        else {
            System.out.println("Fail");
        }
    }
}


/*
 *  if
 *  if-else
 *  else-if
 *  switch
 *
 *
 *  if syntax:
 *
 *   if (condition){
 *
 *   }
 */