class Animal {
    void sound() {
        System.out.println("Animal made a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override 
    void sound() {
        System.out.println("Cat meows");
    }
}
public class overriding2 {
    public static void main(String[] args) {
        Animal a11 = new Dog();
        Animal a12 = new Cat();

        a11.sound(); 
        a12.sound();    
    }
}
