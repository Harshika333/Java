// Multilevel Inheritance
public class Livingthing {
    void breathe() {
        System.out.println("breathing");
    }
}
class Animal extends Livingthing {
    void eat() {
        System.out.println("eating");
    }
}
class Dog extends Animal {
    void bark() {
        System.out.println("barking");
    }
}


