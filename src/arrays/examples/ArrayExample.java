package arrays.examples;

public class ArrayExample {
    public static void main(String[] args) {

//        String ages[] = new String[2];
//
//        ages[0] = "29";
//        ages[1] = "30";
//        System.out.println(ages[0]);

        int limit = 20;

        String[] ages = new String[limit];

        ages[0] = "25";
        ages[1] = "26";
        ages[2] = "27";
        ages[3] = "28";
        ages[4] = "29";

        ages[5] = "30";

        System.out.println(ages.length);

        System.out.println(ages[0]);
        System.out.println(ages[1]);
        System.out.println(ages[2]);
        System.out.println(ages[3]);
        System.out.println(ages[4]);

    }
}
