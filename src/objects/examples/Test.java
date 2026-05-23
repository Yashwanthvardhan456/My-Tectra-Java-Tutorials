package objects.examples;

public class Test {

    public static void main(String[] args) {



//    Single level Inheritance

//        SingleInheritanceExample singleInheritanceExample = new SingleInheritanceExample();
//
//        singleInheritanceExample.child();
//
//        singleInheritanceExample.parent();
//
//        System.out.println("ParentAge = " + singleInheritanceExample.ParentAge);



        // Multilevel Inheritance

//        Child child = new Child();
//
//        System.out.println("Child Age : " + child.childAge);
//
//        child.childLand();
//
//        System.out.println("Parent Age: " + child.ParentAge);
//
//        child.ParentLand();
//
//
//        System.out.println("Grand Parent Age : " +  child.GrandParentAge);
//        child.land();



        //Hierarchical Inheritance

//        C1 obj = new C1();
//        obj.child1();
//        obj.legacy();
//        System.out.println("Amount : " + obj.amount);
//
//        C1.hello();


//        C2 obj2 = new C2();
//        obj2.child2();
//        obj2.legacy();
//        System.out.println("Amount : " + obj2.amount);



        // Polymorphism Example


        C1 c1 = new C1();

        c1.childLegay();
        c1.legacy(100);


    }
}
