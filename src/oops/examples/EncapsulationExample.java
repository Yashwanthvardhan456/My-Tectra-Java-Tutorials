package oops.examples;

public class EncapsulationExample {


    private int minBalence =  5000;

    public int getMinBalence(){
        return minBalence;
    }

    private int password;

    public void setPassword(int password){
        System.out.println("Password set Successfully");
        this.password = password;
    }

//    private int sal;
//
//    public void setSalary(int salary) {
//        if (salary >= 5000) {
//            this.sal = salary;
//            System.out.println(sal);
//        }else {
//            System.out.println("Invalid Salary");
//        }
//
//    }
//
//    public int getSalary() {
//
//        return sal;
//    }


//    public static void main(String[] args) {
//
//        EncapsulationExample e = new  EncapsulationExample();
//
//        e.salary = 1000;
//
//        e.setSalary(5000);
//
//        System.out.println(e.getSalary());
//
//    }

}

