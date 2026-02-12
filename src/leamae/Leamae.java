
package leamae;

public class Leamae {

    String name;
    int age;
    String course;

    
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("Student Information");
        System.out.println("-------------------");

       
        Leamae student1 = new Leamae();
        student1.name = "Lea";
        student1.age = 18;
        student1.course = "BSMT";

        
        Leamae student2 = new Leamae();
        student2.name = "ae";
        student2.age = 19;
        student2.course = "BSIT";

        
        student1.displayInfo();
        student2.displayInfo();
    }
}


