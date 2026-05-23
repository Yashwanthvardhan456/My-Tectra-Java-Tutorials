package conditional.statement.examples;

public class SwitchExample {

    public static void main(String[] args) {

        String day = "sun";

        switch (day){

            case "mon":
                System.out.println("Monday");
                break;

            case "tue":
                System.out.println("Tuesday");
                break;

            case "wed":
                System.out.println("Wednesday");
                break;

            case "thur":
                System.out.println("Thursday");
                break;

            case "Fri":
                System.out.println("Friday");
                break;

            default:
                System.out.println("Non working day");



        }
    }
}
