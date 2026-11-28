//Hierarchical Inheritance
public class shape {
    void describe() {
        System.out.println("I am ashape");
    }
    
}
class circle extends shape {
    void describe() {
        System.out.println("Drawing circle");
    }
}
class reactangle extends shape {
    void describe() {
        system.out.println ("Drawing Rectangle");
    }
}

