abstract class Person {
    abstract void display();
}

class Student extends Person {
    void display() {
        System.out.println("Display method called from Student class");
    }
}

class Teacher extends Person {
    void display() {
        System.out.println("Display method called from Teacher class");
    }
}

public class Main {
    public static void main(String[] args) {
    
        Person p1 = new Student();  
        Person p2 = new Teacher();  

        p1.display();  
        p2.display(); 
    }
}
