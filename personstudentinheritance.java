class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class personstudentinheritance extends Person {
    int rollNumber;
    String branch;

    personstudentinheritance(String name, int age, int rollNumber, String branch) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
    }

    public static void main(String[] args) {
        personstudentinheritance s =
            new personstudentinheritance("Aditi", 20, 101, "IT");
        s.display();
    }
}