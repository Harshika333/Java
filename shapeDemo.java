
// Hierarchical Inheritance

class shape {
    void describe() {
        System.out.println("I am a shape");
    }
}

class circle extends shape {
    @Override
    void describe() {
        System.out.println("Drawing Circle");
    }
}

class rectangle extends shape {
    @Override
    void describe() {
        System.out.println("Drawing Rectangle");
    }
}

public class shapeDemo {
    public static void main(String[] args) {

        shape s = new shape();
        circle c = new circle();
        rectangle r = new rectangle();

        s.describe();
        c.describe();
        r.describe();
    }
}
